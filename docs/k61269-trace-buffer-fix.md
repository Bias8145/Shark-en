# K61269 trace-buffer fix candidate (OnePlus 15 g5fd report)

Status: **experimental, unreliable on-device results**.  The first 2026-12-25
log from the original #246 reporter confirms the trace-buffer change is
active (the original page-discovery blocker moves), but two attempts in that
boot exited 13 at selinux/fake-uid. A later log shows a full success
(uid 0, KernelSU loaded, exit 0), but that boot reports
`BOOT_REASON=kernel_panic,oops:_fatal_exception`, not a clean boot.
These results show 20625 can work but is not validated or stable; do not
present it as a working fix or supported build.

**2026-12-29 correction after an official-APK audit:** official Shark-en
2.6.12 already contains the same trace-enabled `libk61269.so` described
below (448,336 bytes, SHA-256 `5283f696…8b9d1`), not only the experimental
preview. Its `libk61269.so` is therefore active for `CVE61269` in stable
builds. However, commit `2794658` is also in the 2.6.12 tag but its
`plantRestoresTrace` condition requires `VERSION_NAME` to contain
`tracebuf-preview`; the stable versionName `2.6.12` does not, so stable
still runs the generic cleanup that can overwrite the native restore of
1410 with 7. Do not describe the trace-buffer changes as preview-only.
The cleanup gate was widened and released as stable 2.6.13 on 2026-12-29
(below); the reporter's pending verification is separate.

## Report and finding

Issue #246 (OnePlus 15 CPH2749, OxygenOS 17.0.1.203(EX01), Android 17,
kernel `6.12.69-android16-6-g5fd39602326e-ab16372235-4k`, KernelSU) reports
that temporary root stopped working. The pasted log shows both preflight
attempts ending in:

```text
[-] page event ids not found (records=8192 pairs=192 votes=0)
PLANT_FAIL (enforce=Enforcing)
exploit exit=13
```

The small 8192-byte capture and zero votes match a ring smaller than the
page-event discovery window. The shared C source already contains
`grow_trace_buffer()` / `restore_trace_buffer()`, but both call sites were
gated by `PLANT_RELIABILITY()`, which defaults to 0 and is defined only by
the HONOR K66118 profile. `libk61269.so` is built through the frozen
`rust-kplant-legacy` wrapper from `K61269_plant.c`, so its binary did not
contain `buffer_size_kb` or restore strings.

## Candidate change

- Add `PLANT_TRACE_BUFFER_FIX` (default 0) in `exploit/src/plant_core.inc`.
- Enable it only in `K61269_plant.c` (value 1).
- Use `PLANT_RELIABILITY() || PLANT_TRACE_BUFFER_FIX` only at the two
  `grow_trace_buffer()` calls and two `restore_trace_buffer()` calls
  (probe path, main path, fail_exit, park_forever).
- Leave all other `PLANT_RELIABILITY()` branches (page-free order handling,
  split-window fallback, spray/free policy, churn paths) disabled for
  K61269. This is not a wholesale enable of the HONOR reliability profile.
- `grow_trace_buffer()` asks 8192KB then 4096KB, reads the value back,
  no-ops when the ring is already >=8192KB, and restores the original
  per-CPU size at normal exit, fail_exit, and parking. It does not force
  changes on devices whose ring is already large enough.

## Builds

- Rebuilt with the existing legacy wrapper and NDK r27 (API31):
  `libk61269.so` 448,336 bytes, SHA-256
  `5283F6964399ADF575F8BD8B655804209800856837A8F3D4C2BF5D5D5488B9D1`.
  Old binary: 447,240 bytes, no `buffer_size_kb` string; new binary has
  `buffer_size_kb`, `buffer_size_kb restored`, and its grow log string.
  ELF e_machine=183 (AArch64).
- Local experimental
  `2.6.10-op15-k61269-tracebuf-preview`/20625: 34,802,285 bytes,
  SHA-256 `95733B7DD4D7EFBB5550995F848F2644ED7670B2A94387CFDA11673850433649`;
  packaged libk61269.so matches the rebuilt binary. Stable defaults stay
  2.6.10/20610 until validation.
- Published prerelease (experimental-build run51527453982 from main
  `7ce1d59`): https://github.com/kpgc10kai/Shark-en/releases/tag/exp-20625-90
  `Shark-en_2.6.10-op15-k61269-tracebuf-preview.apk`: 43,088,765 bytes,
  SHA-256 `6177CB9FBB230D2A68C63868BB019A3590196152ABC80F157941A2A0CE59B193`;
  versionCode20625, stable signing cert, packaged libk61269.so matches
  `5283F696...B9D1`. Delivered to #246 in comment8023700270. Still
  untested; no stable release yet.
- This is a source-derived candidate, not proof of a fix. The reporter's
  clean-boot log, Shark-en version, backend and raw fingerprint are still
  requested in #246; the configuration remains 3/3 pending and no support
  is promised.

## First on-device report against 20625 (2026-12-25 JST)

- Original reporter `Solar-cmd` posted
  [comment 8057089199](https://github.com/kpgc10kai/Shark-en/issues/246#issuecomment-8057089199)
  with `shark-en-live-log-1798176189879.txt` (9,953 bytes, 159 lines,
  SHA-256 `b6cb291d06876cbb8ea4f09c0951e60185ed1542258c92ef039448b8725644e6`).
  They report running `2.6.10-op-15-k61269-tracebuf-preview` right after a
  reboot and say they cannot confirm the new build works.
- **The trace-buffer change is active:** first attempt logs
  `[trace] buffer_size_kb=8195 (was 1410)`. Page discovery changes from the
  original `records=8192 pairs=192 votes=0` failure to
  `page_alloc=334 page_free=332 pairs=1029 votes=1026`. The original
  page-event-id discovery blocker is therefore no longer limiting this log.
- **Attempt 1** (21:19:48, `BOOT_REASON=reboot,userrequested`):
  fake_cred succeeds; `stage selinux` reports `free_seen=1`, then
  `burst hit=0 after 3006ms`, `stage selinux failed`, `FAIL=selinux`,
  `PLANT_FAIL (enforce=Enforcing)`, `exploit exit=13`,
  `KernelSU module not loaded`. Trace buffer is restored to 1410.
- **Attempt 2** (21:20:06, same boot, after failed zombies were held):
  selinux succeeds, then `stage fake_uid` fails with
  `burst hit=0 after 3015ms`, `FAIL=fake-uid`,
  `PLANT_FAIL (enforce=Permissive)`, `exploit exit=13`, KernelSU not loaded.
  This retry is not an independent clean-boot sample and should not be
  counted as another clean attempt. The user was asked not to retry again
  in the same boot.
- The log says `reboot,userrequested`, not the requested full power-off/on.
  The missing exact fingerprint/versionCode/clean-boot evidence still keeps
  `needs-info` on #246. No EDL/flash/device action was performed by us.
- Replied in English with the triage at
  [comment 8057194906](https://github.com/kpgc10kai/Shark-en/issues/246#issuecomment-8057194906).
  The K61269 configuration remains **3/3 pending** and 20625 remains
  experimental; no fix, support, or stable promotion is promised. An earlier
  one-line “test build is working” comment from another user had no
  versionCode/device/log evidence and cannot outweigh this detailed failure.

## Later #246 log: one real success, but on a panic-origin boot

- At 2026-12-25 05:38:05Z (14:38 JST) `Solar-cmd` posted a second log with
  “It seems like it is rather unreliable, this is a sucessful run after
  another restart”:
  [comment 8057345828](https://github.com/kpgc10kai/Shark-en/issues/246#issuecomment-8057345828),
  `shark-en-live-log-1798176997938.txt` (6,117 bytes, 106 lines,
  SHA-256 `5056c1b4a0c7781b82296e3de80d6ffa651d06783cdfcdef62926bd27df43070`).
- This run does reach **success**: `buffer_size_kb=8195`, selinux and
  fake_uid hit, `PLANT_OK`, `LATE_LOAD_RC=0`, `uid=0(root)`,
  `context=u:r:ksu:s0`, `Enforcing`, `kernelsu ... Live` and
  `exploit exit=0`, `KernelSU module loaded`. The trace buffer restores to
  1410. So 20625 demonstrably can complete under the right runtime state.
- **It is not a clean-boot sample:** line 3 reports
  `BOOT_REASON=kernel_panic,oops:_fatal_exception`. It occurred after earlier
  failed attempts that held zombies. The previous `reboot,userrequested`
  boot had two failures (selinux then fake-uid). The third logged run
  succeeds on a panic-origin boot. This is evidence of success-capability
  and unreliability, not 3/3 clean-boot validation.
- Replied in English at
  [comment 8057806892](https://github.com/kpgc10kai/Shark-en/issues/246#issuecomment-8057806892):
  acknowledge the real success chain, do not count it toward3/3, ask to avoid
  more attempts in a failure-contaminated boot and if testing further use a
  full power-off/on with one attempt only. Exact versionCode/fingerprint
  still useful. Status stays experimental/3/3 pending; no stable support or
  fix promised. `needs-info` remains.

## Offline interpretation after the two logs (15:30 JST own-side)

No device test or code change was made from this comparison.

- The original deterministic blocker is removed: both logs show the larger
  trace buffer and usable page-event votes (1029 pairs/1026 votes).
- `fake_cred` succeeded in every logged attempt (first-boot attempt 1,
  same-boot retry, and the panic-origin boot). The failures are not a wrong
  fake-cred target or a consistently invalid profile offset.
- In the first boot, attempt 1 then fails at `selinux`: `free_seen=1` but
  `burst hit=0 after 3006ms`; attempt 2 gets through selinux and fails at
  `fake_uid`: `burst hit=0 after 3015ms`. The panic-origin success log hits
  at those stages after 674/281/272ms respectively. This is consistent with
  nondeterministic victim-page reclamation/spray timing, not a deterministic
  stage-logic or address error. The exact cause is unproven.
- In `plant_core.inc`, K61269 enables the trace grow/restore calls through
  `PLANT_TRACE_BUFFER_FIX`, but not the other `PLANT_RELIABILITY()` branches.
  Those disabled branches include more detailed page-free detection
  (`scan_page_free` order check at ~line 624), split-window page discovery
  (only relevant when the original discovery still fails), PID/theft
  diagnostics, post-free re-free handling, and continuous small allocations
  while waiting for a hit. This makes them plausible follow-up diagnosis
  points, but the logs do not prove any one would fix the burst misses.
- A narrow next investigation (not implemented, not built) would be to add
  K61269-only diagnostics around the post-`free_seen` wait to see whether
  the victim page is taken by another allocator or merged out of reach,
  before enabling extra churn/allocation policy. Do not enable the whole
  HONOR/iGreen `PLANT_RELIABILITY` path on speculation; its policies were
  deliberately left off for K61269 and may have separate crash/reboot risk.
- Further device attempts should wait for a new reviewed build and follow
  the full power-off/on, one-attempt-per-boot protocol. The current result
  remains a real success capability plus mixed reliability, not 3/3.

## #267: one PMW110/MT6993 success after user-requested reboot (2026-12-28)

- VitaElegy reported a success on OPPO Find X10 PMW110/OP659BL1, kernel
  `6.12.69-android16-6-g5fd39602326e-ab16372235-4k`, ColorOS
  `17.0.2.301(CN01)`, KernelSU v3.3.2, wired ADB backend, stable 2.6.10
  and preview `2.6.10-op15-k61269-tracebuf-preview` (20625). Supplied
  preview APK SHA-256 `6177cb9f...59b193` and lib SHA-256
  `5283f696...8b9d1` match the published exp-20625 artifacts.
- Log shows buffer 8195 (was 1410), page votes 1026, late-load rc0,
  uid0, module Live, Enforcing, exit0, duration3191ms. However the boot
  was a user-requested reboot (not full power-off/on) and auto-root-on-boot
  started one run from preferences. This is one success on a non-clean
  verification baseline, not a 3/3 clean-boot sample; preview remains
  experimental, stable stays 2.6.10, no supported scope extension.
- The report confirms the trace-buffer change can reach a full success
  on PMW110/MT6993. It also lists post-run `posix_cpu_timer_del` and
  `timerqueue_del` kernel WARNs and secureguard exec-detection messages;
  these are not validated as harmless. Parked process in `rt_sigsuspend`
  is the designed fake-cred holder: `park_forever()` loops in `pause()`.
- **Real cleanup bug found and fixed:** the native K61269 preview restores
  original per-CPU buffer to 1410 then app generic success cleanup wrote
  `echo 1 > buffer_size_kb` because `plantRestoresTrace` matched only the
  HONOR600 kernel. Kernel rounds requested1 to tracefs minimum7, giving
  observed readback7. Commit `2794658` makes `plantRestoresTrace` also
  true for 6.12.69 kernels when VERSION_NAME contains `tracebuf-preview`;
  no app cleanup echo1 in that case. Debug Kotlin compile passed. Fix is
  in main only, not in published APK; next build required.
- Replied with comment8132663187; labels bug+needs-info remain (needs three
  consecutive full power-off/on clean boots with same profile/manager/
  backend and exact artifacts). No ETA/support promised. #246 was
  OnePlus15 Qualcomm and is closed; #267 is separate PMW110/MT6993 evidence.

## #267 follow-up comments 2026-12-28 00:04Z/00:26Z

- First follow-up boot (comment8133854776): at07:58:49 an automatic run
  failed at SELinux (free_seen=1, burst hit=0 after3052ms, exit13), then a
  manual retry at07:59:16 succeeded (exit0, uid0, module loaded), followed
  by an ALREADY_LOADED idempotent check. This is two real attempts in one
  boot, not a clean single-attempt sample. Reporter explicitly said not to
  count it. trace buffer grew to8195 both tries and votes1026, so original
  votes=0 failure did not reproduce; SELinux-stage miss is timing-sensitive.
- Second follow-up (comment8134302272): one observed auto-started attempt
  succeeded, exit0, duration3310ms, uid0, module loaded, Enforcing. Prestate
  no su/module, buffer1410, tracing_on0. Caller didn't state full poweroff/on
  boot type. About22s after history success UI logged "Auto root on boot:
  starting" / "Requested shell binder"; no second history observed. Reporter
  called it clean-ish and did not claim3/3. Needs clarification.
- Reply comment8134377075: neither boot counts yet. Boot1 contaminated by
  prior auto failure; latest requires confirmation of full power-off/on and
  resolution of post-success auto-root messages. Requested disable
  auto_root_on_boot/pending auto for the verification series, three
  consecutive full power-off/on boots, precondition no su/module, one manual
  attempt per boot, complete logs/boot marker/state. Our cleanup fix2794658
  is not in published20625 APK; old buffer readback issue expected until new
  build. needs-info remains; preview experimental, no ETA.

## New preview 20629 and #267 follow-up (2026-12-29 JST)

- After the owner clarified that `adb reboot` is sufficient, the prior
  comment was corrected: three consecutive new-boot runs are enough if
  each records the reboot method; auto_root_on_boot must still be disabled
  and each boot must have exactly one manual attempt.
- Dispatched experimental-build run 52398143434 from main `af528c2`
  (includes `2794658` and the 2.6.12 baseline); workflow succeeded. Release:
  https://github.com/kpgc10kai/Shark-en/releases/tag/exp-20629-94
  — `Shark-en_2.6.12-op15-k61269-tracebuf-preview.apk`,
  versionCode **20629**, 45,150,038 bytes, SHA-256
  `31fe559d9587b70738fca4ce001ce5e7fed438acdf63c57c07048f69c4ef5cf8`.
  Official v2 signature verified; packaged `libk61269.so` is 448,336 bytes
  / `5283f696…8b9d1`. The versionName contains `tracebuf-preview`, so
  `plantRestoresTrace` is true and the generic cleanup no longer writes
  over the native 1410 restore.
- Posted comment8166307202 on #267 with the APK/release, hashes and
  instructions: disable auto_root_on_boot/pending auto; three consecutive
  new-boot runs (`adb reboot` allowed, record method); prestate no su/module,
  Enforcing, buffer1410/tracing0; wait for backend; one manual attempt;
  full START–RESULT log, boot_id/uptime/reboot method, post state, and final
  buffer readback expected1410; stop after failure. For completed close the
  reporter must supply that3/3 evidence and then the fix must be promoted.
  `needs-info` remains; no reporter reply yet at recording time.
- Stable artifact audit: official2.6.12 contains the trace-enabled
  `libk61269.so` hash above, but not the effective cleanup guard
  (versionName2.6.12 does not contain tracebuf-preview). This is recorded
  as a documentation/packaging discrepancy requiring follow-up; no further
  stable code change or release was made in this step.
  Evidence: `shark-issue267-20261229/preview20629/`.

## Stable 2.6.13 cleanup fix (2026-12-29 JST)

- Removed the `VERSION_NAME.contains("tracebuf-preview")` restriction from
  `plantRestoresTrace` on main `138da61`: every
  `6.12.69-android16-6-*` kernel now keeps the native runner's restored
  trace buffer. The app still sets `tracing_on=0`, but no longer writes
  `buffer_size_kb=1` after a successful K61269 run. This is an app cleanup
  correction; the runner binary and manager handling are unchanged.
- Stable workflow run52399840282 succeeded from `138da61`; tag
  `Shark-en_2.6.13` is published at
  https://github.com/kpgc10kai/Shark-en/releases/tag/Shark-en_2.6.13
  and is Latest/non-prerelease. Official APK `Shark-en_2.6.13.apk` is
  45,149,870 bytes / SHA-256
  `821a92aed1d8ad502033347ae0f051dbed9324966b9a8b9872143ec49db4697c`;
  versionCode20613/versionName2.6.13, official v2 signature verified.
  `libk61269.so` remains448,336 bytes / `5283f696…b9d1`.
- Default release compile/assemble without the experimental flag succeeded;
  generated BuildConfig had versionCode20613/versionName2.6.13 and
  `ALLOW_EXPERIMENTAL_PROFILES=false`. No on-device test of 2.6.13 was
  performed. Main android-build run52399834255 for `138da61` succeeded.
- Posted follow-up comment8166551570 on #267: stable2.6.13 now exercises
  the cleanup fix; reporter may use either preview20629 or stable2.6.13.
  Three new-boot single-attempt successes with buffer readback1410 remain
  required for completed closure. #267 is still open/needs-info; this
  cleanup release does not mark the K61269 configuration verified.
  Evidence: `shark-issue267-20261229/official-stable-2613/` and
  `release-2.6.13.json`.
