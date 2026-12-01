# Shark-en work queue

Own-side tasks only. Pick the first executable item; do not end a patrol with
only a status report while an item below is executable.

## Active

1. **#54 OPPO A6 5G** — CPH2785 profile addresses were re-checked against the
   extracted boot image (`do_timer_create`, `dup_task_struct`, `selinux_state`,
   `init_*` all match). The test still reboots and no log was saved, so the next
   step needs a captured panic/log, not another blind build.
2. **#45 Lenovo Y70 2026** — child task->cred handoff. Failure log shows
   `uid=2000 euid=2000`; the fake-cred stage reports success but the child
   still uses the old cred. A child-pid fallback build is posted
   (`46639244903`); wait for its log before changing reclaim timing.
3. **#52 Redmi 15C 4G** — `boot.img` SHA-256
   `4A734A264067FF344663D66B6CA582A899F77CCE008098994BC0C76DE2B85312`
   confirms the profile (timer `0x80195d48`, selinux `0x8236a2e0`, copy
   `0xab93c`). The latest log shows fake_cred success, then the selinux re-plant
   missed after six rounds. Offset is correct; the remaining problem is the
   selinux-stage reclaim reliability. A six-attempt UAF stage build is posted
   (`46647663588`).
4. **#56 POCO F8 Ultra** — boot image confirms the exact Note 15 kernel
   `g0a1dc0413ec7`; no separate profile is needed. The soft-restart/module
   problem is a manager/cleanup issue; reply posted and no profile change.
5. **#65 POCO M8 5G** — released as **2.5.12** (versionCode 1060) and the issue
   is closed. APK SHA-256 `FA5FBA5A3F97413CF954746EC417CC6760057E9A46C79D9307EE81C4610CDA59`.
6. **#41 Redmi Note 14 Pro 5G** — profile copy-site confirmed at `0xa9b00`;
   tester's `0xab948` does not match this boot. Analyse fake_euid/late-load
   after the image SHA is confirmed.
7. **#55 OPPO Find X10 Pro Max** — stopped. The `task_bytes` experiment caused
   panics and the branch was deleted. Do not ship this profile.
8. **#58 PR vivo X300 Pro** — blocked on author CI/provenance and a module
   built for the target KMI; the bundled LKM has `vermagic=6.12.76-4k`.

## Waiting on tester

- #39 Xiaomi 14T Pro: 1/3, needs two more clean boots.
- #42 REDMAGIC 12 Pro: retry structure unclear.
- #51 / #62 vivo X300: test builds posted.
- #54 OPPO A6 5G: test build caused a reboot; stopped.
- #50 / #53: OTA or boot.img.
- #46 Redmi 15C 5G: provided patched boot is an old Android 8 image, not the
  current `g73d8` build; needs the current stock boot/OTA and full log.
- #26 iQOO 15: exact OTA through AppShare.

## Rules

- Exact `uname -r` only; no offset reuse across builds or sibling devices.
- Stable requires 3/3 separate clean boots, one One-click per boot, no reboot.
- Test builds are Actions artifacts, never GitHub Releases.
- Reply to Issues with the required information only.

