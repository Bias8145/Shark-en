# Shark-en work queue

Active test-build index (run, SHA, version per device): `docs/test-builds.md`.

Own-side tasks only. Pick the first executable item; do not end a patrol with
only a status report while an item below is executable.

## Current stable

**2.5.22** — POCO F7 (onyx OS4.0.2.0), 3/3. APK SHA-256
`2F0D77DBE8ECAA84568915D7C3F84CB22E65370838789BC967C09EAE5D805A17`, versionCode 1070.
Previously stable: 2.5.21 (flourite OS3.0.308).

## Active test builds

- **#35 OPPO Reno16F** — manager package fix and `oppo_reno16f` profile selector
  verified in the APK. Root/module reached `RESULT=SUCCESS`, but the device hit
  a post-run SELinux-context crash; testing stopped pending clean policy.
- **#74 OnePlus Pad Go 2** — `padgo2-6.1.157`, BTF `k_itimer.it=0x78`. Build
  2.5.17-exp / 9026 (`47E4F5AA...`) with `-o-` match; run 1 validated, two more
  clean boots with full logs requested.
- **#75 OnePlus 13R** — dedicated `cph2691-6.1.157`; BTF `k_itimer.it=0x78`,
  distinct from OP12. Test `46867978735` posted.
- **#66 OnePlus 12** — `op12-g00d-6.1.157`; BTF `k_itimer.it=0x78`. Test
  `46868820903`; 1/3 success (KernelSU Working), two more clean boots + logs requested.
- **#85 POCO M8 Pro 5G (OS3.0.308)** — released as **2.5.21** after 3/3
  clean boots; no longer a test build. See `ports/flourite-308-61157/README.md`.
- **#77 POCO C75** — `lake` profile, test `46791274131` posted.
- **#76 / #41 Redmi Note 14 Pro 5G** — note14pro profile, test `46772464213`
  posted; exact boot SHA still needed from #41's tester.
- **#73 Redmi Turbo 4** — `rodin` profile, test `46751727813` posted.

## Blocked / waiting on external input

- **#83 A56 DEFEX finding** — the A56 kernel contains Samsung DEFEX credential enforcement (`cred wasn't stored`, `stored [euid/fsuid] current [...]`, `credential violation`). This explains why both `cred=0x820` (9023) and `real_cred=0x818` (9024) writes leave the child at `uid=2000`: DEFEX restores/rejects the credential change. BTF offsets are correct; offset swapping is not the fix. A new primitive or a DEFEX bypass is required.

- **#83 A56 BTF finding** — BTF: `real_cred=0x818`, `cred=0x820`; `getuid` reads `[task+0x820]`. 9023 wrote 0x820, 9024 wrote 0x818; both child `uid=2000`. The `setuid(0)=0` line is a zeroed report, not a success. Next diagnostic: confirm the leaked task's pid/comm and read back `task+0x820`; do not swap offsets blindly.

- **#95 Redmi Note 14 4G (tanzanite)** — 6.12.30-android16-5-g6e872b4863d6-ab13847919-4k unmapped; exact boot.img + full Logs requested.

- **#93 OPPO Reno14 F 5G (CPH2743)** — kernel 6.6.127-android15-8-g1a029ed73e0c-ab15135097-4k unmapped; exact boot.img/OTA + full Logs requested.

- **#90 HONOR Magic7 Pro (PTP-N49)** — kernel 6.6.118-android15-8-gc901ea41aa32-ab15981388-4k maps to CVE66118; 1 success reported, no Logs. Security patch + full uname + 2 more clean boots requested.
- **#91 Realme P4x 5G (RMX5108)** — kernel 6.1.157-android14-11-o-g3d06d91724c unmapped; full template/firmware/OTA/logs requested.


- **#88 Redmi Note 15 5G (kunzite)** — kernel 6.6.118-android15-8-gc4127a25dcf3-ab15863337-4k maps to CVE66118; plant1 burst missed race. 0/3 (slide, page-not-freed, burst missed). Boot SHA verified; timer/copy sites match. Exploit-side reliability; not stable and no further boots for now.

- **Honor Magic 7 Pro (Telegram lead)** — KernelSU-Next history shows CVE-2026-98260-6.6.118 successes, but exact uname -r, firmware, full logs and 3 separate cold boots are missing. Not stable.


- **#81 Xiaomi 15 (dada)** — 3/3 on stable 2.5.17, released as 2.5.18; closed. POCO C75 remains separate.
- **#83 Samsung A56** — 6.6.127 profile test 47117664171 (2.5.21-exp / 9023, `A692D246...`): 0/3, all `FAIL_EXIT=cred`. Profile needs code-side correction; no further boots.
- **#82 iQOO Neo 10 (I2405)** — kernel `6.6.127...g94150e51ff28`; no matching profile. filewale 403; tester supplied the same 6.6.89 boot image twice (SHA 24B7032D..., kernel 0674085E...); rejected. Exact boot received (SHA `5AA10F54...`); test 47241997313 (2.5.22-exp / 9026) posted; 3/3 needed.
- **#80 POCO M7 4G** — model name only; waiting for device/kernel/OTA details.
- **#50 OPPO A5 Pro 5G** — exact `CPH2695_17.0.0.100(EX01)` image unavailable;
  older `16.0.5.1301` must not be used.
- **#53 Realme P1 5G** — exact boot.img / OTA needed.
- **#46 Redmi 15C 5G** — provided boot is Android 8-era; current stock boot/OTA needed.
- **#26 iQOO 15 / X300 Ultra** — same `6.12.58-gdf8d34` kernel, separate devices; exact boot.img/OTA + Logs needed. Public w61258 constants noted but not verified on-device.
- **#43 Reno 14 5G** — waiting for the requested device/firmware details.
- **#44 Redmi Turbo 4** — `uname -a` field was empty/unreliable; waiting for a clean value.
- **#40 Redmi 14C** — model/codename/fingerprint disagree; waiting for clarification.

- **#69 Xiaomi Pad Mini** — exact OS4.0.3.0.XAOMIXM boot received (SHA `B3AF1514...`, kernel `g0908354dac1b`); maps to gated `CVE66118_HYPEROS4`. Test 47230764758 (2.5.22-exp / 9025) posted; 3/3 needed.
- **#34 Xiaomi 17** — 3 successes / 14 boots (#2,#11,#14), never consecutive; 3/3 consecutive still needed.
- **#24 Xiaomi Pad 8** — 1/3; two more clean boots requested.
- **PR #68 Find X9** — merged (`2019d9c`); own OPG07 boot image, 3/3 logs, lib SHA verified. Released as 2.5.19.

## Recently closed`n`n- **#84 POCO F7** — 3/3, released as 2.5.22.

- **#39 Xiaomi 14T Pro** — 3/3, released as 2.5.17.
- **#85 POCO M8 Pro 5G (flourite OS3.0.308)** — 3/3, released as 2.5.21.
- **#78 Redmi Note 15 Pro 5G** — 3/3, released as 2.5.16.
- **#42 REDMAGIC 12 Pro** — released as 2.5.15.
- **#58 vivo X300 Pro PR** — merged, released as 2.5.13.
- **#45 Lenovo / #51 vivo X300 / #54 OPPO A6 5G / #56 / #62 / #63** — closed
  after failed or unsupported testing.

## Rules

- Tester-facing comments: request/result only. Put technical analysis in docs/workqueue, not in the Issue.\n- When new evidence changes the ask, update the existing comment or state what changed; never append a contradictory conclusion.\n- Before replying to a device/kernel issue, complete the trace in
  `docs/profile-triage.md` (kernel -> enum -> gate -> runtime result).
- Exact `uname -r` only; no offset reuse across builds or sibling devices.
- Stable requires 3/3 separate clean boots, one One-click per boot, no reboot,
  no post-run crash.
- Test builds are Actions artifacts, never GitHub Releases.
- Reply to Issues with the required information only.







































































