# Shark-en work queue

Active test-build index (run, SHA, version per device): `docs/test-builds.md`.

Own-side tasks only. Pick the first executable item; do not end a patrol with
only a status report while an item below is executable.

## Current stable

**2.5.23** — Redmi K80 (zorn OS4.0.3.0), 3/3. APK SHA-256
`B16D8FA74E821AF6756920FA0B4DA22D098E92AA8351477CE2BD845E811A5787`, versionCode 1071.
Previously stable: 2.5.22 (POCO F7).

## Active test builds

  verified in the APK. Root/module reached `RESULT=SUCCESS`, but the device hit
  a post-run SELinux-context crash; testing stopped pending clean policy.
- **#74 OnePlus Pad Go 2** — `padgo2-6.1.157`, BTF `k_itimer.it=0x78`. Build
  2.5.17-exp / 9026 (`47E4F5AA...`) with `-o-` match; run 1 validated, two more
  clean boots with full logs requested.
  distinct from OP12. Test `46867978735` posted.
  `46868820903`; 1/3 success (KernelSU Working), two more clean boots + logs requested.
- **#85 POCO M8 Pro 5G (OS3.0.308)** — released as **2.5.21** after 3/3
  clean boots; no longer a test build. See `ports/flourite-308-61157/README.md`.
- **#76 / #41 Redmi Note 14 Pro 5G** — note14pro profile, test `46772464213`
  posted; exact boot SHA still needed from #41's tester.

## Blocked / waiting on external input

- **#98 Redmi Note 15 5G (kunzite)** — follow-up to #88; 2/3 on 2.5.12, but attempts were not confirmed as separate clean boots. No engine difference for this kernel in 2.5.23; needs 3 clean-boot logs before any reconsideration.

- **#66 OnePlus 12** — 1/3; two more clean-boot logs requested; reopened after a UTC/JST elapsed-time error.


- **#96 Redmi Note 15 Pro 4G (charoite)** — body empty; exact uname/fingerprint/boot.img/full Logs requested; `page event ids not found` may be a page-owner issue.



- **#95 Redmi Note 14 4G (tanzanite)** — 6.12.30 profile added from the verified OS3.0.303.0.WOGMIXM boot; test 47370055157 (2.5.23-exp / 9030); 3/3 needed.

- **#93 OPPO Reno14 F 5G (CPH2743)** — kernel 6.6.127-android15-8-g1a029ed73e0c-ab15135097-4k unmapped; exact boot.img/OTA + full Logs requested.

- **#90 HONOR Magic7 Pro (PTP-N49)** — kernel 6.6.118-android15-8-gc901ea41aa32-ab15981388-4k maps to CVE66118; 1 success reported, no Logs. Security patch + full uname + 2 more clean boots requested.
- **#91 Realme P4x 5G (RMX5108)** — kernel 6.1.157-android14-11-o-g3d06d91724c unmapped; full template/firmware/OTA/logs requested.



- **Honor Magic 7 Pro (Telegram lead)** — KernelSU-Next history shows CVE-2026-98260-6.6.118 successes, but exact uname -r, firmware, full logs and 3 separate cold boots are missing. Not stable.


- **#81 Xiaomi 15 (dada)** — 3/3 on stable 2.5.17, released as 2.5.18; closed. POCO C75 remains separate.
  older `16.0.5.1301` must not be used.
- **#26 iQOO 15 / X300 Ultra** — same `6.12.58-gdf8d34` kernel, separate devices; exact boot.img/OTA + Logs needed. Public w61258 constants noted but not verified on-device.

- **#69 Xiaomi Pad Mini** — exact OS4.0.3.0.XAOMIXM boot received (SHA `B3AF1514...`, kernel `g0908354dac1b`); maps to gated `CVE66118_HYPEROS4`. Test 47230764758 (2.5.22-exp / 9025) posted; 3/3 needed.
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
- Do not rely on a requester-provided link alone: resolve the exact OTA/boot image from an independent official or mirror source and verify its hash and kernel string before use.
- Stable requires 3/3 separate clean boots, one One-click per boot, no reboot,
  no post-run crash.
- Test builds are Actions artifacts, never GitHub Releases.
- Reply to Issues with the required information only.
- If the current engine has no realistic path to stable support, close the request as not planned (cannot support) with the reason; reopen only for a new primitive or changed firmware.
- Close a request when there is no response for 48 hours; reopen only with the requested data.
- New device/kernel support requests are closed immediately. No new profiles beyond the already-registered issues; future kernel updates are limited to OnePlus 12, OnePlus 13, OnePlus 15, OnePlus 16, and Find X9 Ultra. Requests sent via Telegram are ignored and deleted.






















































































