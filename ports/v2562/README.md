# vivo X300 Ultra (V2562) 6.12.58 CVE-2026-99491 chain

The X300 Ultra cannot use Shark's shared 6.12.58 ladder as-is. vivo's `vr.ko` /
`hooks_defend` stack vetoes `ksud late-load` with `-EPERM`, so the manager LKM
has to be finit'ed directly from the exploit process. The 17.1.7.6 OTA also
patched CVE-2026-98260, the timer chain this port used until then, while
CVE-2026-99491 stays unpatched on both 17.1.6.41 and 17.1.7.6. This port
therefore runs the wacom HID use-after-free on both builds and carries its own
entry point: `libv2562.so`.

`libk61258.so` (OnePlus Pad3 Pro / Pad Mini, `g7704a1ae279b`) is untouched.

## Status

Verified end to end through the Shark UI on 17.1.6.41 (2026-12-10, debug build,
FinaSU): module live, `su -c id` returns uid 0, SELinux back to Enforcing, and
FinaSU reports Working with its existing superuser and module lists. Two
adb-driven runs of the same chain preceded it on the same firmware.

17.1.7.6 (`ga0924fec0959`) is verified the same way (2026-12-10): seven
app-driven cold boots all reached `finit rc=0`, module live, `su -c id` uid 0,
SELinux back to Enforcing, and FinaSU keeps its existing data and reports
Working. The OTA patched CVE-2026-98260 but not 99491, so one runner roots both
builds.

FinaSU 2.0.4 (33428, UAPI 7) was verified with its stock APK-extracted module
on 17.1.7.6 (2026-12-15) through an app-driven cold boot: the runner extracted
the 622,648-byte `android16-6.12_kernelsu.ko`, patched all 247 imports
(`PATCHED=247 MISSING=0`), restored Enforcing, `su -c id` returned uid 0,
`ksud debug version` reported `Kernel Version: 33428`, and the manager
launched and reported Working (33428-7). Re-saving the shell profile through
the manager-UID ioctl rewrote `/data/local/tmp/.ksu` in place (same 7848
bytes, owner and mode), confirming grant persistence.

Representative log from a FinaSU 2.0.4 run on 17.1.7.6:

```
V2562_PAYLOAD manager=finasu ota=true release=6.12.58-android16-6-ga0924fec0959-ab16880834-4k dir=... ko=500656 bytes syms=15441 bytes
[stage] extract '.../libksud.so' debug extract-binary android16-6.12_kernelsu.ko '.../manager.ko'
[+] slide=0x188aa00000
[i] enforce=0
[+] agent=10486 cred=0xffffff8a254256c0
    [after root+caps] Uid:	2000	2000	2000	0
    [after root+caps] CapEff:	0000000e0005000e
created=401 total=495 resolved=398 fallback=45
guard text=0xffffffd906ccd000+0x4000 vr=0xffffffd9075fd000+0x5000 mods=613
kprobes total=96 hit=7 wiped=7
ko_patch=0 missing=0
TRACK_THRONE=no_reloc
ALLOWLIST_PATH=1
PATCHED=247 MISSING=0 VERMAGIC=6.12.58-android16-6-ga0924fec0959-ab16880834-4k ...
finit rc=0 errno=0 (Success)
[3/3] enforce=1
PLANT_CHILD_EXIT status=0 signal=0
uid=0(root) gid=0(root) groups=0(root) context=u:r:ksu:s0
Enforcing
```

## Why this needs a separate chain

| Shark 6.12.58 chain | X300 Ultra |
| --- | --- |
| fake cred, then `ksud late-load` | `ksud`/`init_module` is refused: `hooks_defend.ko` registers a `module_notify_list` COMING notifier that returns `NOTIFY_BAD` (`-EPERM`) before `parse_args()` |
| one zero write to `sys_exit` tracepoint | the whole ladder is a wacom UHID use-after-free; there is no timer to plant |
| no BPF | the vendor's kprobes are found through `kprobe_table`, and each gate is a plain zero write |
| `ksud` loads the manager LKM | the agent calls `finit_module` on a symbol-baked LKM |

CVE-2026-98260 is not an option on 17.1.7.6: the timer path the old chain needs
is fixed there. 99491 is unpatched on both builds, so one chain roots both.

## Ladder

1. `uname -r` must contain `g09eda8c8505a` or `ga0924fec0959`; anything else
   prints `PROFILE_V2562=unsupported` and stops before the first primitive.
2. The slide comes from a report-descriptor over-read: a wacom UHID device is
   created with an out-of-range value index, and the kernel copies the word at
   `uhid_device_add_worker + slide` into the input event. Only the 2 MB page of
   the leaked pointer is trusted; the address must be canonical and the derived
   slide inside 512 GB.
3. Write primitive: two wacom devices are created on the same `phys`. The touch
   node is destroyed, which frees its descriptor, and the pad keeps a pointer
   into it. 96 sprayed descriptors put the target address into the `values`
   field, and the next report from the pad writes 8 bytes (or zero) through it.
4. SELinux goes permissive with a zero write at `selinux_state - 7`. Offset 0 is
   not the enforcing byte on this kernel and writing there does nothing.
5. The parent forks and the child re-execs `/proc/self/exe plant-agent`, so
   `begin_new_exec()` allocates a fresh cred. `kmem_cache_alloc` tracepoints on
   the pinned CPU give the parent that allocation for the child pid, and it
   writes only what the chain needs: `cap_effective` from two overlapping
   writes at `+0x3e` and `+0x42` (CAP_DAC_OVERRIDE, CAP_DAC_READ_SEARCH,
   CAP_FOWNER, CAP_SYS_MODULE, CAP_SYS_CHROOT, CAP_MAC_ADMIN, CAP_SYSLOG and
   CAP_WAKE_ALARM, CapEff `0000000e0005000e`) and fsuid at `+0x20`. uid and
   euid stay 2000 on purpose; `vr.ko` kills a shell-domain task whose effective
   uid changes. `patch_cred_retry` reads `/proc/<pid>/status` after each write
   because the uhid write drops a request now and then, and the child blocks in
   `read()` on the go pipe instead of polling.
6. The agent resolves the module's undefined imports live. For each name it
   creates a kprobe event, reads `kprobe_table` and takes the probe's `addr`
   field. Reads go through a `do_sys_openat2 +0(%x1):u64` kprobe driven by
   `syscall(56, AT_FDCWD, addr, ...)`, which needs fsuid 0 and permissive
   SELinux. A read that comes back without a trace record reads as zero and
   would truncate a module name or a chain pointer, so `kread64` retries until
   the probe reports. Names the tracer refuses fall back to the per-build link
   table plus slide. An import missing from that table is resolved from
   `/proc/kallsyms` inside `ko_patch` after `panic_off()` clears
   `kptr_restrict`, so a manager update does not need a new table.
7. The vendor gates are wiped. Every write here is read back and retried, and
   the kread kprobe is parked while a write is in flight because its openat
   traffic shifts the slab race.
   - Every kprobe whose handler lives in `hooks_defend`'s text, plus any probe
     on `load_module`, has its `pre_handler` at `+0x40` zeroed (7 of 96 on
     17.1.7.6). `load_module` is handled by handler address, not by module:
     its kretprobe aggregation replaces the module's own `pre_handler`.
   - `hooks_defend`'s notifier in `module_notify_list + 0x40` is unlinked by
     zeroing the previous node's `next`. Zeroing the chain head instead panics.
   - The `funcs` slot of the `module_load` tracepoint is zeroed, and the
     `sys_enter`/`sys_exit` slots with it. `vr.ko` registers a probe on every
     tracepoint it can enumerate and calls `do_exit` for a shell-domain task
     that returns from a syscall holding root, so the loader never survives the
     first syscall after the cred patch. One `uaf_write` is lossy, so the two
     syscall slots are wiped 16 times.
   - `android_rvh_commit_creds` is left alone. That traceiter has no NULL
     check, so clearing its `funcs` slot oopses every `commit_creds` in the
     system.
   - `kptr_restrict` goes to zero so `/proc/kallsyms` reports addresses, and
     `panic_on_oops`/`panic_on_warn`/`panic_timeout` go to zero so a failure
     leaves a log instead of rebooting the phone.
8. `ko_patch` turns every undefined import into `SHN_ABS` at `link + slide`,
   sets the vermagic to the running release, and the agent calls
   `finit_module` in a forked child. The child may be killed without an oops,
   so the parent keeps the pipe and reports the exit status. The loader's cred
   gives the module's inherited `ksu_cred` the DAC bits it needs to read
   `packages.list` and read/write its allowlist; the parent restores Enforcing
   once the module is live.

## Constants

Per-build text symbols, the only addresses that move:

| Symbol | `g09eda8c8505a-ab15950084` (17.1.6.41) | `ga0924fec0959-ab16880834` (17.1.7.6) |
| --- | --- | --- |
| `uhid_device_add_worker` | `0xffffffc080e97d54` | `0xffffffc080e989e8` |
| `load_module` | `0xffffffc0805029e8` | `0xffffffc0805031f0` |
| `__arm64_sys_finit_module` | `0xffffffc080501940` | `0xffffffc080502148` |
| `__arm64_sys_init_module` | `0xffffffc080501638` | `0xffffffc080501e40` |

Shared data symbols, identical on both builds:

```
SELINUX_STATE       0xffffffc0827c69a0   KPROBE_TABLE     0xffffffc08279fb68
MODULES             0xffffffc0825d7718   MODULE_NOTIFY    0xffffffc0825d7728
SYSCTL_BOOTID       0xffffffc0827e8d88   KPTR_RESTRICT    0xffffffc08253c218
```

Kernel link base is `0xffffffc080000000`. Observed slides include
`0x2afce00000`, `0x2e28200000` and `0x2032400000`.

## Symbol tables

Two tables travel with the runner per firmware build: the 228-entry Next table
(`v2562_syms.txt` / `v2562_syms_ga0924fec.txt`) and the 443-entry wide table
(`v2562_syms_all.txt` / `v2562_syms_all_ga0924fec.txt`) that covers every other
manager, FinaSU included. Each line is `<name> 0x<link_addr>`, resolved from
that build's kallsyms image. The runner picks the table from the kernel release
and stages it with the module. It must read `/proc/version`, not
`/proc/sys/kernel/osrelease`: vivo returns EACCES for an app uid there, and an
empty release silently selected the other build's table. On 17.1.7.6 that
pointed `alt_cb_patch_nops` (and every other import) at the previous kernel's
addresses, so `apply_alternatives_module` called a stale callback and the
loading task died with SIGSEGV and no kernel log entry.

A module update can add imports the table does not carry, as FinaSU 2.0.4 did
with `fsnotify_destroy_group`. Those are resolved at patch time from
`/proc/kallsyms`, so a new manager build does not need a new runner.

## FinaSU module

FinaSU now uses the `android16-6.12_kernelsu.ko` embedded in its installed APK,
extracted with `ksud debug extract-binary` like the other managers. This keeps
the kernel UAPI and driver version in step with the manager app: FinaSU 2.0.4
(33428, UAPI 7) ships its own matching stock module, so updating the app no
longer produces "Kernel update required".

The stock module still copies the loader's credential into `ksu_cred` and uses
it for `packages.list` and the grant store. The loader's widened `cap_effective`
now includes `CAP_DAC_OVERRIDE` and `CAP_FOWNER`, so that credential can read
`packages.list` and read/write `/data/local/tmp/.ksu` itself. FinaSU 2.0.4's
`track_throne` moved its credential use into `do_track_throne`, so the
`ko_patch` track-throne rewrite reports `TRACK_THRONE=no_reloc` and leaves the
module's own scan in place; the widened credential and the runner's crown
rename are what make that path work.

All six stock managers were verified on 17.1.7.6 through the app on 2026-12-10:
KernelSU 3.3.1, KernelSU-Next 3.4.2, BakaSU (ReSukiSU) 4.2.0-rc3, SukiSU Ultra
4.2.0, SukiSU Nova 3.0.0 and YukiSU 1.9.0. Each run ends with `finit rc=0`,
`KSUD_INSTALL_RC=0`, `SU_ID_RC=0`, `CROWN_PL_RC=0` and `getenforce` back on
Enforcing, and each manager reports Working
([screenshots](../../docs/v2562-manager-matrix-1776.png)). FinaSU 2.0.4's stock
module was verified on 17.1.7.6 through an app-driven cold boot on 2026-12-15
(`PATCHED=247 MISSING=0`, `ALLOWLIST_PATH=1`, `finit rc=0`, `Kernel Version:
33428`, `su -c id` uid 0, Enforcing restored, manager launched and Working).
FinaSU 2.0.4 removed the `ksud
profile set` subcommand, so the runner's allowlist probe logs
`ALLOWLIST_PERSIST=skipped`; a manager-UID `SET_APP_PROFILE` ioctl re-save
rewrote the 7,848-byte store in place, confirming the widened credential can
persist grants.

Two things make that work for stock modules:

- The loader's `cap_effective` is widened with `CAP_DAC_OVERRIDE`,
  `CAP_DAC_READ_SEARCH` and `CAP_FOWNER` (bits 1, 2, 3, 16, 18, 33, 34, 35),
  so the stock module's inherited `ksu_cred` can open `packages.list` and read
  and write its allowlist. Without it the allowlist read/save fails with
  `-13` and no manager crowns.
- ReSukiSU builds its module with `allow_shell` off, so the `su` ioctl
  refuses uid 2000 and every post-load step (install, allowlist, crown)
  fails even though the manager itself shows Working. The runner passes
  `allow_shell=1` to `finit_module` for `com.resukisu.resukisu` only; the
  other modules reject the unknown parameter.

## Integration points

- Feature `v2562` in `exploit/rust-kplant` builds `libv2562.so`; the plant is
  `exploit/src/V2562_plant.c` with `ko_patch.inc`.
- `PROFILE_BY_RELEASE` maps both releases to `ExploitKind.V2562`, labelled
  `CVE-2026-99491-6.12.58 vivo`.
- Each run stages the module and table into a fresh
  `/data/local/tmp/v2562-<pid>/`: entries touched by the chain become
  vendor-protected, and reusing a directory silently failed a load.
- The agent resolver holds 512 names, which covers the 443-entry wide table
  whole. A 320-entry cap silently dropped the tail of the alphabet and made
  `finit_module` fail with unresolved symbols for managers with more imports
  (YukiSU has 417).
- `wait_module` accepts `kernelsu` and `kernelsv` and waits up to 300 s.
- vivo ships no `su` on PATH, so post-plant steps go through
  `ksud debug su`; `wait_su` checks `uid=0` from the same call.
- FinaSU, BakaSU, SukiSU Ultra and YukiSU crown from `track_throne()`, which
  vivo breaks twice: `/data/system/packages.list` ends with two-field
  `shared uid` lines, and the scan opens the file with the module's own cred.
  The runner rewrites those lines with a third field and moves the file in
  (`CROWN_PL_RC=0`) so the watcher re-runs the scan, then restores it. The
  kernel's grant store moves to `/data/local/tmp/.ksu`, with
  `/data/adb/ksu/.allowlist` kept as a symlink for the manager's backup.
- The manager launch resolves the launcher component before `am force-stop`
  and then calls `pm unstop`; a stopped package resolves to no activity.
- Boot stages are replayed only when the Extras "Soft reboot after root"
  toggle is on (`PYB110_SOFT_REBOOT=1`); with it off the runner logs
  `KSU_STAGES=skipped` and root and grants still work.
- vivo has no Oplus guard/riskdetect/screenshot services, so those Extras are
  hidden and skipped. SUSFS is not exposed on this chain.

## Failure modes

- **One run per boot.** Running the chain twice on one boot risks a panic;
  reboot first.
- Running within a few seconds of `sys.boot_completed` occasionally loses the
  permissive write (`register_kprobe = -13`) or reboots during the gate wipe.
  Wait until the launcher is up, as the app flow does; with that wait, four
  consecutive manager runs were clean.
- A failed run leaves a parked process and a dirty descriptor pool. Cold reboot
  before retrying.
- `FAIL=slide` means the leak did not come back canonical or in range. The
  phone stays up; reboot and retry.
- `FAIL=cred` means the child's cred allocation was not in the trace window.
  The phone stays up; reboot and retry.
- `FAIL=selinux` means the permissive write did not land. Without permissive
  SELinux the kprobe reads fail, so the run stops before the gate wipe. The
  same miss shows up as `register_kprobe = -13` for every name; reboot and
  retry.
- A `finit_module` that returns `-EPERM` means the gate wipe missed a probe or
  the notifier. Check the `kprobes total= hit= wiped=` and `nb ... guard`
  lines; reboot and retry.
- A loading task that dies inside `module_finalize` with no kernel log entry
  almost always means a symbol table from the other kernel build. Check the
  staged `syms.txt` against `uname -r` before anything else.
- The manager showing "Not installed" with working `su` is a crown problem,
  not a load problem. Check `CROWN_PL_RC` in the log.

## Provenance

The plant is written from the public CVE-2026-99491 description and the kernel
source; no third-party code was copied into it. `ko_patch.inc` comes from the
x300p-cn handoff used by the earlier vivo port.
