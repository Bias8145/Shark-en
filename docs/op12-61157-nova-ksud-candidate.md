# OnePlus 12 CVE61157 Nova ksud-handoff candidate (issue #254)

Status: **VERIFIED — 3/3 consecutive successful new-boot runs; promoted in
Shark-en 2.6.12.** 20627 failed; 20628 v2 succeeded in all three runs with
Nova. One was a full power-cycle cold boot and two were `adb reboot`,
accepted by the owner for the remaining retests. SukiSU Nova is verified
only for the exact kernel below; this document is evidence and implementation
notes, not a broader manager or device promise.
The verified runner `libk61157.so` is unchanged; only the exact kernel
`6.1.157-android14-11-o-g8d67660c4543` selects the new experimental runner
when `ALLOW_EXPERIMENTAL_PROFILES` is true.

## Report and evidence

Issue https://github.com/kpgc10kai/Shark-en/issues/254 by arxeus-x:

- OnePlus 12 CPH2573, `CPH2573_17.0.2.300(EX01)`, Android 17, patch
  2026-12-01, kernel `6.1.157-android14-11-o-g8d67660c4543`.
- Shark-en 2.6.10 (20610), Shizuku-Next 14.0.47-next.
- Selected manager SukiSU Nova v3.0.0 (35000-6), package
  `com.sukisu.nova`; the manager sees Not installed, while BakaSU sees
  Working with `v1.0.0-5a0e8dd6@BakaSU`.

Four reporter logs were downloaded (local evidence
`default-workspace\shark-issue254-20261229\`): initial success, follow-up
verify, and two clean-boot reports. The success logs show:

```text
[ksu] pkg=com.sukisu.nova apk=.../base.apk names=libksud.so
[ksu] direct=.../lib/arm64/libksud.so file=no
[ksu] found= name=libksud.so
[ksu] selected=/data/adb/ksu/bin/ksud
[ksu] ksud=/data/local/tmp/ksud_run version=ksud 1.0.0 (uapi: 7)
full_version: v1.0.0-5a0e8dd6@BakaSU
```

## Root cause confirmed from Nova's official APK

Official `SukiSU-Nova/SukiSU-Nova` v3.0.0 arm64 release APK was downloaded;
its SHA-256 `1202adb835a64d8b3df703da7884a2966f8728c131cffb29fb5f48d31d81ac85`
matches the release asset digest. It contains **no `libksud.so`**. Native
libraries are:

- `lib/arm64-v8a/libadbroot.so` 9,704 bytes
- `lib/arm64-v8a/libejwxsjydpnf.so` 15,320 bytes
- `lib/arm64-v8a/libkptools.so` 248,616 bytes
- `lib/arm64-v8a/liblaapkjdiji.so` 6,849,760 bytes (ELF; contains
  `late-load`/`uapi`/`ksud` strings), the random-named ksud payload

The C timer runner's `write_ksu_script()` searched only fixed `libksud.so`,
never scanned the randomized APK payload, then fell back unconditionally to
`/data/adb/ksu/bin/ksud`. That shared path contained the leftover BakaSU
binary, so choosing Nova actually loaded BakaSU. This is a Shark-en manager
detection compatibility bug.

The app also called `runFlow()` on the Verify/root-again button even when the
module/driver was already resident, so a second UAF was attempted in the same
boot. `readDeviceState()` had already returned `alreadyActive`, but the value
was unused.

## Fix implemented in the untracked timer source (not yet device-tested)

`experiments/ic-timer-lpe/core/timer98260.c`, `write_ksu_script()`:

- Preserve the existing fixed-name `libksud.so`/FinaSU `libsud.so` lookup.
- If that is absent, enumerate every APK path for the selected package from
  `pm path "$PKG"`; for each `lib/arm64` and `lib/arm64-v8a` directory, scan
  `*.so` over 1,000,000 bytes, stage to `/data/local/tmp/ksud_probe`, run
  `--version`, accept only output containing `uapi` (or `late-load --help`
  containing `--kmi`/`late-load`). Keep fixed-name behavior for managers
  whose verified path is already known. Stage logging includes
  `candidate=... size=...` and `candidate version=...`.
- Removed the unconditional `/data/adb/ksu/bin/ksud` fallback. If no binary
  owned by the selected package is found, log
  `manager-owned ksud missing; refusing stale /data/adb fallback` and exit
  before late-load. Existing verified KernelSU/FinaSU/BakaSU logs showed
  their own extracted `libksud.so`, so their runner path is preserved.
- This change only affects the new experimental `libk61157fix.so` for the
  exact CPH2573 g8d676 kernel. The original `libk61157.so` remains unchanged
  and all other kernels/devices keep the old runner.

`MainActivity.kt` `runFlow()`:

- `readDeviceState()` now checks a real `alreadyActive` state before
  `runStreaming()`. If active, it sets the UI state, shows the new
  `root_already_active_skip` Toast and logs that the exploit was skipped; it
  does not launch the native UAF a second time.
- `HistoryStore.start()` was moved after this guard and after the manager
  preflight. `HistoryStore.finish()` runs only when a history log was
  actually started, so a skipped verify does not create a fake
  Success/failure validation entry.
- Added English/Chinese resource strings `root_already_active_skip`.

The normal stable build (`ALLOW_EXPERIMENTAL_PROFILES=false`) continues to
select the original `libk61157.so`; the new runner is gated to the
experimental preview. The root-active guard is a safety fix in the shared
app flow.

## Local build and artifact checks

- NDK 27.0.12077973, API 29 clang, profile `op12_61157`; source was backed up
  at `shark-issue254-20261229\timer98260.c.before-random-ksud`.
- New `app/app/src/main/jniLibs/arm64-v8a/libk61157fix.so`, 2,456,112 bytes,
  SHA-256 `69717bae4b63a773b764541641dcb54db18601569be8c05d2c132b0ca218475e`.
  It contains the random-payload scan markers and no old unconditional
  `KSUD=/data/adb/ksu/bin/ksud` fallback.
- Original `libk61157.so` restored from the pre-edit backup: 2,579,856
  bytes, SHA-256
  `335312e8b67e2ea07ccc7f6c5e0df7c234b0c2ab0d42c3b2c13ce1008ad9d047`,
  identical to the official 2.6.11 APK entry. Added both old and new libs to
  `keepDebugSymbols` so local Gradle stripping does not alter the existing
  lib's packaged bytes.
- Extracted embedded shell script `ksu_stage_fixed.sh` passed `bash -n`
  syntax check. A local mock with a large non-ksud `.so` followed by a
  random-name large `.so` returning `ksud ... (uapi: 7)` selected the
  random-name payload and skipped the non-ksud candidate.
- Local signed APK: `Shark-en_2.6.11-op12-61157-ksudfix-preview.apk`,
  versionName `2.6.11-op12-61157-ksudfix-preview`, versionCode **20627**,
  37,678,834 bytes, SHA-256
  `1d59551df7088579b8ff7970608f11f50f1a9cfe83d593984791f842b5d2d51c`.
  aapt2 version check passes; v2 signer certificate SHA-256
  `6fdce1b1…9f36` matches the official release certificate. APK contains
  both original and fix native libs at the hashes above and the new guard
  string in DEX.

## Required validation

Deliver only as an experimental pre-release; stable 2.6.11 remains unchanged.
Reporter should use the same CPH2573 device, 2.6.11-op12-61157-ksudfix-preview
(20627), SukiSU Nova v3.0.0 + Shizuku-Next, one attempt on a full power-off/on
cold boot. After success, tapping Verify/root again should show the
already-active message and must not start the native exploit; there must be
no new History entry for the skipped request. Attach the complete log showing
the Nova candidate path, no BakaSU full_version, Nova Working, and the
History/screenshot result. New fixed runner is unverified until device logs
are reviewed; no fix/support/ETA promise for Nova's untested manager status.

## Delivered experimental pre-release (unverified)

- Source commit/push: `9c4b27b`.
- Signed experimental-build run
  https://github.com/kpgc10kai/Shark-en/actions/runs/52379140972 succeeded.
- Pre-release https://github.com/kpgc10kai/Shark-en/releases/tag/exp-20627-92
  (prerelease=true, draft=false, published 2026-12-28T20:31:09Z).
- Official asset `Shark-en_2.6.11-op12-61157-ksudfix-preview.apk`,
  45,149,766 bytes, SHA-256
  `5930d0e67d99ae2d0b479ba272a25a90930a0c570086b65f0d89bb23be436218`,
  matching the GitHub release asset digest.
- Downloaded workflow artifact and checked: aapt2 versionCode 20627 /
  versionName `2.6.11-op12-61157-ksudfix-preview`; v2 signer certificate
  SHA-256 `6fdce1b1…9f36` (official release key); `libk61157.so` is the
  unchanged 2,579,856-byte hash `335312e8…d047` from official 2.6.11;
  new `libk61157fix.so` is 2,456,112 bytes / hash `69717bae…475e`; DEX
  contains the root-already-active skip message. Still no device test.
- The separately built local pre-publish APK had hash
  `1d59551d…d51c`; the delivered workflow artifact above is the
  distribution reference.

## First on-device attempt (failed, no root)

On 2026-12-29 JST the owner connected the CPH2573 (`8d8e12ea`) and authorized
one local test. Device verified before the attempt: model CPH2573, build
`CPH2573_17.0.2.300(EX01)`, kernel `g8d676…`, bootloader unlocked, shell
Enforcing, no `kernelsu` module. Installed the verified official Nova
v3.0.0 arm64 APK and candidate20627; selected Nova; started Shizuku-Next
via USB ADB and granted "Allow once"; confirmed Shizuku authorized.
One One-click root attempt was made after accepting the untested-manager
dialog (no second attempt).

Result: **FAIL**, `exploit exit=1` at 06:42:49, `KernelSU module not loaded`.
The new guard did its job after the exploit: the log contains

```text
[ksu] fixed-name direct libksud missing; scanning selected package
[ksu] manager-owned ksud missing; refusing stale /data/adb fallback
```

No `full_version ... @BakaSU` was loaded. However no `candidate=` or
`candidate version=` line appeared, although on the same device (read-only)
the Nova directory contains `lib/arm64/libadbroot.so` 9,704 B,
`libejwxsjydpnf.so` 15,320 B, `libkptools.so` 248,616 B and
`liblaapkjdiji.so` 6,849,760 B, and a plain `adb shell` reproduction of the
loop enumerated all four and their sizes. `/data/local/tmp/ksu_stage.sh`
is the patched 7,781 B script (hash `5cf9e7a1…`). The scanner path under the
app/root context therefore needs more diagnostics; this is not a successful
fix. After failure, SELinux remained Permissive. No retry was made; device
must be fully powered off/on before another attempt.

Local evidence: `shark-issue254-20261229\device-test\` (logcat full,
screenshots before/after, runtime script). Stable2.6.11 remains unaffected.

## v2 diagnostic candidate (20628), no retry on the failed boot

After cold reboot, SELinux was Enforcing again and no module was resident.
Re-reading the flow showed the scanner only called `pm path "$PKG"` again.
The initial `APK=...` log line has a second source: if `pm path` is empty in
that context, the existing `find /data/app .../base.apk` fallback supplies
it. That explains a successful APK value followed by an empty scanner list.

v2 keeps all 20627 changes and:

- scans both the already-resolved `$APK` and any paths returned by `pm path`
  for the selected package;
- logs `[ksu] scan apk=...` for each APK considered and logs every matching
  `.so` path/size as `[ksu] candidate=... size=...` before the 1 MB filter;
- retains the no-foreign-manager `/data/adb` fallback refusal and the app
  root-active guard.

Local v2 lib `libk61157fix.so`: 2,456,256 bytes, SHA-256
`32950ff99a0d122be320d774106360bad46f9f562a4a19cb9f7cb697ccc0832d`.
Shell syntax check passed. Local APK `2.6.11-op12-61157-ksudfix2-preview` /
versionCode 20628: 37,678,962 bytes, SHA-256
`aedfb0eb5fb0fd8853a8e70bf9e4211595c596fe519195bd087433d1b6317944`.
Still an unverified experimental candidate; the 20627 test failed and must
not be reused.

## v2 first successful on-device test (1/3)

After a full power-off/on, OP12 was Enforcing and no module was resident
(uptime 32.75s at first check). The signed v2 pre-release
`exp-20628-93` was installed; versionCode20628, 45,149,894 bytes,
SHA-256 `faf4992dd1c9ffbefd819900a4aef3ae13a7ed541bf23aab6c2459fd85f53f37`;
official digest/signature matched. Shizuku-Next was started via its Start
button using USB ADB (adbd reset then reconnected), permission granted
"Allow once", and Nova selected.

One One-click attempt was made after the untested-manager dialog. At
06:56:32-35 JST the log shows:

```text
[ksu] fixed-name direct libksud missing; scanning selected package
[ksu] scan apk=.../com.sukisu.nova-.../base.apk
[ksu] candidate=.../lib/arm64/libadbroot.so size=9704
[ksu] candidate=.../lib/arm64/libejwxsjydpnf.so size=15320
[ksu] candidate=.../lib/arm64/libkptools.so size=248616
[ksu] candidate=.../lib/arm64/liblaapkjdiji.so size=6849760
[ksu] candidate version=ksud 3.0.0 (uapi: 6)
[ksu] selected=.../lib/arm64/liblaapkjdiji.so
[ksu] late-load rc=0
[ksu] after-module uid=0 seccomp=0 selinux=Permissive
[+] kernelsu module resident
exploit exit=0
KernelSU module loaded
Restored ftrace state
```

No BakaSU `full_version` was loaded. A harmless init-log permission
message (`can't create /data/local/tmp/ksud-init.log: Permission denied`)
was followed by the payload's verified init stages and a Working manager.
The SukiSU Nova screen shows **Working**, LKM, Custom, Jailbreak mode,
Manager v3.0.0 (35000-6), kernel full version `v3.0.0-a900f6d8@release`,
Hook Type Tracepoint Syscall Redirect, kernel g8d676, UID0 active.
Shark-en History gained one new row: **SukiSU Nova / Success 8.8s /
06:56:26 / OnePlus 12 / 6.1.157**. This is **1/3** clean-boot success;
the previous 20627 failed row remains in History.

### Active-root verify guard confirmed

After success the Home button reads Verify / root again. Tapping it shows
the same untested-manager confirmation; after Continue the app logs:

```text
pick: wireless=false stellar=false shizuku=true
Root already active; skipping exploit to avoid a duplicate run. Reboot to run again.
```

The Toast says temp root is already active and skips the exploit. There is
no `Starting CVE...` line and no new History row: History still has the same
three visible entries (new Nova Success, previous Nova Failure, earlier
KernelSU Success). `kernelsu` stayed resident and SELinux Enforcing.
This confirms the guard did not invoke the native UAF again.

The device must now be rebooted before any second v2 attempt. A normal
`adb reboot` is acceptable: it restarts the kernel and clears the
boot-scoped module. Two more consecutive successful new-boot runs with
complete logs/screenshots are required before promotion. If they use adb
reboot, describe the series as one physical cold boot plus two software
reboots, not as three physical cold boots. (Owner clarified 2026-12-29:
the earlier full power-off/on requirement was too strict for this check.)

## Trials 2 and 3: 3/3 reached, promotion

The owner asked the agent to perform the remaining two trials. After the
first success, one `adb reboot` created a new boot with boot_id
`be8b7cbb-4ecb-465d-8369-ec0b2cb7a54b`, boot reason `reboot,shell`, uptime
51.95s when checked, SELinux Enforcing, and no module. Shizuku-Next was
started through its Start button over USB ADB (adbd reset and reconnected;
transport adb UID2000); Shark-en got Shizuku permission via Allow once and
kept Nova selected. The single One-click attempt at 07:05:46 produced:

```text
[ksu] scan apk=.../com.sukisu.nova-.../base.apk
[ksu] candidate=.../lib/arm64/liblaapkjdiji.so size=6849760
[ksu] candidate version=ksud 3.0.0 (uapi: 6)
[ksu] selected=.../lib/arm64/liblaapkjdiji.so
[ksu] late-load rc=0
exploit exit=0
KernelSU module loaded
Restored ftrace state
```

Nova showed Working/LKM/Custom/Jailbreak mode, v3.0.0 (35000-6), kernel
full version `v3.0.0-a900f6d8@release`; History gained Success 6.3s at
07:05:46. There was exactly one `Starting CVE` line and no
`Root already active` line in the saved logcat.

A second `adb reboot` created boot_id
`4124fec7-fd22-4e2a-b783-a4dc56e00dfc`, boot reason `reboot,shell`,
uptime 50.61s when checked, SELinux Enforcing, and no module. The same
Shizuku Start + Allow once + Nova setup was used. The single One-click
attempt at 07:07:53 again selected `liblaapkjdiji.so`, reached
`late-load rc=0`, uid0 module resident, `exploit exit=0`, restored ftrace,
and showed Nova Working with the same kernel full version; History gained
Success 10.1s at 07:07:53. Its saved logcat also had exactly one
`Starting CVE` line and no `Root already active` line.

The combined History screen showed three consecutive Nova Success rows:
**06:56:26 (8.8s, full power-cycle), 07:05:46 (6.3s, adb reboot), 07:07:53
(10.1s, adb reboot)**, followed by the earlier 20627 Failure. All used
app20628, SukiSU Nova3.0.0 (35000-6), Shizuku-Next, the same CPH2573
17.0.2.300 kernel. The owner explicitly accepted adb reboot for the two
remaining trials, so the verified result is **3/3 new-boot successes**,
not three physical power-cycle cold boots.

Stable 2.6.12 removes the experimental-only gate for the fix on the exact
kernel and adds Nova to the verified manager list only for that kernel.
The successful test build did not have that final gate/verification-policy
change; its release check is compile/CI plus the recorded identical runtime
path (the fix library was already the selected runner).

Evidence files: `device-test\logcat-trial2.txt` (SHA-256 `e854fed1…`),
`t2-after-run.png`, `t2-history.png`, `logcat-trial3.txt` (`396b7e94…`),
`t3-after-run.png`, `t3-history.png`. Each log was captured after its single
attempt; no retry was made in any of the three boots.

## Stable release

Stable **2.6.12** was published from commit
`645017e839c102b904e7cf238f1b5115f49a9784` by release workflow run
52396501885 (success):
<https://github.com/kpgc10kai/Shark-en/releases/tag/Shark-en_2.6.12>.
GitHub reports it as Latest, non-prerelease, published
2026-12-28T22:14:41Z.

- Official APK: `Shark-en_2.6.12.apk`, 45,149,962 bytes, SHA-256
  `d628b8fad2fcbd89b423199f2631d90369dc1c8d4606d354ceed312f33bea696`
  (matches the GitHub asset digest).
- versionCode **20612**, versionName **2.6.12**; v2 APK signature verifies
  with the official `CN=Shark-en Stable` certificate SHA-256
  `6fdce1b179800cc1bd08149642913848b0c2f9db3f51e5daebdc9cd5fdaa9f36`.
- `libk61157.so` is still 2,579,856 bytes / `335312e8…d047`;
  `libk61157fix.so` is 2,456,256 bytes / `32950ff9…832d` (the tested v2
  runner). The local prebuild with the experimental flag unset compiled
  and assembled successfully; its generated BuildConfig had
  `ALLOW_EXPERIMENTAL_PROFILES=false`, versionCode20612, versionName2.6.12.
- Main android-build run 52396494549 for `645017e` completed successfully.

The stable release uses the same runner already proven in the three runs;
the only post-test changes make it available without the experimental flag
and remove the Untested manager warning for Nova on this exact kernel.
