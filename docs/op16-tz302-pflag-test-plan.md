# OP16 .302 p_flags-skip — controlled device-test plan (not authorized)

Status: proposed only, 2026-12-27. **No write, reboot, or device test has
been performed or is authorized by this document.** Explicit owner
approval was requested on 2026-12-28 and declined. Do not ask again and
do not execute this plan. This file is retained as a record of the
proposed design only; it is not permission.

## Question this test answers

The offline candidates modify one byte of the UefiSecApp code program
header (`p_flags`) and also carry the qc-hawi UefiSecApp code patch. The
segment loop uses FUN1574b2f4 and skips the changed record, while the
outer loader still copies the segment using p_type==1/PF_X and maps with
standard low permission bits. The unresolved question is whether another
TZ check verifies signed hash-table entry 0 (SHA-384 of ELF header+PHs)
and rejects every candidate before it loads.

If a candidate gets past TA authentication and the qc-hawi UEFI override
executes, the p_flags hypothesis is confirmed. If it fails at
authentication, that does not identify the checker but rules these
candidates out. Either result is useful offline research evidence.

## Candidate images (local, never tested)

Directory: `default-workspace/op16-tz302-pflag-research/`.

- `paged`: code PH p_flags 0x00100005, SHA-256
  e26418cca761bd348223a6c12c887e79395ee803592d824fc5d9133c76aee297
- `shared`: code PH p_flags 0x00800005, SHA-256
  f977409556fbd74c8bdf17ac327259c32bdfde461eb3d973460579083f2f2d00
- `notused`: code PH p_flags 0x00600005, SHA-256
  743153a6779b1304bfe2df00c134e3ae4fc2aded9ca1e28524060c346ce69fb8

Base: stock `.302` UefiSecApp with unmodified qc-hawi
`uefisecapp-patcher.py`, BootNext 7777 / `\EFI\Boot\BootMenu.efi`.
Candidate-specific change versus base is only file offset 0x7E. Signed
hash segment is byte-identical to stock. `candidates-manifest.json` holds
the complete static record.

## Preconditions — all must be true before approval is executable

1. Owner explicitly authorizes a write to unit1 and a boot attempt with
   an experimental, unverified UefiSecApp image. (Declined 2026-12-28:
   not granted; this plan must not be executed.)
2. Unit1 is actually in the intended .302, booted state and there is a
   root/temp-root path to back up and write the needed UefiSecApp
   partition(s). Do not infer this from the other unit's state.
3. A recovery route has been confirmed for this exact unit after a bad
   TA boot (for example an authorized flashing/EDL path or another
   owner-approved recoverable method). Read-only handling and a written
   recovery note are prepared.
4. Current active slot, `uefisecapp_a/b` layout, full partition
   size/footer and the stock image for that exact unit are backed up and
   SHA-256 recorded. Preserve all backups unchanged.
5. One candidate is selected for the first attempt; do not chain boot
   attempts. A failed/black-screen boot is a stop signal, not a retry cue.
6. If qc-hawi's own procedure needs a qmcs/EFI payload present, that disk
   and path should be prepared separately through an already verified
   step. Do not use this test to validate unrelated boot changes.

## Minimal experiment

The detailed write procedure should be prepared only after approval and
after the unit state is known. The experiment itself should be narrow:

- Restore/hold stock first if the unit is not in a known baseline.
- Apply exactly one candidate to the relevant UefiSecApp location while
  preserving surrounding partition/footer data. No modifications to TZ,
  bootloader, boot images, keymaster, or other partitions are needed for
  this hypothesis.
- Perform one controlled reboot and record the outcome:
  - (A) reaches the qc-hawi custom BootMenu / custom EFI path, or
    otherwise shows the injected GetVariable path is alive;
  - (B) fails to boot / falls back to EDL / otherwise rejects the image;
  - (C) boots but no override (loader/verification behavior not as
    expected).
- On (B) or any unstable result, stop and restore stock via the prepared
  recovery route; do not try another flag variant or repeated boots.
- A successful (A) confirms the p_flags-skip hypothesis but does not by
  itself mean the full bootloader unlock is complete. The already-known
  qc-hawi/gbl unlock steps would still be needed and separately verified.

## Risks

- The previous modified-UefiSecApp attempt on .302 resulted in a black
  screen/no ADB/fastboot. Any candidate can cause the same failure mode.
- Changing an ELF header invalidates its signed header digest. The very
  hypothesis is that TZ does not enforce it here; if wrong, rejection is
  expected.
- The changed loader class may be handled differently later (paged,
  SHARED, NOTUSED). The static evidence only shows early copy/mapping.
- Do not call this unlock, do not promise recoverability, and do not
  proceed without explicit owner permission.

## Evidence that would justify proceeding

The best candidate is the one most likely to be accepted as an ordinary
executable mapping while outside b2f4. Static evidence currently:

- all three have low PF_R|PF_X bits 5 and p_type=1;
- outer copy routine FUN157679b8 ignores extended mode bits and copies
  the segment, flushing cache for PF_X;
- later mapping passes only low three permission bits;
- no separate entry0 comparator was located after checking expected-hash
  pointer uses, d750 refs, and immediate 0x238/0x130 uses;
- but Qualcomm documentation says entry0 should be verified, and the
  checker may be hidden in another crypto/stage path.

This is a reasoned hypothesis, not proof. No hardware test has occurred.
