# CPH2649 17.0.2.300 — conversion and clean-boot validation (2026-12-21 JST)

Status: **Conversion completed and tested with Shark-en 20608.  The owner
accepted the aggregate result on 2026-12-21: 5 successes / 1 auto-reboot
in 6 clean-boot attempts (run1 auto-rebooted; runs2–6 succeeded).  This
is not clean 3/3 and no stability is guaranteed.**

## Device and build

- User reported CPH2649 conversion ready at 23:24 JST.  Serial
  `7ce26aee`, product `CPH2649IN` / `OP5D55L1`, model `CPH2649`.
- Build `CPH2649_17.0.2.300(EX01)`, OTA ID
  `CPH2649_11.H.10_3100_202612081707`, security patch 2026-12-01,
  slot **A**, bootloader verified state orange, Enforcing.
- Kernel **`6.6.118-android15-8-gcfe96e1b603c-ab16683816-4k`**.
- First boot after conversion: boot_id
  `f1fca54c-3e22-496c-9c38-86a22c84e812`, `BOOT_REASON=reboot,factory_reset`.
  Conversion wiped the user apps.
- Installed from local artifacts:
  - **Shark-en 20608 / `2.6.4-300-test`**:
    `E:\rootsec_diag\Shark-en_2.6.4-300-test.apk`,
    32,802,778 bytes, SHA-256
    `BF53450E146AFA7853EA6E13E18C338555FF1ED7996A0B9A72772836479173F5`.
  - KernelSU Manager v3.3.1 (32680); Shizuku 13.6.0.
  - The shared 20608 APK contains both .300 profiles (PJZ110 ge106 and
    CPH2649 gcfe96) and all four relevant k66118 kernel strings.
- Shizuku permission initially showed ColorOS "The permission of adb is
  limited".  The owner set the Developer-options workaround
  ("設定したよ"); after returning to Shark-en, Shizuku became authorized.
  Every attempt restarted Shizuku through
  `/data/local/tmp/rootlab-shizuku-start.sh`.
- Test-only settings: screen timeout 30 minutes, stay_on_while_plugged_in=2.

## Attempts

All attempts used Shark-en 20608, KernelSU 3.3.1, Shizuku 13.6.0 and the
converted `.300` kernel.  Before each One-click, the device showed
`gcfe96e1b603c` + `CVE-2026-98260-6.6.118`, Shizuku authorized, Root
manager KernelSU, Enforcing, no su and no kernelsu module.

| Attempt | boot_id | Start (JST) | Result |
| --- | --- | --- | --- |
| run1 | `f1fca54c-3e22-496c-9c38-86a22c84e812` | 23:29:00 | **auto-reboot in fake_uid; no result** |
| run2 | `a5140b7d-e705-4b7d-b76a-346808e5f757` | 23:31:18 | **SUCCESS**, EXIT=0, 2689ms |
| run3 | `00ed209b-a49d-424c-9c6e-cc332b7967ab` | 23:32:48 | **SUCCESS**, EXIT=0, 2872ms |
| run4 | `b58cb659-47f2-460f-a00a-f7f860efd364` | 23:34:23 | **SUCCESS**, EXIT=0, 2806ms |
| run5 | `5ecce1e3-3c86-4f5f-a1da-134f0adc575e` | 23:35:56 | **SUCCESS**, EXIT=0, 2909ms |
| run6 | `faebeba3-12f9-4601-a781-4fe1c1258c55` | 23:37:26 | **SUCCESS**, EXIT=0, 3190ms |

- run1: the device disappeared within ~8 seconds after tap; it came
  back with boot_id `f864bd89-1472-4f05-9a18-9b819effc837`,
  uptime reset, `ro.boot.bootreason=reboot`, no su/kernelsu.  History
  showed **In progress**.  The partial log is 3,428 chars and ends at
  23:29:02 in the **fake_uid** stage:
  `[+] plant1 free_seen=1 burst hit=1 after 5ms`.  No reaped/write/DONE.
- run2–run6 each had `BOOT_REASON=reboot,shell`.  After One-click:
  `uid=0(root) gid=0(root) context=u:r:ksu:s0`, Enforcing,
  `kernelsu 180224 1 - Live`, and KernelSU Manager displayed
  **Working [Jailbreak mode] / v3.3.1 (32680-5) / LKM**.
- Sequence: **F S S S S S = 5 successes / 1 auto-reboot in 6 attempts**;
  the five follow-up attempts (run2–run6) succeeded consecutively.
- Rebooted after run6 and confirmed final unrooted state:
  boot_id `49f133f5-60b9-43bb-be68-1456d8fbecdc`, uptime 16s, `.300`,
  slot A, Enforcing, no su/kernelsu, Shizuku stopped.

## Evidence (E:\rootsec_diag\)

- run1 aborted log: `op13-cph2649-300-run1-aborted.log`, SHA-256
  `469FE293B0B8D4AA84DAC77529EA5A2411C673929EE2AC24CA8EDCFF44DD9ED9`.
  No screenshot exists because ADB disconnected during capture.
- run2 log `op13-cph2649-300-run2.log` SHA-256
  `2371DA921EB4A38C4AC79F0D3A8A159FE406011D9C1DDAD59ADBB28097EFEF88`;
  screenshot `op13-cph2649-300-run2-kernelsu.png` SHA-256
  `7FD6EC4087BF9C15B54599785073861AB14100926A9098DB9D3892B276069592`.
- run3 log SHA-256
  `D8CC4EF4062DD8CCC323BFD8237C432499D4C2ED25BE606D7814706D3629F9DD`;
  screenshot SHA-256
  `EF6214634BFF42865351209EE714561D24DD5DB1B17933E5FC65E8196EF17411`.
- run4 log SHA-256
  `FBF4D3EB0C15C09D78F55FFEC3F556A5FFABC4A68D688CB335E0242571E6A306`;
  screenshot SHA-256
  `0346B5C4B155F9800A9E14B7E11448C35C7BA09CFA093BDED35BA50A666ED590`.
- run5 log SHA-256
  `E716AC08C8BECC39C6ABD141BE5E2A968991B73E1084C904BCD3FD5C9AA6ABFD`;
  screenshot SHA-256
  `BB32423F1DBDCADEA0D72658B8756850ADF19FB672ACDDD438650D7DCDF521F0`.
- run6 log SHA-256
  `4C02CFA04A9050FF38EB9535086060EC0863E95F1150A1992F2A8ADC8727B26F`;
  screenshot SHA-256
  `59008A18302D4D1C58C529F7A3658B0F89FFA46E9BB0CEC7F5CE465EFB4C1D30`.

## Interpretation

- The first attempt (first boot after factory reset) auto-rebooted in
  the fake_uid stage, the same cutoff seen in the 20606 PJZ110 `.300`
  first-round failure.  Runs 2–6 were 5 consecutive successes.
- This is an intermittent-instability result, not clean 3/3.  The
  CPH2649 `.300` profile was already mapped in main to avoid
  Unsupported after conversion; it remains 3/3 pending and no stability
  guarantee is made.
- On 2026-12-21 the owner accepted this aggregate 5/6 result, including
  the one auto-reboot, without requiring further tests.  README (row and
  warning), release notes and workqueue record this as an
  owner-accepted intermittent-instability result, not clean 3/3 and not
  a stability guarantee.
