# Shark-en work queue

Own-side tasks only. Pick the first executable item; do not end a patrol with
only a status report while an item below is executable.

## Active

1. **#45 Lenovo Y70 2026** — child task->cred handoff. Failure log shows
   `uid=2000 euid=2000`; the fake-cred stage reports success but the child
   still uses the old cred. A child-pid fallback build was tested: 2/4 (two successes, one selinux
   miss, one reboot). Testing stopped; not stable.
2. **#56 POCO F8 Ultra** — boot image confirms the exact Note 15 kernel
   `g0a1dc0413ec7`; no separate profile is needed. The soft-restart/module
   problem is a manager/cleanup issue; reply posted and no profile change.
3. **#65 POCO M8 5G** — released as **2.5.12** (versionCode 1060) and the issue
   is closed. APK SHA-256 `FA5FBA5A3F97413CF954746EC417CC6760057E9A46C79D9307EE81C4610CDA59`.
4. **#41 Redmi Note 14 Pro 5G** — profile copy-site confirmed at `0xa9b00`;
   tester's `0xab948` does not match this boot. Analyse fake_euid/late-load
   after the image SHA is confirmed.
5. **#58 PR vivo X300 Pro** — blocked on author CI/provenance and a module
   built for the target KMI; the bundled LKM has `vermagic=6.12.76-4k`.
6. **Closed:** #52 Redmi 15C 4G (spray miss, not planned), #54 OPPO A6 5G
   (reboot, no log), #55 Find X10 Pro Max (panic, branch deleted), #60 POCO X8 Pro Max, #63 Xiaomi Pad 8 (experimental), and #62 (duplicate X300) are closed.

## Waiting on tester

- #39 Xiaomi 14T Pro: 1/3, needs two more clean boots.
- #42 REDMAGIC 12 Pro: retry structure unclear.
- #51 vivo X300: fake_cred succeeded but selinux stage missed after 6 rounds; testing stopped. #62 closed as duplicate.
- #54 OPPO A6 5G: test build caused a reboot; stopped.
- #50 / #53: OTA or boot.img. #66 boot.img received (`AE91B66B...`); offsets
  recovered and posted, but the new OP12 profile is not yet built.
- #46 Redmi 15C 5G: provided patched boot is an old Android 8 image, not the
  current `g73d8` build; needs the current stock boot/OTA and full log.
- #26 iQOO 15: exact OTA through AppShare.
- #69 Xiaomi Pad Mini: reported kernel has `g909...`; need exact `adb shell uname -r` and log.
- #73 Redmi Turbo 4: `.tgz` OTA is not directly extractable with the current
  range tool; need the exact `boot.img`.
- PR #68 Find X9: CI absent and only one cold boot; needs 3/3.
- PR #58 X300 Pro: CI green and 3/3 logs documented; holding the large merge
  for explicit maintainer approval.

## Rules

- Exact `uname -r` only; no offset reuse across builds or sibling devices.
- Stable requires 3/3 separate clean boots, one One-click per boot, no reboot.
- Test builds are Actions artifacts, never GitHub Releases.
- Reply to Issues with the required information only.









