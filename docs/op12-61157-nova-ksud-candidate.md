# OnePlus 12 CVE61157 Nova ksud-handoff candidate (issue #254)

Status: **UNVERIFIED experimental candidate; no device test yet.** This is a
bug fix candidate for a supported OnePlus 12 kernel, not new-device support.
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
