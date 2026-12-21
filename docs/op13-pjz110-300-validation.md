# PJZ110 17.0.2.300 — OTA update and first validation round (2026-12-21 JST)

Status: **OTA update completed; first test-build round 2 successes / 1 auto
reboot; 3/3 not achieved**.  The `.300` profile remains pending.

## OTA update

- Device: serial `7ce26aee`, model `PJZ110` / `OP5D0DL1`, bootloader unlocked.
- Before: `PJZ110_17.0.1.202(CN01)`, kernel
  `6.6.118-android15-8-gb1422e39c313-abogki552867473-4k`, slot A,
  Enforcing, official Shark-en 2.6.4 (20604), no su/kernelsu module.
- Local OTA:
  `D:\Users\jntm1-2\Downloads\42a80b58081045df98c7bef3cb149169.zip`,
  9,353,656,488 bytes, SHA-256
  `2E59A80A785E16CD1D7D0D53C1005C4C96FE2E4DE3B7265004D7663F2BE074BE`.
  Pushed to `/sdcard/Download/PJZ110_17.0.2.300.zip`; device-side
  `sha256sum` matched.  Transfer took 411.825s at 21.7 MB/s.
- Update path used (Wi-Fi was connected, but Local install worked):
  Settings -> About device -> top card -> More options -> **Local install**
  -> select the ZIP -> Install.
- Installer progressed from 0.0% at 22:10 to **Restart now** at 22:22.
  Tapped Restart now; device rejoined ADB with build
  **`PJZ110_17.0.2.300(CN01)`**.
- Post-update:
  - OTA ID `PJZ110_11.F.11_2110_202612081718`
  - incremental `V.5111b2a-299a98e-299a6d3`
  - kernel **`6.6.118-android15-8-ge10635625ae9-abogki577807702-4k`**
  - slot **B**, security patch **2026-12-01**, Enforcing.
  - First boot after OTA: boot_id `4e2c9f8e-d5e7-4401-b747-6aa2d06b9f20`.

## Test build and setup

- Installed release-signed **20606 / `2.6.4-op13-test`** over official
  2.6.4 with `adb install -r`; data survived.
  APK SHA-256
  `9E1C0A9EEEAF4A25061BEE7522484A50BC40680DCE0DA61628EF517387851F07`.
- Before every attempt, unlocked and started Shizuku 13.6.0 through
  `/data/local/tmp/rootlab-shizuku-start.sh` (`libshizuku.so --apk=...`);
  started Shark-en via `monkey`, confirmed Shizuku authorized, Root manager
  KernelSU, and the `.300` kernel/CVE in the UI.
- Pre-run checks on every attempt: Enforcing, no `su`, no kernelsu module.
- Launched via `adb shell am start -n com.shark.kty/.MainActivity`.

## Attempts

All attempts used the same 20606 APK, KernelSU Manager 3.3.1 (32680-5),
Shizuku 13.6.0, and the untouched `.300` kernel.

| Attempt | boot_id | Start | Result |
| --- | --- | --- | --- |
| run1 | `4e2c9f8e-d5e7-4401-b747-6aa2d06b9f20` | 22:26:23 (BOOT_REASON=reboot,ota) | **SUCCESS**, EXIT=0, DURATION=3219ms |
| run2 | `16c7dedf-7230-4459-abe8-db2c6744be63` | 22:28:38 (BOOT_REASON=reboot,shell) | **SUCCESS**, EXIT=0, DURATION=3061ms |
| run3 | `488667d6-5c18-4fc2-80ac-e4312a3ee219` | 22:30:44 (BOOT_REASON=reboot,shell) | **auto-reboot during exploit; no result** |

- run1: after One-click, `uid=0` with `u:r:ksu:s0`, Enforcing,
  `kernelsu 180224 1 - Live`, KernelSU Manager showed
  **Working [Jailbreak mode] / v3.3.1 (32680-5) / LKM**.
- run2: same Manager Working screen and root state; History showed
  `Success 3.1s`.
- run3: the device disappeared within ~8 seconds; it returned with
  boot_id `3f4237ec-31d2-4caa-b2c1-76933bbc1132`, uptime reset,
  `ro.boot.bootreason=reboot`, no su and no kernelsu module.
  The History entry at `12-21 22:30:44` remains **In progress**.
  The stored partial log ends at 22:30:46:
  `[+] plant1 free_seen=1 burst hit=1 after 16ms` in the
  **fake_uid** stage (after successful fake-cred and SELinux stages).
  pstore was empty; no root was retained after reboot.
- `/proc/sys/kernel/random/boot_id` was the new id above on the first
  clean boot; boot_id changed for each attempt.  Uptime before runs was
  ~187s (run1), 61s (run2), 77s (run3).

Evidence (under `E:\rootsec_diag\`):

- `op13-pjz110-300-run1.log` 5,144 bytes,
  SHA-256 `D506BCC12593616E44D6420973D77E11DC3A3CECEE19DC545294938B22D62F10`;
  screenshot `op13-pjz110-300-run1-kernelsu.png` SHA-256
  `F68BCDB971FBBAB744C3A5620732B0B4A7583578E5AF6989C61F0F93F7AC5332`.
- `op13-pjz110-300-run2.log` 5,045 bytes, SHA-256
  `389E2DC4D1E2A888D4218F1B5E318CE3DC3CDE9F2DF83E5228455FAF396DD891`;
  screenshot `op13-pjz110-300-run2-kernelsu.png` SHA-256
  `3DEAAD9525D2834C7CAC93F01FCA619D8E5D5014CA4348027302F56D9B995D65`.
- `op13-pjz110-300-run3-aborted.log` 3,230 bytes, SHA-256
  `958A886D203E84A77B2BB441D6BCEDDF0699B8AFFE679160FF30560A47257378`;
  post-reboot History screenshot
  `op13-pjz110-300-run3-history-after-reboot.png` SHA-256
  `C6B4B3258D7C31C474367692B7DF5E318294A114B86C414CF35ADA9B27D7F3B3`.

## Interpretation

- **3/3 was not achieved.**  This round is 2 successes and 1 failure
  (auto-reboot).  Do not call `.300` validated or stable.
- The cutoff in run3 is the same as the previous 20606 `.202` failure
  (`op13-pjz110-202-attempt1-panic.log`: after `plant1 free_seen=1
  burst hit=1 after 28ms`, before `reaped`/`write`).  The previous 20606
  round on `.202` was 1 success / 3 failures (two auto-reboots, one
  kernel panic/oops), while official 2.6.4 succeeded 3/3 on `.202`.
- Code diff `Shark-en_2.6.4..495ce8f` for OP13 is only the new profile
  entry and the new-kernel mapping; the other change is BakaSU exposed
  only on CVE61157.  So this failure matches a pre-existing instability
  pattern in test build 20606 rather than proving a `.300`-specific
  profile defect.  It also does not prove the new profile is stable.
- Current state after run3 reboot: build `.300`, slot B, boot_id
  `3f4237ec-31d2-4caa-b2c1-76933bbc1132`, Enforcing, no su/kernelsu,
  Shizuku stopped, test APK 20606 still installed, battery 91%.
  Device remains unlocked with the History entry showing In progress.
- Next step requires an owner decision: repeat clean-boot attempts to
  quantify the intermittent failure, or prepare an isolated build/test
  to separate the new profile from the 20606 test-build instability.
  Do not update README/release notes to validated, merge to main, or
  describe this round as 3/3.
