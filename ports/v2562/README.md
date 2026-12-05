# vivo X300 Ultra (V2562) 6.12.58 CVE-2026-98260 Adaptation

The X300 Ultra cannot use Shark's 6.12.58 chain as-is: vivo's `vr.ko` /
`hooks_defend` stack vetoes `ksud late-load` with `-EPERM` and kills tampered
tasks. This port carries the ladder that was proven on the device for two weeks
(the `vivoTimer` timer17 PoC, v108) as its own entry point: `libv2562.so`.

`libk61258.so` (OnePlus Pad3 Pro / Pad Mini, `g7704a1ae279b`) is untouched.

## Status

Stable. Verified end to end on 2026-11-26 from the built `libv2562.so`,
both as the `shell` uid (what Shizuku gives the app) and from the Shark UI
itself. The final build also completed 10/10 app-driven cold boots (5.5-7.8 s
from tap to `kernelsu module live`, 10-13 s until `su` answered). The adb soak
had 27/30 roots; 3 landed zero-write plants panicked in `release_task`, a known
class documented under Failure modes.

Representative log:

```
PROFILE_V2562=6.12.58-android16-6-g09eda8c8505a-ab15950084-4k
[stage] manager LKM patch rc=0 missing=0    (manager extract, 228/228 symbols)
ALLOWLIST_PATH=1
[+] LKM staged /data/local/tmp/ksu-p.ko slide=0x1190e00000
PLANT_OK: caps ready (enforce=Enforcing, gate wipe + direct finit running)
[gc] /data/adb o+x rc=0
MODULE_LOADED
[+] ROOT: kernelsu module live
[+] selinux restore rc=0 enforce=1
KSUD_INSTALL_RC=0
ALLOWLIST_STAT 600 2000:2000 /data/local/tmp/.ksu
ALLOWLIST_PERSIST=ok sizes=1576/1576 restored=false
KSU_STAGES_LOG=POST_FS_DATA_RC=0 SERVICES_RC=0 BOOT_COMPLETED_RC=0
uid=0(root) gid=0(root) ... context=u:r:ksu:s0
SU_ID_RC=0
MANAGER_START=com.rifsxd.ksunext/.ui.MainActivity attempt=1
DONE
```

The boot-stage replay restarts zygote (the installed hide-my-applist module
does it from `post-fs-data`), so it now runs **only when "Soft reboot after
root" is enabled**: with the toggle off the run finishes without restarting
the device, and the modules come up on the next normal boot. With the toggle
on the replay is still the last step, and the zygote restart can kill the app
driving the run; root, the persisted grants and the modules are already in
place at that point.

Origin device and image:

- vivo X300 Ultra (V2562, SM8750), bootloader locked, SELinux Enforcing
- OriginOS 16.0.7.10 W30 and 17.1.6.41 W30 (same kernel image)
- Kernel `6.12.58-android16-6-g09eda8c8505a-ab15950084-4k`
- Manager: KernelSU-Next v3.4.2 (`com.rifsxd.ksunext`) by default. The app
  offers every Shark manager on this chain; each loads its own extracted LKM.
  KernelSU-Next stays the default. Every manager was proven on this device on
  2026-12-06 with the wide table: 3/3 cold boots each from the runner, and one
  app-driven run each (FinaSU last).
- PoC: `timer17` v108 upstream, locally v109 (wait-loop idle fix)

The two steps the vendor reacts to are now off by default, and with them off
the phone no longer resets: `vr.ko` `funcs[]` wipes (`nowipe`) and the
post-root cred-restore plant (`norestore`), see Timing. The capability-mask
failure class is gone in this build: the mask always lands with `CAP_SYS_MODULE`
and `CAP_SYS_ADMIN` set on the first plant, so the child never re-plants at GO
and the BPF load never takes `EPERM`. What is left is the reclaim race below;
on a busy boot it can miss every plant and the run then fails (or lands past
the 120 s cap) without resetting the phone. A landed plant can still panic, see
Failure modes: 3 of the last 30 soak boots, every one on a zero-write plant.

Driven from the app UI on 2026-12-05 (Shizuku, One-click root, cold boot each
time), `libv2562.so` rooted the last 10 of 10 runs: 5.5-7.8 s from tap to
`kernelsu module live`, 10-13 s until `su` answered. The 1-in-5 failure seen on
the earlier build was a PS_HOLD panic 22 s after the tap. The activity is not
direct-boot aware, so the phone must be unlocked after boot or Android hides
the component (`am start` reports the class does not exist), and a tap before
Shizuku finishes connecting runs the wireless-ADB pairing instead of the
exploit, so the tap has to be repeated once it reports connected.

The ladder no longer loses runs to these reproducible races:

- **Capability mask.** `cap_effective` is set to the victim node's address, so
  the caps are whatever that page address carries, and both bit 16
  (`CAP_SYS_MODULE`, the `finit_module` check) and bit 21 (`CAP_SYS_ADMIN`,
  the BPF load) are needed. Accepting a bit-16-only mask was the whole EPERM
  failure: the child saw the mask lacked bit 21 at GO, re-planted in a loop,
  and the last round could time out with a stale value and load BPF with no
  caps. The bits are pfn bits, so a whole 8 KB slab either has them or does
  not, and they are anti-correlated on some boots: one boot made 54 attempts
  on pages that never carried both, because re-rolling the victim slot means
  re-rolling the whole pool from a fresh fork. A cap plant therefore arms
  every timer, the parent scans the pool and picks a page that has both bits,
  preferring the node offset `0x1978`, and the child disarms the rest. The
  write still sees the single-armed-node geometry of every other plant; the
  choice is made inside one pool, where dozens of usable pages exist.
- **Victim slab ownership.** The plant reclaims the victim slab page from the
  buddy, which only happens if the target's exit empties that slab. A slab
  holding even one POSIX timer owned by another process can never empty, and
  across 345 measured plants such a victim landed once in 36 attempts while a
  fully owned one landed 116 times in 309. Mode 2 therefore only picks fully
  owned pages, and the single-armed modes re-fork instead of spending a window
  on a slab that cannot come back.
- **Burst timing.** The timers are freed by the target's exit, which happens
  before the zombie is observable, so a spray released after `wait_zombie` is
  already late: on a busy boot another allocator takes the page in that gap
  and the plant misses with no free record. The spray is now released before
  the target is let go, and the second wave is released at the zombie whether
  or not the free record survived the kmem trace flood.
- **BPF gatekill load.** The vendor re-forces SELinux enforcing on a ~250 ms
  poll; when the load lost that race the child had no gates and the parent
  waited 130 s. An `EPERM`/`EACCES` load now asks the parent to re-fire the
  `selinux_state` write and re-GO, up to 8 rounds.
- **Ordering before `finit_module`.** Two writes have to be fresh at the same
  moment: the `load_module` `pre_handler`s (the vendor re-arms them on its
  poll) and `cred->cap_effective` (the vendor restores it within a few hundred
  milliseconds, so a mask planted 0.5 s before GO was already gone and the BPF
  load took `EPERM`). The child therefore checks its effective caps with
  `capget` at GO and asks for a re-plant (`pg[24]=2`), and the last handshake
  (`pg[24]=4`) has the parent wipe the live non-zero gate words and then plant
  the capability mask in one burst; the child finits on the ack. The
  notifier head is zeroed before that window, not inside it. The first
  `pre_handler` is the module's own kprobe: the vendor re-arms it, every
  successful run finished with it still non-zero, and retrying it only cost a
  ~5 s round, so the later rounds skip it and stop when nothing else is left.
  A wipe plant lands about half the time (the reclaim race), so the parent
  retries a missed gate once inside a round. The phase is bounded to three
  rounds and 12 s: a gate the vendor kept re-arming used to eat 46 s of the
  budget on a boot whose module had already loaded with that gate non-zero,
  and a finit that does gate still hits the EPERM handshake. The runner's
  module budget is 90 s for this port: at 40 s a slow boot was cut off
  mid-round and reported `LATE_LOAD_FAIL` while the exploit was still wiping.

## Timing

Root is delivered by `finit_module`, so the run is dominated by the plant
count. A plant that lands takes ~0.4-0.7 s (setup) plus the free window; one
that misses costs the window. The last two soaks with this build, plant start
to `MODULE_LOADED` (2026-12-05, `nowipe norestore`, 1.2 s window):

- 6.4-16.2 s across 27 of 30 boots, median ~11 s; the wall time from the
  settled runner start to `DONE` is 21-30 s. The longest clean streak is 10
  consecutive boots.
- 19.1-25.3 s on the picker boots before the wipe-round and budget changes
- 45-62 s before the cap-bit and slot changes

The boot-to-boot variance is the dominant effect, not the plant policy. On a
quiet boot the first cap plant takes a page with both bits, the gates land on
the first or second try, and the run is done in 15-25 s. On a busy boot the
victim page is never returned to the buddy - `free_seen=0` with the kmem trace
still delivering records, i.e. the slab cache keeps the empty slab on its
partial lists - so every plant misses however many are tried. One such boot
planted 36 pages with 0 frees, and 120 s expired. Freeing the page earlier or
reaping the zombie early is not safe (see below), so the plant now spends the
window then moves on, and the ladder retries as long as its budget allows.

The two release timings of the victim slab page are what the window has to
cover. Either the page is released by the kill and the spray takes it 2-160 ms
after the free record, or the page stays pinned by the held zombie and only
reappears ~9.1-10.0 s later, when the vendor's own collector reaps it. The
spray is spent long before the late release, so waiting it out cannot convert
those pages into hits - it only costs time (an 11 s window saw the free at
9.1 s and still missed). Fast-fail is therefore the policy: 1.2 s window, then
let the slot policy move on. The first few plants of a boot miss and the rest
land, which is why a boot pays ~5 windows once and then runs at ~0.5 s/plant.

Reaping the zombie is what releases the pinned page, but doing it early is
fatal: `reapnow` (reap at burst start) and `reapmiss` (reap after a miss, then
keep watching) both showed the page becoming free immediately, and `reapnow`
took the phone down on the first plant. A reap at burst start frees a node the
timer wheel still references. The kernel's own late reap is the only safe one.

The free record is now watched for the whole teardown instead of after it: the
page is freed during the kill, i.e. before `wait_zombie` returns, so a scan
that starts at the zombie only works when the record happens to survive the
system's kmem trace flood. A reader thread over all eight per-cpu raw pipes
runs from before the timer is armed, so the record cannot be lost to the gap
between the free and the burst.

`vr.ko` `funcs[]` wipes are lethal on this image: with them the tree dies at
plant 3-4 (`vr wipe hook 7/14`) and the phone resets. Without them the same
ladder roots. That reverses the earlier finding, which was measured before the
free watcher and the bit-16-only mask.

The cred-restore plant is lethal after root: with it, every run that reached
`MODULE_LOADED` reset the phone ~29 s later, inside the restore plant. The
forged cred is left in the parked child instead; the vendor's scan may kill
that process, the module and root survive it. Leaving the phone with
`enforce=1` still happens after the skip.

Writing FULLCAP into `cap_effective` instead of the address trick was tried and
rejected: the vendor kills the process tree within seconds.

## Process lifetime

The `wait verify` child (and its finit grandchild) used to spin for their
whole lifetime. On a failed or parked run the orphaned child pegged one core
until reboot; on success the post-finit hold and the root heartbeat spun
forever too. v109 keeps the established syscall-free spin only for the
cap-plant to GO window: before it, the child idles on the go pipe
(`POLLHUP` = parent gone) and the parent raises shared-page `pg[50]` just
before it first writes the child's cred. The armed spin and the post-GO
verdict hold are wall-clock bounded, and the successful hold/heartbeat block
in `pause`/`usleep` instead of yielding.


## Why this needs a separate chain

| Shark 6.12.58 chain | X300 Ultra |
| --- | --- |
| fake cred, then `ksud late-load` | `ksud`/`init_module` is refused: `hooks_defend.ko` registers a `module_notify_list` COMING notifier that returns `NOTIFY_BAD` (`-EPERM`) before `parse_args()` |
| one zero write to `sys_exit` tracepoint | `vr.ko` registers dynamically; the syscall-entry killer is a kprobe, and the vendor hook table needs 11 qwords nulled |
| no BPF | the `load_module` kprobes live in `hooks_defend.ko`'s module `.bss` (module KASLR), so the child locates their `pre_handler` fields with a `BPF_PROG_TYPE_KPROBE` program reading `kprobe_table` |
| `ksud` loads the manager LKM | the grandchild calls `finit_module` on a symbol-baked LKM with `allow_shell=1` |

## Ladder

1. `vr.ko` vendor-hook dispatch wipe: `VR_HOOK_FUNCS[4..13]`. Hooks 0..3 are the
   cred `rvh` hooks and stay armed (nulling them panicked the Pro). Disabled on
   this image by default (`nowipe`): see Timing.
2. `cred->cap_effective := <canonical kernel pointer>`. The written value is
   the planted node address, so the mask's low bits are the victim page's.
   A cap plant arms every timer and the child disarms all but the page the
   parent picks, so the parent can choose one that carries `CAP_SYS_MODULE`
   (bit 16) and `CAP_SYS_ADMIN` (bit 21) before the write; the mask is usable
   on the first plant. The child re-checked this mask with `capget` at GO,
   because the vendor restores the field within a few hundred milliseconds.
3. `selinux_state.enforcing = 0`. The write is vendor-watched; the window is
   ~130 ms, and the parent re-fires it on demand.
4. The child loads the BPF gatekill program, reads `kprobe_table` and the
   `hooks_defend` module list, and the parent zeroes six `pre_handler` fields.
5. `module_notify_list + 0x40` (chain head) is zeroed, so the COMING notifier
   returns `NOTIFY_DONE`.
6. As the last act before the finit the parent re-wipes the gate `pre_handler`s
   the vendor re-armed and re-plants the capability mask in the same burst
   (both expire in a few hundred milliseconds), then the grandchild
   `finit_module`s the staged LKM with `allow_shell=1`.
7. The grandchild, still holding the forged cred, `chmod`s `/data/adb` to
   `0711` (`CAP_FOWNER`) as soon as the module is live; the parent then
   restores the cred, runs `ksud debug su` + `setenforce 1`, and parks.
8. The runner runs `ksud install`, then moves the grant store to
   `/data/local/tmp/.ksu` and proves one real save. See "Integration points"
   for why the late-loaded LKM cannot use `/data/adb/ksu/.allowlist`.
9. With "Soft reboot after root" enabled it replays the userspace boot stages
   (`post-fs-data`, `services`, `boot-completed`) once per boot, because a
   direct finit never runs them (see below).

`/proc/sys/kernel/kptr_restrict` and `dmesg_restrict` writes are **vendor-trapped**
on this build and are skipped; all LKM symbol addresses are baked in userspace.

## Constants (`g09eda8c8505a-ab15950084`)

```
STATIC_TIMER_SITE       0xffffffc080517744   TIMER_SITE_LOW21   0x117744
COPY_PROCESS_LOW21      0x1d7440             OFF_TASK_CRED      0x900
SELINUX_STATE           0xffffffc0827c69a0   PANIC_ON_WARN      0xffffffc08252afe0
INIT_CRED               0xffffffc082553840   ROOT_USER          0xffffffc082552370
INIT_USER_NS            0xffffffc0825520f8   INIT_UCOUNTS       0xffffffc082553d08
INIT_GROUPS             0xffffffc082553838   SEC_PREP_CREDS     0xffffffc0802a1d84
KPROBE_TABLE            0xffffffc08279fb68   MODULE_NOTIFY_LIST 0xffffffc0825d7728
MODULE_NOTIFY_HEAD_OFF  0x40                 SELINUX_BLOB_OFF   0x18
```

The 228-entry symbol table (`exploit/payload/v2562_syms.txt`) is the kallsyms
extract used by the PoC; the plant adds the runtime slide.

## LKM handling

Several symbols the KernelSU LKM needs (`alt_cb_patch_nops`,
`arm64_use_ng_mappings`, `caches_clean_inval_pou`, ...) are not exported by the
vivo kernel, so the module loader cannot resolve them. `exploit/src/ko_patch.inc`
(the x300p-cn `ko_patch` transform, compiled into the runner) turns every
`SHN_UNDEF` symbol into `SHN_ABS = link_addr + slide`, rewrites the `track_throne`
`init_cred` reference (`ADRP`+`LDR` -> `ADRP`+`ADD`), NOPs the `setenforce` call,
and sets the vermagic to the running release.

Each manager loads its own `android16-6.12_kernelsu.ko`, so the root environment
is the manager's native one. Source order:

1. `ksud debug extract-binary android16-6.12_kernelsu.ko` from the installed
   manager. KernelSU, KernelSU-Next, FinaSU, BakaSU, SukiSU Ultra and SukiSU
   Nova all ship this subcommand.
2. If extraction fails or the module needs a symbol the table does not carry,
   the bundled image is used **only when it belongs to that manager**
   (the runner sets `PYB110_KO_FALLBACK`): KernelSU-Next falls back to
   `exploit/payload/v2562_ksu.ko`, YukiSU to `exploit/payload/yukisu_ksu.ko`
   (its ksud has no `debug extract-binary`). Any other manager fails with
   `FAIL=stage-lkm manager=<pkg>` instead of loading a foreign driver.

Two symbol tables travel with the runner:

- `exploit/payload/v2562_syms.txt` (228 entries) is the original KernelSU-Next
  table. Next always uses it, so the verified path patches exactly as before.
- `exploit/payload/v2562_syms_all.txt` (442 entries) is the union of every
  manager's imports, resolved from the matching firmware kallsyms image: 441
  symbols imported by the seven 6.12 LKMs, plus `init_cred`, which `ko_patch`
  appends to the import list. It is used by every non-Next manager.
  `ports/v2562/tools/gen-manager-syms.py` regenerates it from `ksyms-fw.txt`
  plus the manager LKMs.

The payloads and the symbol table are embedded in `libv2562.so` and written to
`/data/local/tmp` by the runner, because the shell-uid plant cannot read
app-private assets. The patched image is always `/data/local/tmp/ksu-p.ko`,
which the fake-cred child pre-opens before any tamper.

FinaSU, BakaSU, SukiSU Ultra and YukiSU crown their manager from
`track_throne()`, and vivo breaks that scan twice:

- `/data/system/packages.list` ends with two-field `shared uid` lines, so the
  kernel's uid token keeps the trailing newline, `kstrtou32()` fails and the
  parse stops before any crown is attempted.
- the scan opens the file with the module's own `ksu_cred`, which vivo's policy
  refuses on `packages_list_file` (`EACCES` in `do_track_throne`).

Without a crown the manager shows "Not installed" even though `su` works. After
a successful load the runner builds the same list with a third field on those
lines, moves it in carrying a temporary `system_data_file` label (readable by
both the old and new forks, `CROWN_PL_RC=0`) so the `packages.list` watcher
re-runs the scan, then restores the original bytes, owner, mode and
`packages_list_file` label. KernelSU, KernelSU-Next and SukiSU Nova crown at
load and are left alone. The v2502 chain only needs the rename
(`MANAGER_CROWN_RC`), because its Pro `packages.list` parses and its policy
lets `ksu_cred` read it.

### Payload provenance and reproducibility

`exploit/payload/v2562_ksu.ko` is not a Shark build. It is the release
`android16-6.12_kernelsu.ko` embedded in the official KernelSU-Next v3.4.2
manager (`com.rifsxd.ksunext`, versionCode 33355), extracted verbatim with
`ksud debug extract-binary android16-6.12_kernelsu.ko`. Upstream source is tag
`v3.4.2` = commit `4c706b5938665866ebe16944a481a7b91e3396af`, and their
`.github/workflows/ddk-lkm-ksu.yml` builds the module for KMI `android16-6.12`
with:

- container `ghcr.io/ylarod/ddk-min:android16-6.12-20260828`
- `cd kernel && CONFIG_KSU=m CC=clang make`
- `llvm-strip -d`, artifact `android16-6.12_kernelsu.ko`

The file is committed unchanged; `ko_patch.inc` is applied in memory on the
device (symbols to absolute addresses, `track_throne` cred, vermagic). To
re-check the hash against a manager install:

```sh
K=$(pm path com.rifsxd.ksunext | sed 's|package:||; s|/base.apk$||')/lib/arm64/libksud.so
printf 'ksud debug extract-binary android16-6.12_kernelsu.ko /data/local/tmp/k.ko\nsha256sum /data/local/tmp/k.ko\n' |
    "$K" debug su
```

It prints the hash in `exploit/payload/v2562_ksu.ko.sha256`, so the payload can
also be checked without a device with `sha256sum -c`.

`exploit/payload/yukisu_ksu.ko` is the release `android16-6.12_kernelsu.ko`
inside the official YukiSU v1.9.0 APK (`org.rouyashiki.yukisu`), byte-identical
to the v1.9.0 asset published at
<https://github.com/Rouyashiki/YukiSU/releases/tag/v1.9.0> (1,868,992 B,
SHA-256 `be6612a8…f0dab438b`); the runner-build job downloads that asset and
`cmp`s it against the bundled copy. That ksud stores its eight KMI modules as
one XZ stream instead of exposing `debug extract-binary`, so the runner stages
the 6.12 image itself. Hash in `exploit/payload/yukisu_ksu.ko.sha256`.

`libv2562.so` is built from this tree with Rust 1.99.1 and NDK 28.2.13676358:

```sh
cd exploit/rust-kplant
export ANDROID_NDK_HOME=$HOME/Android/Sdk/ndk/28.2.13676358
export CARGO_TARGET_AARCH64_LINUX_ANDROID_LINKER=$ANDROID_NDK_HOME/toolchains/llvm/prebuilt/linux-x86_64/bin/aarch64-linux-android31-clang
CARGO_TARGET_DIR=target/v2562 cargo build --release --target aarch64-linux-android \
    --no-default-features --features v2562
```

The result is 2,899,960 bytes, sha256
`b8da3aadbf691bf0b0075ac82d86bd500c844929ae8f30bf123b855444fd52f8` (the
committed file).
`.github/workflows/runner-build.yml` builds `k61258` and `v2562` with the same
Rust and NDK versions, verifies the LKM checksum and reproduces this hash byte
for byte. `build-all.sh` rebuilds every runner; the other `lib*.so` in the tree
are the untouched binaries from `main`.

## Integration points

- New feature `v2562` in `exploit/rust-kplant` -> `libv2562.so`.
- `PROFILE_BY_RELEASE` maps the exact release to `ExploitKind.V2562`.
- The runner passes `__plant fast manager=<pkg>`; `fast` stops the PoC's
  soft-reboot watcher, since Shark's Extras toggle owns that.
- The runner also passes `PYB110_MANAGER` (name) and `PYB110_KO_FALLBACK`
  (`1` only for Next and YukiSU), so the plant never pairs a manager with a
  foreign bundled LKM.
- After root, FinaSU, BakaSU, SukiSU Ultra and YukiSU get the repaired
  `packages.list` moved in and out again (`CROWN_PL_RC`) before the manager is
  launched; that is what makes the app show "Working" instead of "Not
  installed".
- `PYB110_KSUD` is mirrored to `/data/local/tmp/ksud` and `ksud-mgr` (the child
  and grandchild re-exec with a fixed env and cannot inherit it).
- `wait_module` accepts `kernelsu` and `kernelsv` and waits up to 300 s.
- vivo ships no `su` on PATH and `/system` is read-only, so every post-plant
  step goes through `ksud debug su` (the PoC's `/data/local/tmp/su` was exactly
  that shim). `wait_su` checks `uid=0` from the same call.
- The manager launch resolves the launcher component *before* `am force-stop`
  and then calls `pm unstop`: a stopped package resolves to no activity, which
  used to strand the manager on the `monkey` fallback.
- The boot stages are replayed once per boot (marker
  `/data/local/tmp/.ksu-stages-<boot_id>`, log `ksu-stages.log`) only when the
  Extras "Soft reboot after root" toggle is on (`PYB110_SOFT_REBOOT=1`). With
  the toggle off the runner logs `KSU_STAGES=skipped` and leaves the stages for
  the next normal boot; root and the persisted grants still work, modules stay
  unmounted until then.
- The replay is the **last** step for a reason: the installed hide-my-applist
  module (`hma_oss_zygisk`) restarts zygote from its monitor
  (`zygote restart requested...` in `ksu-stages.log`), which kills every app
  process, including the Shark app that started this run. Everything before
  that point is durable, everything after it (SUID check, manager launch,
  `DONE`) may never run. `SYSTEM_RESTART` in `/data/system/dropbox` at the
  moment of the root is this, and it only happens when the toggle asked for
  the soft reboot.
- `MANAGER_START=retry ...` in the log is expected: right after the stage
  replay the hide-applist module is re-injecting into system_server and every
  third-party package query fails for a minute or so (`Error: Activity class
  ... does not exist`, `No activities found to run`), so the launch is retried
  every 4 s instead of giving up. `MANAGER_START_FAILED` means the app was
  never reachable; the manager still opens normally from the launcher.
- `su` needs `/data/adb` to be searchable *before* it works. vivo's `su_compat`
  execs `/data/adb/ksud` with the caller's creds, and init leaves `/data/adb`
  `0700 root`; a normal boot lets the installed `deVivo` module `chmod 711` it
  from `post-fs-data`, which a late load never replays. Without it every `su`
  exits 0 having run nothing: `ksud install` no-ops, the boot-stage replay
  no-ops (see `KSU_STAGES_NOOP`) and the manager dies with "The main shell died
  during initialization". Step 7 of the ladder does the `chmod` from the plant,
  while the forged cred still has `CAP_FOWNER`.

- `ksu_cred` is `prepare_creds()` from the *finit task*, so it inherits the
  shell/app uid instead of root. `ksu_load_allow_list()` (module init) and
  `do_persistent_allow_list()` (init task_work under `override_creds`) both
  open the grant store with those creds, and `/data/adb` is `0700 root` (init
  resets it every boot), so both fail with `-EACCES`
  (`save_allow_list create file failed: -13`) and grants cannot persist.
  `escape_to_root_for_init()` does not help: it only switches the SELinux
  domain, the uid stays. The staged LKM is therefore patched to keep the store
  at `/data/local/tmp/.ksu` (`ko_patch` prints `ALLOWLIST_PATH=1`, 20 chars so
  it replaces the 24-char original in place). Same filesystem, persists across
  reboots, traversable by any uid, and the file is owned by the planting uid,
  so the kernel reads and writes it untouched. The runner migrates an existing
  file, keeps `/data/adb/ksu/.allowlist` as a symlink for the manager's
  backup, and re-applies the shell entry as a probe
  (`ALLOWLIST_PERSIST=ok`). The kernel reads the store inside
  `finit_module`, before the runner can migrate, so the first boot with the
  relocated store loads an empty list: the probe detects the shrunk save,
  restores the old file and reports
  `ALLOWLIST_PERSIST=lost-entries-restored-reboot`. Reboot once (or just run
  Shark again after the reboot) and the entries load normally. Do **not** try
  to fix this with cred writes: the vendor hard-reboots within seconds of a
  uid/fsuid field write (verified) and panics deterministically on a
  cred-pointer swap to `init_cred`.
- vivo has no Oplus guard/riskdetect/screenshot services, so those Extras are
  hidden and skipped. SUSFS is not exposed on this chain yet.

## Failure modes

- Every failed plant parks without reaping; a reaped uncontrolled timer node
  panics this kernel. **A cold reboot is the only cleanup after a failed run.**
- A landed plant can still panic, and it panics inside the reap. The erase that
  lands the write also leaves that CPU's cached hrtimer root pointing at the
  target word, so a later timer event on the same base can walk a module word as
  a timer. It is not a reclaim miss: `burst hit=1` is only recorded for a page
  allocation performed by one of our own spray threads, and the victim slab is
  required to be fully owned before the plant starts. Leaving the target
  unreaped avoids the panic but loses every write, because the timer is erased
  during `release_task`; the reap therefore stays. Measured 3 panics in the
  last 30 boots, on the `selinux_state`, module-notify and gate zero-writes.
  After a panic the phone can take several minutes to boot, or land in vivo's
  USB repair mode until it is power-cycled.
- `STALE_PLANT` from the runner means a parked plant survived; reboot before
  retrying.
- The `selinux_state` write is watched. If the run parks at the cap plant, the
  child died before the window; reboot and retry on a clean boot.
- `rd prog_fd=-1` with "program of this type cannot use helper
  bpf_probe_read_kernel#113" means the capability mask was not in place at
  load time: `SOCKET_FILTER` gets that helper only for a `bpf_capable()` caller.
  The cap plant now picks a page with bits 16 and 21, so this should only
  happen if the vendor restored the cred between the plant and GO and the
  GO-time re-plant timed out. The phone stays up, so reboot and retry.
- A run where every plant reports `free_seen=0 burst hit=0` is a busy boot: the
  victim slab never reaches the buddy, so no plant can land. The phone stays
  up and the run parks; reboot and retry when the device is idle.
- With `norestore` a forged cred is deliberately left in the parked child. The
  vendor scanner may kill that process later; the module, the allowlist and
  root are unaffected.
- If the manager LKM cannot be extracted and patched, the plant fails with
  `FAIL=stage-lkm manager=<pkg>` and exits before triggering anything. Only
  KernelSU-Next and YukiSU fall back to their own bundled image; every other
  manager refuses a foreign driver on purpose.
- An empty Superuser list after a run means the boot stages did not replay
  (the toggle is off, or this was the first boot with the relocated store, see
  above): the list the manager shows is the kernel's in-memory allowlist,
  seeded by the load inside `finit_module` and by the module `post-fs-data`.
  The file itself is intact; rerunning Shark with the toggle on replays the
  stages (`KSU_STAGES=already-run` when this boot already did), and they seed
  the list from `/data/local/tmp/.ksu`.
- `ALLOWLIST_PERSIST=fail` means the kernel could not write its grant store at
  all. Root still works, but manager grants will not survive a reboot; check
  the `ALLOWLIST_STAT` lines and `save_allow_list create file failed: -13` in
  dmesg. `lost-entries-restored-reboot` means the save worked but the kernel
  had loaded fewer entries than the file held (the probe then puts the file
  back): expected exactly once, on the first boot after the store moved, fixed
  by the next reboot.

## Provenance

The ladder, constants and thresholds come from the local `vivoTimer` timer17
PoC (v108), which is itself adapted from
[woshigenm/CVE-2026-98260](https://github.com/woshigenm/CVE-2026-98260) (MIT).
`ko_patch.inc` comes from the x300p-cn handoff used by the same PoC.
