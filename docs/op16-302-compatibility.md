# OP16 PYB110 17.0.2.302 — compatibility screen (2026-12-21) and boot-failure follow-up (2026-12-22)

Status: **local static analysis complete; the first reported on-device attempt
of gbl-root-hawi on this build ended unbootable**.  The user applied the
module's inactive-slot patch after local update and rebooted; the device
became unbootable (no ADB/fastboot; Qualcomm EDL 9008 is reachable).
The exact cause is not yet identified.  Do not treat the static UefiSecApp
patch success as evidence that this path boots on 302.

## On-device failure follow-up (2026-12-22 JST)

- Owner reported: after local update to `PYB110_17.0.2.302(CN01)` and
  using the gbl-root-hawi module to patch the inactive slot, a reboot
  left the device completely unbootable.  Screen stayed black and the
  buttons produced no visible response.  ADB and fastboot were both
  empty.
- PC USB state observed: first **`Qualcomm HS-USB Diagnostics 900E
  (COM7)`**; after the owner put it into EDL, **`Qualcomm HS-USB QDLoader
  9008 (COM11)`**.  This confirms the device can reach EDL, not that a
  write is authorized.
- The exact module menu option, whether the update/boot sequence matched
  the upstream OTA instructions, the slot state, and any module log were
  not captured; the device is not reachable via ADB to retrieve them.
  Root cause (changed UEFI/XBL path, slot selection, or another patch
  step) is therefore **unconfirmed**.
- No device write, flash, or reboot was performed by this analysis in
  response.  Recovery via authorized EDL / service was recommended and no
  recovery attempt was completed.  The owner stopped at that point
  (`無理無理`).
- Consequence for this document: all earlier statements that the patch
  was "static compatible" remain static observations only.  The
  gbl-root-hawi path is **not validated on 302 and must not be presented
  as working or safe**.  Any testing of Shark-en's WACOM path on 302 is
  also separate from this failed boot-chain patch.

## Artifact

- Version: `PYB110_17.0.2.302(CN01)`
- OTA ID: `PYB110_11.A.49_0490_202612141916`
- post-build: `OnePlus/PYB110/OP64E1L1:17/CP2A.260605.016/C.1661d8e_10db682_111fa62:user/release-keys`
- post-build-incremental: `C.1661d8e_10db682_111fa62`
- Security patch: `2026-12-01` (unchanged from 17.0.2.301)
- Full OTA ZIP: 10,188,887,669 bytes
  - MD5 `1b344c1a13d36be8841e1303909b2c57` (matches the CDN metadata header)
  - SHA-256 `EA9DB4B94C14CB2C33957EB1C6B5AF4FCC3C8AADE7449408D9A057137CFA50B9`
- Location: `E:\rootsec_diag\op16-ota-latest-20261214\8000bcbc32e4409299ef0f89675971a9.zip`
- Acquisition: the user-supplied signed URL expired. The same official taste
  package was re-queried with OPlus-Tracker (`--anti 1 --mode taste`) and
  downloaded from the fresh signed URL. No non-official mirror was used.
- 22 key images were extracted from the payload under
  `E:\rootsec_diag\op16-ota-302\extracted\`; their SHA-256 values were checked
  against the manifest (22/22 matched).

## Partition comparison (17.0.2.301 -> 17.0.2.302)

Both manifests contain 74 partitions. 51 changed, 23 are byte-identical.
The complete list is in `E:\rootsec_diag\op16-ota-302\manifest_compare.json`.

Key unchanged partitions:

- `boot` (100,663,296 bytes): SHA-256 `EF143C10C71324E27A5A9B27AA79C3C06C7441B0A06E0C746EE22BC5BFA33783`
- `vendor_boot` (100,663,296): SHA-256 `ab2537cb2f97f2e6d33713df472ce152156aecbd776930d2817423aec81044fb`
- `vendor_dlkm`, `system_dlkm`, `vendor`, `odm`, `dtbo`, `vbmeta_vendor`
- `android_esp` (`b925eb10…`), `oplus_sec` (`ff56944a…`), `pvmfw` (`bdd95133…`)

Notable changed partitions:

- `init_boot`, `uefisecapp`, `uefi`, `uefi_dtb`, `xbl`, `xbl_config`,
  `keymaster`, `qecp`, `secretkeeper`, `tz`, `aop`, `soccp`, `modem`
- `system`, `system_ext`, `product`, `my_product`, `my_stock`, `my_manifest`
- `vbmeta`, `vbmeta_system` (new hashes for changed content; both keep
  top-level `Flags: 0` and the same rollback indexes as 301)

`qmcs`, `persist`, and `frp` are not OTA payload partitions. The OTA does not
supply new `qmcs` or `persist` data.

## Shark-en (current main)

- The OP16 kernel string is mapped in `MainActivity.kt` exactly as before:
  `6.18.21-android17-5-g5489049a8442-ab16881216-4k` -> `ExploitKind.WACOM61821R`
  -> `libk61821r.so --mode=real_cred`.
- The boot image is identical to 301. Extracted kernel release is the same
  `6.18.21-android17-5-g5489049a8442-ab16881216-4k`; raw kernel image SHA-256
  `1BBDD7A3F1C16E86AB18AF6368DFF6F6194EA321110978C66A9490334CDEAA6F`.
- `vendor_dlkm` and `system_dlkm` are identical to 301 (same kernel modules).
- SELinux policy/context files from `system`, `system_ext`, and `product`
  (76 extracted control files including build.prop/init.rc): **identical
  except `/system/build.prop`**. The seven `system/etc/seccomp_policy`
  files are also identical.
- The changed `Build.FINGERPRINT` is not used as an exploit-selection gate in
  `MainActivity.kt`; there is no OP16-specific build gate equivalent to the
  kunzite block.
- Changelog has no kernel/CVE mitigation entry; the Android security patch
  level is unchanged at 2026-12-01.
- **Finding:** no kernel, module, SELinux, seccomp, or mapping-level mitigation
  against the current Shark-en OP16 path was found. Static compatibility is
  preserved. On-device validation of the 302 build is still pending.
- Scope note: the CVE-2026-143204 UMH chain is a separate AwesomeHyper PoC
  (upstream PR #4 merged) and is not present in current Shark-en main. It is
  not part of this finding.

## gbl-root-hawi

- Upstream latest tag used: **1.1.28** (`toolkit_windows.zip`), not the older
  1.1.7/1.1.16 copies previously present in the workspace.
- `hawi_ta.exe` on the new 302 stock `uefisecapp.img` (SHA-256
  `9EE600E9…F09907`) reports the same pattern as 301:
  `stock ELF64/AArch64 hook=0x5a38 payload=0xdd64 bytes=730`, rc=0.
  - patched output SHA-256:
    `3CA786BFF01D361C2118374AF6E7D0E38BDB524EE943EF7D8C7AD1733094E9B9`
  - control: the same run on the 301 stock image reproduces the previously
    used 301 patched hash `B0EB9E9AFE3FF15CF519F14F265B32E0D27062FF33708F195517BF8DD473A33B`.
- `init_boot`: both ramdisks contain 28 CPIO entries. Only
  `system/etc/ramdisk/build.prop` differs. The `/init` ELF is byte-identical
  (SHA-256 `df0d495ac8f55f7ec13617c612d841a40e057caa617c03890d3b5426fa684415`);
  there is no `init.real` in either stock image. The first-stage init pattern
  inputs are therefore unchanged from 301.
- `vendor_boot`, `android_esp`, `dtbo`, `vendor_dlkm` are identical. `qmcs` is
  not part of the OTA.
- Changed UEFI/XBL/security firmware (`uefi`, `uefi_dtb`, `xbl`,
  `xbl_config`, `keymaster`, `tz`, etc.) means the new UEFI boot path has
  not been exercised with the patched images. **Static patch compatibility
  passes only; the reported on-device attempt with the module patch
  failed to boot.**  Do not use the static pass as a green light on 302.
- Reminder from the upstream OTA flow: after an A/B OTA and before rebooting,
  patch the target slot's own UefiSecApp and refresh `boot.efi` from that
  slot's `android_esp`. Do not copy the old-slot UefiSecApp.

## Skyward (actual51)

- Latest local image: `op16-skyward-vendor_boot-actual51.img`, 100,663,296 bytes,
  SHA-256 `79BEABAD8F2DD2C7CE29F7A812C908CE744E739A6A29F470EDD6A69D2E39A48C`.
- It uses the `vendor_boot` recovery carrier. The 302 stock `vendor_boot` is
  byte-identical to 301 (`ab2537cb…`), and `vendor_dlkm` / `dtbo` are also
  identical. The carrier base and touch-module inputs are unchanged.
- **Finding:** actual51 remains statically compatible with 302. No new Skyward
  image was built. However, the OTA writes the target slot's stock
  `vendor_boot`, so Skyward must be re-applied to that slot after the official
  OTA. Skyward's own full-OTA path remains parked; the normal update route is
  the OPPO local updater.

## Bottom line

All three paths passed their static compatibility screens, but the
gbl-root-hawi on-device follow-up failed:

| Path | Static result | On-device status |
| --- | --- | --- |
| Shark-en (`WACOM61821R`) | kernel/modules/SELinux/seccomp identical; no new gate found | clean-boot on-device validation |
| gbl-root-hawi 1.1.28 | UefiSecApp patch generated; init/first-stage inputs unchanged | **reported unbootable after module inactive-slot patch; cause unconfirmed; do not use** |
| Skyward actual51 | carrier `vendor_boot` and module inputs unchanged | on-device boot on 302; re-apply after official OTA |

No device write, reboot, or flash was performed by this analysis.

## Later firmware-change audit (2026-12-22 JST)

See [op16-302-brick-firmware-analysis.md](op16-302-brick-firmware-analysis.md)
for the 301-vs-302 UEFI/TZ/UefiSecApp audit after the owner clarified that
the inactive-slot patch was made from temporary root and the module
reported success.  Direct cause remains unconfirmed; temp-root type alone
is not a known failure cause in the module.
