# Shark-en work queue

Active test-build index (run, SHA, version per device): `docs/test-builds.md`.

Own-side tasks only. Pick the first executable item; do not end a patrol with
only a status report while an item below is executable.

## Current stable

**2.5.17** — Xiaomi 14T Pro (rothko, `g0baf70f2581d`), 3/3. APK SHA-256
`B8FA6CFB569CC528C8C12F2DE6318CEFB226FEA59333480681918DFFB87DA96`, versionCode 1065.

## Active test builds

- **#35 OPPO Reno16F** — manager package fix and `oppo_reno16f` profile selector
  verified in the APK. Root/module reached `RESULT=SUCCESS`, but the device hit
  a post-run SELinux-context crash; testing stopped pending clean policy.
- **#74 OnePlus Pad Go 2** — `padgo2-6.1.157`, BTF `k_itimer.it=0x78`. Current
  build is 2.5.17-exp / 9025 (`6844BDF1...`); tester still had 9016 installed.
- **#75 OnePlus 13R** — dedicated `cph2691-6.1.157`; BTF `k_itimer.it=0x78`,
  distinct from OP12. Test `46867978735` posted.
- **#66 OnePlus 12** — `op12-g00d-6.1.157`; BTF confirmed `k_itimer.it=0x78`.
  Test `46868820903` posted.
- **#77 POCO C75** — `lake` profile, test `46791274131` posted.
- **#76 / #41 Redmi Note 14 Pro 5G** — note14pro profile, test `46772464213`
  posted; exact boot SHA still needed from #41's tester.
- **#73 Redmi Turbo 4** — `rodin` profile, test `46751727813` posted.

## Blocked / waiting on external input

- **#81 Xiaomi 15 (dada)** — same `ge56cf6b09cca` kernel as POCO C75 but separate device; 1/1 success; public firmware zip has no boot.img, so APK SHA, boot.img/full OTA, and two more clean boots requested. Custom-manager request answered: BakaSU is already supported; arbitrary packages need package/activity/libksud/APK.
- **#80 POCO M7 4G** — model name only; waiting for device/kernel/OTA details.
- **#50 OPPO A5 Pro 5G** — exact `CPH2695_17.0.0.100(EX01)` image unavailable;
  older `16.0.5.1301` must not be used.
- **#53 Realme P1 5G** — exact boot.img / OTA needed.
- **#46 Redmi 15C 5G** — provided boot is Android 8-era; current stock boot/OTA needed.
- **#26 iQOO 15** — waiting for the direct ROM link.
- **#43 Reno 14 5G** — waiting for the requested device/firmware details.
- **#44 Redmi Turbo 4** — `uname -a` field was empty/unreliable; waiting for a clean value.
- **#40 Redmi 14C** — model/codename/fingerprint disagree; waiting for clarification.
- **#21 POCO F7** — test artifact posted; waiting for the result.
- **#69 Xiaomi Pad Mini** — waiting for the exact `adb shell uname -r` and log.
- **#34 Xiaomi 17** — previous logs were failures; needs new successful logs.
- **#24 Xiaomi Pad 8** — 1/3; two more clean boots requested.
- **PR #68 Find X9** — `gradlew.bat` removed and lib provenance verified: SHA-256 `E420EFC0...`; both `g7704...` and `g925a...` strings present. Blocker: constants come from a CPH2747 boot but are claimed for OPG07/OnePlus 15/15R; scope to OPG07 and provide its own boot or keep experimental, plus 3/3.

## Recently closed

- **#39 Xiaomi 14T Pro** — 3/3, released as 2.5.17.
- **#78 Redmi Note 15 Pro 5G** — 3/3, released as 2.5.16.
- **#42 REDMAGIC 12 Pro** — released as 2.5.15.
- **#58 vivo X300 Pro PR** — merged, released as 2.5.13.
- **#45 Lenovo / #51 vivo X300 / #54 OPPO A6 5G / #56 / #62 / #63** — closed
  after failed or unsupported testing.

## Rules

- Exact `uname -r` only; no offset reuse across builds or sibling devices.
- Stable requires 3/3 separate clean boots, one One-click per boot, no reboot,
  no post-run crash.
- Test builds are Actions artifacts, never GitHub Releases.
- Reply to Issues with the required information only.
















