# OP15 g5fd pre-wake fake_cred UAF analysis

Date: 2026-12-15

## Status

Analysis plus four diagnostic device runs on 2026-12-15 (22:23, 22:31,
22:33, 22:36 JST).  The exact kernel oops from the 21:57 failure could not be
collected: `/sys/fs/pstore` and `dmesg` are not readable from the shell, and
`/proc/sys/kernel/panic_on_warn` is not readable without SELinux/root access.

## Observed runs

Same OnePlus 15 / CPH2745 / 17.0.1.201 / g5fd kernel; manager KernelSU
3.3.2 (ksud 3.3.2, uapi 7).

| Run | App/lib | Result | fake_cred plant | Reaped? |
| --- | --- | --- | --- | --- |
| 20:22:07 | guard test build 2.6.2-exp-op15 | SUCCESS 2.8s | `off=0x78`, `free_seen=0 burst hit=1 after 46ms` | yes, `reaped status=0x9`; then `write mode=fake` and child wake |
| 20:46:43 | guard test build 2.6.2-exp-op15 | reboot | `off=0xc78`, `free_seen=0 burst hit=1 after 61ms` | no; log stops after hit |
| 21:57:47 | candidate 2.6.3-exp-k61269 (2.6.1 libk61269) | reboot | `off=0x378`, `free_seen=1 burst hit=1 after 282ms` | no; log stops after hit |

After 21:57 the adb connection dropped immediately; the device came back at
21:58:38 (about 50 s after the tap) with boot reason plain `reboot` and a new
boot id. This is consistent with a kernel panic followed by the Qualcomm
watchdog reset.

The guard build and the 2.6.1 old-lib candidate both fail at the same pre-wake
stage. The stage is before `cred writes landed, waking child` and before the
child report. The 2.6.2 post-wake setuid regression is not involved.

## Confirmed mechanism

The public CVE description for CVE-2026-98260 describes a race in the
non-leader-thread exec failure path: after `de_thread()` exchanges the tid,
`exit_itimers()` frees the `k_itimer` while its `cpu_timer` timerqueue node
is still queued. Reaping the task later runs
`release_task()` -> `posix_cpu_timers_exit()` -> `cleanup_timerqueue()` ->
`timerqueue_del()` -> `rb_erase()` on the freed node.

The exploit's fake node is placed at `V + KIT_IT_OFF`:

- `node + 0x00 = A` (node's own address)
- `node + 0x08 = 0`
- `node + 0x10 = target`

`RB_EMPTY_NODE(node)` is true and `rb_next()` returns NULL, so the cleanup
loop pops exactly this node; the rb_erase left-child path is used to write
the node address to `target` (for fake_cred, `child_task->cred`).

In [`plant_core.inc`](../exploit/src/plant_core.inc), after the victim page
is found and the spray reports `hit`, `run_plant()` does:

```c
usleep(1000);
int st = 0;
waitpid(T, &st, 0);            /* triggers cleanup_timerqueue -> rb_erase */
logf("[+] plant%d reaped status=%#x\n", tag, st);
```

The success run reached the `reaped` log and then `write mode=fake`; the
failure runs stopped between `hit` and `reaped`. Therefore the current
failures occur at the reap-triggered `rb_erase` path.

## Working hypotheses

The following are not yet distinguished because no oops was captured.

### 1. Victim timer identification / capture integrity

`exec_thread()` creates 2048 CLOCK_THREAD_CPUTIME_ID timers with the armed
victim at index 1024. The parent scans the kmem_cache_alloc trace and takes
`V = kept[VICTIM_IDX]`.

`scan_timer_allocs()` currently filters by pid, call site, allocation size,
and kernel pointer, but it does not:

- reject duplicate timer addresses,
- reject misaligned timer addresses,
- verify that the selected index is the armed victim timer,
- log the armed pick index/capture integrity.

If the captured list is shifted or contains duplicate/misaligned addresses,
the payload is placed at the wrong k_itimer address/page. The page can still
be reclaimed by a spray thread (`hit` true), while the actual victim node
reaped later is not our fake node, so `rb_erase` can crash.

Related external evidence: the upstream project's release notes for
v1.4.3/v1.4.5 mention a false-hit guard, capture-integrity checks
(duplicate/misaligned timer addresses), and armed pick-index logging.  The
upstream validation reports 20/20 cold-boot chain runs with no spontaneous
reboots on their 6.12.38/6.12.58 profiles.

### 2. Target page ownership/state through the reap

Our hit guard checks that a page allocation for the victim pfn was performed
by one of our spray threads. It stops tracing at that point and reaps. It
does not verify target-page free/realloc events after the hit or immediately
before the reap.

Upstream release notes v1.4.5 mention a target-page free/realloc scan and
extending that scan through the reap. A late realloc/ownership change would
put non-payload contents at the stale node and can explain a fatal rb_erase.

### 3. panic_on_warn and the self-parent erase

The fake node sets `__rb_parent_color` to the node address, which makes
`RB_EMPTY_NODE(node)` true. The intended self-parent erase takes the
`RB_EMPTY_NODE` WARN in `timerqueue_del()`. The code comment at the
fake_cred stage relies on the profile's `panic_on_warn` being 0.

Our code reads `panic_on_warn` only after the fake_cred and SELinux plants.
The 20:22 success log records:

```text
[ksu] panic_on_warn=0
```

The failure boots never reach that read. The boot cmdline on this device has
no `panic_on_warn=1`, and the success run is evidence that the default can be
0, so this is a latent risk rather than the leading hypothesis. It would
still be worth clearing/guarding before the first self-parent fake_cred plant
if a safe ordering can be established.

### 4. Silent write miss (separate from the panic)

The 20:41:54 failure (`FAIL=cred`) had all plant stages return success, but
the child woke uid/euid 2000 and setuid(0) failed. That is the known
readback/silent-miss mode: the write did not land even though the plant
reported success. Upstream v1.4.3 added post-plant readback and retry for
this mode; our 2.6.1 path only verifies the result after waking the child, so
it cannot retry the write and reports a failure.

## Upstream gaps identified

- Post-hit target-page ownership/free-realloc monitoring up to the reap:
  absent in this K61269 C chain.
- Capture integrity (duplicate/misaligned timer addresses; armed index):
  absent in the PR #178 candidate; the diagnostic branch adds the checks.
- Post-write readback and retry for silent misses: absent; the current
  failure is detected only after child wake.
- Spray/latency improvements noted upstream (dual-size socket spray, lower
  free-to-spray latency): our code uses a single 8 KiB socket size and
  coarser polling in places; this affects hit reliability, not necessarily
  the fatal rb_erase path.
- The deferred `k61269` Rust source isolation matters if this chain is
  rebuilt: the current shared CPH/vivo Rust tree changes even a rebuilt
  k61269 binary (see `2.6.2-change-audit.md`). Any chain change will need a
  controlled baseline before its device results can be interpreted.

## Diagnostic build and run

Branch `diag/op15-k61269-uaf` adds the checks below to the K61269 source
only (the PR #178 source and its 2.6.1 binary pin are unchanged):

- log `recs`, duplicate count, misalignment count, and `victim_idx`;
- abort before triggering exec if the 2048 timer captures are not exactly
  2048 unique, 0x100-aligned pointers;
- log `about to reap` immediately before `waitpid(T)`.

The first clean-boot diagnostic run on the same OnePlus 15/g5fd at 22:23:24 JST
with 2.6.3-exp-uafdiag (20604) completed in 2.2s without reboot:

```text
[cap] plant1 recs=2048 expected=2048 dup=0 misalign=0 victim_idx=1024
[+] plant1 free_seen=0 burst hit=1 after 50ms
[diag] plant1 about to reap T=29003
[+] plant1 reaped status=0x9
[+] plant1 write mode=fake target=0xffffff8884c53580
...
[+] child report stage=2 uid=0 euid=0 setuid(0)=0 ...
Enforcing
kernelsu 253952 1 - Live ...
RESULT=SUCCESS
```

The selinux and fake_uid plants also reported `recs=2048 dup=0 misalign=0`;
`[ksu] panic_on_warn=0` was logged after the selinux plant.

The second diagnostic build (2.6.3-exp-uafdiag2 / 20605) adds a 20 ms
page-ownership observation window immediately before `waitpid(T)`.  It reads
the target pfn's `page_free`/`page_alloc` trace events, logs the result, and
parks instead of reaping if the ownership changed.  Three clean-boot runs
with 20605 completed successfully without reboot:

- 22:31:35, 3.0s
- 22:33:52, 2.5s
- 22:36:33, 2.7s

All three runs reported `recs=2048 dup=0 misalign=0 victim_idx=1024` for all
three plants and `[diag] ... target_page free_after=0 alloc_after=0 pid=0`.
No ownership change was observed in the pre-reap window.  The 20605 build
has three successes (3/3 for that exact build); including the 20604 run, the
diagnostic sequence is four consecutive successes across the two diagnostic
builds.  No failure sample with the diagnostic checks has been observed
yet, and production 2.6.3 validation remains pending.  An ownership change
that occurs inside the reap itself cannot be covered by the pre-reap
observation window.

## A/B: current shared Rust vs v2.6.1 legacy Rust

Two otherwise-equivalent diagnostic builds were compared on OP15 / g5fd /
KernelSU.  Both use the same app code, the same C K61269 diagnostic checks,
and the same checked-in `libcph2841` (4260...).  Only `k61269`'s Rust
`main.rs` differs.

- **A = 20605**: current shared Rust (includes the CPH/vivo changes).
  Three clean boots: 22:31:35 (3.0s), 22:33:52 (2.5s), 22:36:33 (2.7s), all
  Success with capture integrity and pre-reap page-owner checks normal.
- **B = 20606**: v2.6.1 `main.rs` (legacy Rust), branch
  `diag/op15-k61269-legacyrust`.  Three clean boots: 22:53:00 (2.4s),
  22:54:41 (2.9s), 22:56:12 (3.1s), all Success with the same diagnostic
  checks normal.

Both A and B reached `uid=0(root)`, Enforcing, KernelSU Live and exit 0 in
every run.  The shared CPH/vivo Rust changes are therefore not required for
k61269 success on this device in these clean-boot runs, and no
success-path difference was observed between A and B.  The 20604 run is not
part of A.  No failure sample was obtained for either build, so the
pre-wake UAF failure-rate comparison remains open.

Decision: B is adopted.  The frozen v2.6.1 wrapper in
`exploit/rust-kplant-legacy` reproduces the tested 20606 library exactly
(`C3CA...`, 447,240 bytes) with Rust 1.100.0, and PR #178/CI now builds and
pins it for k61269.  CPH2841 with B 20606 also passed under KernelSU
(6.7s) and KernelSU Next (8.2s); the CPH route remains the 2.6.2
`libcph2841`.

## Recommended next work

1. Capture-integrity checks and armed-index logging (implemented in the
   diagnostic builds; no invalid capture observed so far).
2. Pre-reap target-page ownership observation (implemented as a 20 ms window
   in 20605; no ownership change observed so far).
3. Add a panic-on-warn guard if a safe pre-fake_cred zero primitive can be
   established.
4. Add readback/retry for the panic-free silent-miss failures (or at least
   make the child-wake failure retryable in the runner).
5. Only after 1-4, run controlled device validation. Avoid additional blind
   retries of the current chain: the observed failure is a kernel reboot, not
   a user-space retry candidate.
6. If chain changes are started, isolate the k61269 Rust build from the
   shared CPH/vivo main.rs first so the baseline and test results are not
   confounded.

## References

- [CVE-2026-98260 vulnerability record](https://vulnerability.circl.lu/vuln/CVE-2026-98260)
- [woshigenm/CVE-2026-98260](https://github.com/woshigenm/CVE-2026-98260)
- [Upstream technical notes](https://github.com/woshigenm/CVE-2026-98260/blob/main/docs/analysis.md)
- [Upstream release notes](https://github.com/woshigenm/CVE-2026-98260/blob/main/docs/release-notes.md)
- [OnePlus 16 PYB110 port](https://github.com/AzirX1337/CVE-2026-98260-OnePlus16-PYB110-Jailbreak)

The PR #178 source now uses the frozen legacy-Rust crate
(`exploit/rust-kplant-legacy`), which reproduces the tested B binary
(`C3CA...`, 447,240 bytes) under Rust 1.100.0.  The old exact-v2.6.1-binary
pin is superseded; A=20605 remains the comparison arm.
