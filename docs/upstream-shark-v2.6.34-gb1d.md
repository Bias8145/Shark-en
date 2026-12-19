# Upstream Shark v2.6.34 — gb1d / CVE-2026-99491 notes (2026-12-16)

## Scope

The upstream `Yunnijian/Shark` source repository has been removed.  The
project now publishes APKs only at
[Yunnijian/Shark-Releases](https://github.com/Yunnijian/Shark-Releases).
This note records what can be verified from the latest public release and
APK, not from upstream source.

## Release

- Release: [Shark 2.6.34](https://github.com/Yunnijian/Shark-Releases/releases/tag/v2.6.34)
  (published 2026-12-16 11:13Z), APK `Shark-v2.6.34.apk`,
  versionCode 137 / versionName 2.6.34, SHA-256
  `1BE4909357FE1E81CD14D051A6F7A7FD14891501C208804CC471CF1C2513B52C`.
- Release note: adds OnePlus Ace7 Pro `17.0.2.301` (6.12.69
  `b1d12d48`) `CVE-2026-99491` support; the configuration was provided by
  `@青木信史`.

## APK inspection

- Libraries include `libk61821r.so` (2,309,136 bytes, SHA-256
  `ee0f6161a8e08e968b6603f424b52c502fb32dc50606ee3bff65e0733256348b`),
  but there is **no `libcph2841.so`**.
- `libk61821r.so` contains `gb1d12d482d76` and
  `CVE-2026-99491`, plus `real_cred`-style labels and Wacom/uhid strings.
  It has no `V2562` / `PLANT_CRED_OK` / `oplus_secure_guard_new` strings.
- `classes.dex` contains `gb1d12d482d76`, `99491` and labels including
  `CVE-99491-6.12`, `CVE-99491-6.12 real_cred`, `CVE-99491-6.18` and
  `CVE-99491-6.18 real_cred`; it also contains `CVE-2026-98260` labels.
- A string search of the APK found no `CPH2841`, `PMA110` or `Find X9`
  device-name strings; the mapping appears to be driven by `uname`
  kernel strings.
- The upstream README's supported table still lists only
  `OPPO Find X9 Ultra (PMA110)` with g242 and g5fd, not the gb1d `.300`
  configuration; the table appears stale after the source freeze.

## Interpretation

- The latest upstream release has **kernel-level gb1d 6.12.69 support via
  CVE-2026-99491**, in the existing generic `libk61821r` real_cred family.
- The release note only calls out OnePlus Ace7 Pro.  It does not claim
  verified Find X9 Ultra CPH2841/PMA110 `.300` support, and the PMA110
  entry in the README still lists older kernels.
- Find X9 Ultra `.300` and Ace7 Pro `.301` use the same full
  `6.12.69-...-gb1d12d482d76-ab16966461-4k` release, so the kernel match
  would likely select the same 99491 path.  This has not been verified on
  a Find X9 Ultra here.

## Relationship to Shark-en's CPH2841 chain

- Shark-en's CPH2841 chain is `libcph2841.so` (473,728 bytes, SHA-256
  `4260a727...`), a separate V2562-derived fake-cred/late-load
  implementation with CPH2841-specific guard handling
  (`oplus_secure_guard_new`, `PROFILE_V2562`, `PLANT_CRED_OK`).
- Shark-en's `libk61821r.so` (2,305,832 bytes in the 20624 build) remains
  the OnePlus 16 6.18 real_cred engine and does not contain gb1d.
- The two paths use the same vulnerability class (CVE-2026-99491, Wacom
  UHID UAF) but different engines, credential handling, guard handling
  and handoff code.  Results from one do not directly validate the other.

## Limits / next step

- Upstream source is unavailable; this is APK/README inspection only.
- No Find X9 Ultra `.300` or Ace7 Pro device was tested here for upstream
  2.6.34.
- If a Find X9 Ultra `.300` is available, testing upstream 2.6.34 and
  comparing it with Shark-en's CPH2841 chain would determine whether the
  dedicated CPH2841 chain is still needed.  Do not change the CPH2841 pin
  or remove it based on this note alone.
