# OP16 PYB110 17.0.2.302 boot failure — firmware-change audit (preliminary)

Date: 2026-12-22 JST.  This extends
[op16-302-compatibility.md](op16-302-compatibility.md) with a direct
301-vs-302 binary comparison after the owner reported that a
`gbl-root-hawi 1.1.28` inactive-slot patch left the phone unbootable.

Status: **direct cause not identified**.  No device access, write, flash,
or reboot was performed for this audit.  The phone is unreachable via
ADB/fastboot and only the earlier 900E→9008 observation is available;
no post-patch module log or slot state has been captured.

## Owner-supplied context

- The inactive-slot patch was done **after the local update to 302**,
  from a **temporary root**, not a permanent root.
- The module log displayed a **patch-success message**.
- Exact button/checkbox selections, target-slot letter, root provider, and
  full log text have not been provided.  No module log is in this repo.

### Later owner confirmations

- The same `gbl-root-hawi 1.1.28` had already booted successfully on 301.
- The local update to 302 had completed, the phone was not rebooted before
  the patch, and the owner confirmed the target was the correct slot
  (the slot containing 302).
- The operation was **Patch Other Slot**, with `Update qmcs` enabled.
- The optional `first-stage` and `vendor_boot` patches were **not selected**.
  The successful 301 configuration also had neither optional patch.
- Temporary root for the failed attempt was **Shark-en + KernelSU**, and
  the module showed a patch-success message.  The root provider used for
  the earlier successful 301 run was not explicitly confirmed.

These answers remove the obvious wrong-slot / update-race / differing
optional-patch / first-time-1.1.28 explanations.  Attempting the same
operating configuration on 302 is now the primary correlation, so a
302-specific firmware behavior difference is the leading candidate.
This still does not identify a particular changed function, and does not
prove that no unreported state difference existed.

## Evidence and artifacts

- Old 301 payload: `D:\...\default-workspace\op16-ota-301\payload.bin`.
  Selected images extracted with per-op/hash verification to
  `E:\rootsec_diag\op16-ota-302\extracted_301\`.
- New 302 images: `E:\rootsec_diag\op16-ota-302\extracted\`.
- Old/new manifests: `...\manifest_compare.json` (51 changed, 23 identical
  of 74 partitions).
- UEFI FV dumps and logs: `E:\rootsec_diag\op16-ota-302\uefi_compare\`.
- TZ comparison outputs and patched UefiSecApp tests:
  `E:\rootsec_diag\op16-ota-302\` and `...\hawi_ta_tests\`.

## Partition-level differences (301 → 302)

- Large functional-looking changes are concentrated in **`uefi`**
  (2,096,055 differing bytes of 3,584,000) and **`tz`**
  (2,324,459 differing bytes; size 4,116,480 → 4,112,384).
- `xbl` (95 diff bytes), `xbl_config` (99), `keymaster` (101),
  `uefi_dtb` (96), `uefisecapp` (98), `qecp` (96), `secretkeeper` (102):
  the changes are small runs at the tail (version/signature/metadata
  area).  They do not look like a wholesale code replacement; this is a
  classification, not a proof that no byte carries semantics.
- `xbl_ramdump` differs in 39,247 bytes; its only changed printable
  strings are build date/UUID/version strings.
- `vendor_boot`, `boot`, `vendor_dlkm`, `android_esp` are byte-identical
  per the existing manifest comparison; `init_boot` differs only in
  ramdisk `system/etc/ramdisk/build.prop` (167 bytes in the image;
  `/init` is identical).  `qmcs` and `persist` are not OTA payloads.
- TZ version string changes from `TZ.XF.6.1-00082.1-HAWI-1.180303.3`
  to `...180303.5`; its changed strings are mostly removed QUP/SPI
  diagnostics, with no new verification-related message found.

## UEFI 301→302

- FV parsing yields the same structure and the same 145 blobs on both
  sides.  Nine blobs are byte-identical.  Of the 136 changed blobs, all
  differing bytes fall inside printable-ASCII runs except **one**:
  `pe_1_002.bin`, the **SECURITY_CORE / Sec** TE image
  (GUID `8af09f13-44c5-96ec-1437-dd899cb5ee5d`, TE body 198,856 bytes).
  This printable-string mask is a heuristic; it separates embedded
  build paths from likely code, not a formal proof.
- Key SecureBoot/bootpolicy modules — `VariableDxe`, `BdsDxe`,
  `VerifiedBootDxe`, `GblAvbDxe`, `GblAvfDxe`, `BootControlDxe`,
  `SecurityStubDxe`, `SecRSADxe`, `Hash2DxeCrypto`, `OplusSecurityDxe`,
  `TzDxeLA`, `DxeCore`, `PvmfwDxe`, `ScmDxeCompat` — show
  99.9–100% normalized instruction-sequence agreement.  The remaining
  differences are at addresses where `.text` contains strings such as
  `/code/source/...` (build paths), not around their normal code flow.
- Sec TE full-`.text` recheck (skip undecodable bytes and resume at the
  next 4-byte boundary): 38,972→38,971 decoded instructions.  After
  normalizing immediates/addresses, Levenshtein editops are 66
  (45 replace, 10 insert, 11 delete) in 12 blocks; normalized similarity
  0.99831.  The largest block (RVA 0x5fa0–0x61a0, 40 edits) is an
  ASCII-string builder writing into a global buffer.  Other blocks are
  embedded build-path/date strings, a pointer table, alignment padding,
  and single string-offset immediates.  No changed SecureBoot or
  boot-policy decision was identified; this is not a bit-for-bit proof
  that every instruction is semantically identical.

## UefiSecApp and gbl-root-hawi

- `uefisecapp.img` has five LOAD segments.  **All five loaded segments
  are byte-identical between 301 and 302.**  The 98 differing bytes lie
  after the last LOAD segment, in the final metadata/signature area.
- `hawi_ta.exe` from `gbl-root-hawi 1.1.28` succeeds on both 301 and 302
  stock inputs with the same hook=0x5a38, payload=0xdd64, 730-byte
  payload.  Its patched outputs are
  `E:\rootsec_diag\op16-ota-302\hawi_ta_tests\old301.uefisecapp.patched.img`
  (SHA-256 B0EB9E9A…A33B) and
  `...\new302.uefisecapp.patched.img` (SHA-256 3CA786BF…4E9B9).
- The two patched files have **all five loaded segments byte-identical**;
  only non-loaded metadata differs.  Thus the code delivered by the
  patch is the same on 301 and 302; this audit found no evidence that
  the patch itself generated different code or missed its hook on 302.

## TZ 301→302

- ELF64, 30 non-empty LOAD segments; several data segments shifted by
  one page because one data segment shrank by 0x1000.  Matching by
  virtual address: main code at VA 0x15669000 changed in 812,125 bytes;
  executable VA 0xd8601000 and 0xd87a4000 changed in only 8 bytes each;
  the first VA 0x14689000 segment has 28 differing bytes.  Most other
  loaded code segments, including the 0xa2000 and 0x77000 blocks, are
  byte-identical.
- Capstone disassembly of the changed main code: 375,808 instructions on
  both sides.  Raw operand text agrees 87.7% because code movement
  changes branch/address fields.  After normalizing hexadecimal/numeric
  operands and addresses, RapidFuzz's ratio is 99.9% and normalized
  Levenshtein similarity is 0.99805: **734 edit operations in 84
  blocks**.  The largest block is padding/data near the segment end.
  Code-change blocks reference strings for QUP I3C IBI/I2C-hub
  permissions, SPI full-duplex transfers, qupv3 clock setup (core2x,
  S/M AHB, SE clocks), XPU/TZIO permissions, and crypto init paths.
  No changed block referenced SecureBoot, AVB, UefiSecApp or a boot
  loader verification path in this string-reference scan.

## What this means for the direct cause

- The patched UefiSecApp's loaded code did not change.  The old and new
  patched UefiSecApp are equivalent at load level.  This makes "the
  module patched a different UefiSecApp code than it did on 301" an
  unlikely explanation.
- The modules that read/return UEFI SecureBoot variables (`VariableDxe`,
  `BdsDxe`, etc.) did not gain an obvious new check.  The only UEFI
  module with non-string code differences is Sec, and a new check was
  not identified.  TZ changed, but its instruction stream is 99.9%
  similar after address normalization; no specific rejection path was
  found.
- Therefore the evidence does **not** establish that a 302 security
  change rejected the patch.  It also does not rule out a subtle
  TZ/UEFI behavior difference.  The direct cause remains **unconfirmed**.
- The earlier setup/state-mismatch candidates were answered by the owner:
  same 1.1.28 had booted 301, the correct target slot and completed update
  were used, qmcs was updated, and the same absence of optional patches is
  confirmed for the working 301 configuration.  They are therefore not
  supported as explanations.  A 302-specific firmware difference is the
  leading candidate, but the responsible changed function is unknown.

## Temporary-root question

- In `bl_flasher.sh`, the preflight checks only UID 0, SoC/platform,
  mounts, absence of symlinks, geometry and tool availability; there is
  no permanent-root check and no root-type-specific branch.
- `hawi_write_entry` hashes the written UefiSecApp and rejects a
  readback mismatch.  `hawi_put` writes a staging file, syncs, moves it,
  and checks source/destination hashes.  `run_flash` records success only
  after `hawi_run` succeeds and any selected first-stage/vendor_boot
  patch finishes without error.  A success status should therefore mean
  the selected writes and readback checks completed; a silently failed
  write is unlikely.
- Temporary root disappearing on reboot is intended and does not undo
  the already-flushed block-device writes.  Root type alone is not
  evidence of a boot-failure cause.  It is still necessary to check the
  actual log text (target slot, patch options, errors) and how the temp
  root was obtained.

## ARB (anti-rollback) check — 2026-12-22

- A community report attributed to the gbl-root-hawi author said that
  after 302 fake re-lock stops working and produces a black screen, and
  mentioned ARB.  This is an external report, not a primary log from this
  phone.  The owner additionally noted that the ARB index did not rise.
- We parsed `xbl_config.img` from both OTAs with the hash-table-v8-aware
  parser in `Bartixxx32/OnePlus-antirollchecker` (`arb_parser.py`):
  - 301: ARB index **0**, OEM metadata major **4**, minor **0**
  - 302: ARB index **0**, OEM metadata major **4**, minor **0**
- `koaaN/arbextract` 1.0 reports 37/0/3 for both because on OnePlus16's
  v8 hash-table layout it reads 16 bytes early (the classic slot is
  `(37,0,3,0)`; at `classic+16` the record is `(4,0,0,0)`).  The tracker
  source explicitly documents this v8 shift.  Do not use the 37/3 output
  as the ARB value.
- Therefore the static OTA metadata shows **no ARB index increase from
  301 to 302**.  A classic anti-rollback downgrade rejection is not
  supported by this data.  This does not exclude a change in signature /
  enforcement or a device-side fuse state that is not in the package;
  those cannot be read without the phone.  The author's black-screen
  report still deserves weight as an external on-device observation.

## gbl-root-hawi applied path — component-by-component result

The path is: XBL → stock UEFI variable/boot manager → patched UefiSecApp
(fake SecureBoot / BootNext → BDS) → qmcs BDS → persist boot.efi made
from android_esp → Android.  With the same 1.1.28, same no-optional-patch
setting and correct 302 slot, compare each component:

- **XBL / xbl_config:** all differing bytes are inside the final
  non-loaded PT_NULL hash segment.  The loadable ELF segments are
  unchanged.  XBL's own hash metadata, xbl_config OEM metadata and ARB
  all parse identically at 301 and 302 (ARB0 / OEM4.0).  No changed XBL
  execution or configuration path found.
- **UEFI variable / boot manager:** `VariableDxe` (contains the
  `qcom.tz.uefisecapp` path) and `BdsDxe` (SecureBoot/BootNext/BootOrder
  consumption) differ only within embedded build-path strings; their
  executable bytes are unchanged.  Other boot-chain drivers behave the
  same by the earlier byte/normalized-instruction checks.
- **Patched UefiSecApp:** all five loaded segments are byte-identical
  before and after patching; the fake-variable answers and BDS path are
  generated by the same payload at the same hook.
- **Shared boot files:** qmcs (BDS) and persist/efisp (boot.efi) are not
  OTA payload partitions and were not re-flashed by this OTA; the new
  slot's stock android_esp is byte-identical to 301, so a freshly built
  boot.efi is identical in code too.  The optional first-stage/vendor_boot
  patches were not used on the working 301 setup nor on 302.
- **Conclusion:** none of the path components actually used by
  gbl-root-hawi has an identified 302 code difference.  The only code
  differences found (UEFI Sec string-builder/string offsets, TZ peripheral
  and XPU/clock/crypto functions) do not sit in this path at the level
  our static scan can see.  A pre-path rejection by a changed signature,
  a data-only rule, or an unlocated TZ/UEFI behavior remains an
  unproven hypothesis; this comparison cannot identify the black-screen
  cause.

## QQ screenshot claim: new verification of the modified UEFI-related partition

An owner-provided screenshot (12:14, 22 Dec JST) of a OnePlus group chat
says, in Chinese, that fake re-lock modified the UEFI partition, an update
added a check to that partition, and the check is failing.  This is an
external claim without a log or named check; it is not proof by itself.

Checks against the firmware:

- gbl-root-hawi 1.1.28 writes `uefisecapp$target` and the shared qmcs BDS
  / persist boot.efi; it does **not** write the `uefi` partition itself.
  The relevant altered partition is therefore UefiSecApp, not `uefi`.
- The 99 differing bytes in `xbl_config` lie at offsets 0x251–0x2b6 of
  its PT_NULL hash segment.  The parsed hash-table body (offset 0x120,
  size 0x120, ending at 0x240) is **unchanged**; the 302 differences are
  in the following signature/certificate area.  XBL's loaded segments
  are unchanged.  There is no changed hash-table record in these images.
- We hashed the 301 and 302 UefiSecApp images with SHA-1/SHA-256/SHA-384/
  SHA-512 and searched for 16-, 20-, 24-, 32-, 48- and 64-byte prefixes in
  the 301/302 XBL, xbl_config, UEFI and TZ images: **no match** appeared
  in either version.  No new embedded UefiSecApp digest was found there.
- No new verification-related strings appeared in UEFI/TZ strings; the
  changed UEFI code was the Sec string-builder / data-offset set and the
  changed TZ code was in peripheral/clock/XPU code, as documented above.

Thus the screenshot's "added check" cannot be matched in these images to
a new digest table, a new XBL code path or a new UEFI/TZ verification
function.  This does not disprove a check hidden in data/runtime state or
in an unlocated code block; it leaves the claimed check unverified and
the direct cause still unconfirmed.

## Critical follow-up: TZ's TA fail-open explains the missing check

The owner identified the QQ speaker as the gbl-root-hawi author.  The
author's claim is specifically about the **UEFI-related partition being
verified after the update**.  The missing mechanism is not an external
digest table; it is Qualcomm TZ's own TA authentication.

- `XingChenRS/qc-hawi-customloader` documents the hawi-generation TZ
  **fail-open**: when TZ authenticates a non-PIL TA such as
  `uefisecapp` or `keymaster`, it accepts an abnormal/modified code
  segment as long as the TA's signed hash segment is unchanged.
  `gbl-root-hawi`'s `hawi_ta` intentionally leaves the signed hash
  segment untouched while changing the executable code.
- I verified this on the actual images.  The first executable LOAD
  segment is offset 0x1000, size 0x1abd0 for both stock images.  Its
  SHA-384 is `723dcc6df937b3aa2414938291e71385...` and **is present in
  the signed hash segment** of the stock TA.  After the 1.1.28 patch the
  same segment's SHA-384 is `552cf49cd8ebfa1f578416ef4a0ad654...` and is
  **not present** in that untouched hash segment.  301 and 302 behave
  identically in this check.
- A strict TZ verifier would therefore reject the patched UefiSecApp
  while loading `qcom.tz.uefisecapp`.  This happens **before** UEFI can
  ask UefiSecApp for the spoofed SecureBoot/BootNext variables, so the
  BDS/boot.efi part of the boot flow is never reached.  That fits the
  black screen and the absence of ADB/fastboot, and it also explains
  why no new UefiSecApp digest external to the TA was found.
- TZ changed from `...HAWI-1.180303.3` to `.5`; its main code has
  substantial normalized differences.  The author's report says the
  post-update check rejects the modification.  I have not yet mapped the
  fail-open fix to a specific TZ function (TZ has no symbols; the
  obvious hash/auth helper string references are in unchanged code
  ranges).  The mechanism is therefore strongly supported by the author
  report + TA hash mismatch + TZ update, but the exact patched TZ
  instruction is not proven.

**Scope correction:** earlier statements that the gbl-root-hawi path has
no changed code compared the path after assuming the patched UefiSecApp
loads.  They do not cover TZ's decision whether to accept the modified
TA.  That pre-load check is now the leading explanation for the brick;
the "no boot-flow logic difference" finding applies only after a
successful TA load.  ARB index is unchanged (0), but this is a separate
TA-integrity enforcement path, so it does not conflict with that value.

### Can the fail-open fix be localized in the302 TZ?

Attempted, but not yet successful:

- All TZ executable PT_LOAD segments were compared.  Outside the main
  text segment only two `R E` segments differ, and each differs by just
  8 bytes of embedded ASCII build date/time (Sep 16 → Dec 7).  The other
  large RX segments are byte-identical.  So any code change is confined
  mostly to the 1.5MB main text.
- In the main text, normalized editops remain 734 in 84 blocks.  We
  resolved string references from those blocks; they are QUP I3C/SPI,
  I2C-hub permissions, clock setup, XPU/TZIO permissions, crypto/selftest
  and related peripheral code.  The largest block is padding/data.
- Searching the changed blocks for TZ's observable TA-verification
  strings found no hit.  The strings `CElfFile_invoke`, `getTAHash`,
  `getABLHash`, `computeSHA256ImgHash`, `OEM_Blacklisting_TA_auth_type`,
  `OEM_pil_secure_app_load_region_size`, `OEM_enable_secboot_tool_secelf_comp`
  all exist in TZ, and the direct code cross-references found for the
  latter config/hash strings lie outside the302 changed ranges.  This
  is negative evidence, not proof: the verifier may be a helper without
  these strings, or invoked indirectly.
- TZ has no section/symbol names available in these images.  Locating
  the actual fail-open comparison would require function-level recovery
  of the verifier.  No such mapping was completed, and we should not
  claim a particular instruction was changed.

Bottom line after this pass: the author's report of a post-update
rejection of the modified UEFI-related partition, combined with the
strict-TA-hash mismatch on the patched UefiSecApp and the TZ `.3→.5`
update, makes TZ rejecting the patched TA at load the best explanation.
The exact code change remains unproven.

## Final boot-flow-focused assessment after owner confirmations

The owner later confirmed that the same 1.1.28 and the same no-optional-
patch configuration had worked on 301, with the correct target/update
sequence.  The owner also said 301 was probably on permanent root, but
logs are no longer retrievable.

Across the partition images, the code that directly controls the
UEFI→Android boot flow (BdsDxe, VariableDxe, VerifiedBootDxe, GblAvbDxe,
GblAvfDxe, BootControlDxe and related modules) is unchanged apart from
embedded build-path strings.  UefiSecApp loaded code and its patched
loaded code are identical.  The UEFI Sec TE and TZ differences documented
above are real, but their located changes are string/pointer data or
peripheral-service code, not a UEFI boot decision path.  **I did not find
evidence of a boot-flow logic difference that explains the 302 failure.**
This is an evidence-based negative result, not proof that no unlocated
effect, data-only policy/rollback change, or hardware-state issue exists.

## Remaining useful inputs

1. Full module log/status text or screenshot, with target/options and
   `Boot files verified`/readback lines.
2. Whether the earlier successful 301 run also used Shark-en + KernelSU
   temporary root.
3. Any independent sign that another state change happened between the
   working 301 boot and 302 (for example an out-of-band partition write).

Without those, and with the phone unavailable for test/log retrieval,
the direct boot-failure cause cannot be proven from firmware alone.
