# OP16 PYB110 TZ .301→.302 — TA hash-verification error-handling change

Status: static analysis only, 2026-12-27. No device write or test.
This is the strongest candidate for the reported `.302` rejection of the
gbl_root_hawi / qc-hawi-customloader modified UefiSecApp. The precise
device-level cause was previously unproven; this identifies a concrete
security-relevant code change consistent with that report.

## Result in one paragraph

The old TZ function `FUN_1574dde4` (`.301`) and its `.302` counterpart
`FUN_1574dbc8` iterate over the ELF program-header-like records of an image
and perform digest verification. In `.301`, failures from the per-segment
checks branch to the same finalization path as successful loop completion.
The finalizer's return value then replaces the validator status, so a
failure can become return value 0 (success). `.302` keeps an error status
and returns it directly; only successful completion calls the finalizer.
That is a textbook fail-open error-handling fix and fits the known
UefiSecApp code-hash mismatch being accepted on `.301` but rejected on
`.302`.

## Reproducible analysis

Artifacts are in the local analysis area, not part of Shark-en:

- Ghidra projects: `D:\...\default-workspace\ghidra_tz_proj`
  (`tz301`, `tz302`; analyzed from `tz.img`).
- Exported function tables: `ghidra_tz_proj\out\functions-tz301.tsv` and
  `functions-tz302.tsv`.
- Changed old/new function decompiles and assembly:
  `ghidra_tz_proj\out\decomp-tz301`, `decomp-tz302`,
  `vef-loop-old.asm`, `vef-loop-new.asm`.
- Source TZ images: `E:\rootsec_diag\op16-ota-302\extracted_301\tz.img`
  and `extracted\tz.img`. Both are stripped ELF64 AArch64 with no sections
  or symbols.

Ghidra's function-level attribution of the differential block list:

- Old `.301` `FUN_1574dde4` range `0x1574dde4..0x1574e018`
- New `.302` `FUN_1574dbc8` range `0x1574dbc8..0x1574de14`
- Old loop indexed by `x23`; count is returned by `FUN_1577369c(ctx+0x60)`
  (new `FUN_15773498`). Each iteration fetches a record through
  `FUN_157736a8` / new `FUN_157734a4`.
- The digest length selected at `ctx+0x488` is 0x14 for mode 2, 0x20 for
  mode 3, and 0x30 for mode 4. The loop allocates that digest buffer and
  validates records with a record type field at +0x38 and packed flags at
  +0x28.
- New `FUN_1574b2f4` gates the per-segment verification. The checked
  record fields map to ELF program-header fields through the dispatcher
  `FUN_157734a4`: +0 is p_offset, +8 p_filesz, +0x10 p_memsz,
  +0x18 p_vaddr, +0x20 p_paddr, +0x28 p_flags, +0x30 p_align,
  +0x38 p_type. The gate requires p_type==1 plus particular p_flags
  conditions.
- `FUN_1574fda0` bounds-checks and zeroes the file-size-to-memory-size
  tail. `FUN_1574d750` allocates/uses digest state and compares the
  per-segment digest. `FUN_1574de14` is the finalizer; it calls the
  optional callback at context+0x4d8 through `FUN_1574dec4`.

## Exact control-flow difference

`.301` `FUN_1574dde4`:

```text
0x1574de90  cbnz w0, 0x1574df68     ; get-record failure
0x1574deb4  b.lo  0x1574df80        ; range failure
0x1574dec8  b.hs  0x1574df80
0x1574ded8  b.hi  0x1574df80
0x1574dee8  cbnz w0, 0x1574df80     ; range/zero-tail failure
0x1574df18  cbnz w0, 0x1574df80     ; digest comparison failure
0x1574df30  cbnz w0, 0x1574df80     ; post-check failure
0x1574df40  b     0x1574df80        ; normal loop completion
...
0x1574df68  ... log error ...
0x1574df80  mov x0,x19
0x1574df84  bl  0x1574e018          ; finalizer
0x1574df88  mov w8,#0x4b
0x1574df8c  cmp w0,#0
0x1574df90  movk w8,#0x30,lsl#16
0x1574df94  csel w21,wzr,w8,eq      ; status := 0 if finalizer succeeds
```

The original per-segment error code in w0 is overwritten at the shared
finalizer, and the return status is derived only from the finalizer's
result. A per-segment failure can therefore become success.

`.302` `FUN_1574dbc8`:

```text
0x1574dc74  cbnz w0, 0x1574dd78     ; record error -> status 0x300030
0x1574dc98  b.lo  0x1574dd64        ; range error -> status 0x30007b
0x1574dcac  b.hs  0x1574dd64
0x1574dcbc  b.hi  0x1574dd64
0x1574dccc  cbnz w0, 0x1574dd70     ; retain validator return in w0
0x1574dcfc  cbnz w0, 0x1574dd70
0x1574dd14  cbnz w0, 0x1574dd70
0x1574dd20  b.ne  0x1574dc64        ; next record
0x1574dd24  ... call finalizer ...
0x1574dd38  csel w23,wzr,w8,eq      ; only this success path maps to 0
0x1574dd70  mov w23,w0              ; error is preserved
0x1574dd94  ... cleanup and return w23 ...
```

Both upstream callers return the status in w0. `FUN_1574ea30` branches to
the alternate/failure paths on nonzero; its caller `FUN_1574c4e8` checks
the result and aborts verification on error. `FUN_157c1694` also passes
the inner return through its common exit, and its caller
`FUN_15764874` checks for zero before continuing.

## Why this matters for gbl_root_hawi and qc-hawi-customloader-op16

- Both approaches modify a signed non-PIL UefiSecApp code segment while
  leaving its signed hash segment intact. They rely on TZ accepting the
  code/hash mismatch (the Hawi fail-open).
- The `.302` loop change closes the path where a detected per-segment
  digest mismatch could be overwritten by a successful finalizer. This
  strongly supports the earlier root-cause hypothesis that `.302` TZ
  rejects the modified UefiSecApp before UEFI variable spoofing/BDS.
- It is a generic image-verification error-handling fix, not a new
  signature algorithm. A bypass would therefore need a new logic flaw in
  the `.302` verifier or another accepted load path; simply reusing the
  old malformed image/hash condition should fail.

## Limits and next offline work

- No actual `.302` TA bytes were executed in an emulator or on the phone
  in this analysis. Mapping the source-level fix to the observed black
  screen still relies on the prior external author report and one device
  failure; no device log from that boot exists.
- Not yet reviewed: the ELF-header digest check outside this loop, exact
  parser behavior around the `FUN_1574b2f4` skip predicate, dynamic
  entries, overlap/aliasing between records, and whether any loadable
  executable bytes can be excluded from both the record set and header
  hash. Those are the remaining candidate bypass classes.
- XBL's earlier TZ verification got only an initial check: its
  segment-hash wrapper appears to preserve failures. See the XBL section
  below; this is not a complete audit.

## XBL-side check (initial, negative lead)

`xbl.img` was also imported into `ghidra_xbl_proj` and exported. It has
3,527 functions. Ghidra did not auto-create the function containing the
`Segments hash check SWID-0x%x` reference, but a raw Capstone scan located
the reference at `0x14980778`, inside the unassigned region
`0x149803a8..0x14980924`. The raw disassembly is saved as
`ghidra_xbl_proj/out/segment-hash-function.asm`.

The routine calls the segment-hash worker at `0x149b5970`. On a nonzero
return it takes an error/log path (`0x14980658`..`0x14980698`) and carries
that return through the cleanup csel chain to `w0`; it does not appear to
drop a hash failure as `.301` TZ did. The success-only log
`Segments hash check SWID-0x%x` is emitted at `0x14980770` after a zero
status. This is only a first-pass audit of one XBL routine, not a complete
proof that XBL has no other verification bug. It makes the "patch TZ and
let a sloppy XBL verifier accept it" hypothesis less promising.

Also found XBL strings for `boot_elf_auth.c`, `boot_elf_loader.c`,
`boot_elf_parser.c`, `boot_elf_driver.c`, `Start Verify #%d`,
`Auth Meta SWID-0x%x`, and
`NON_HASHED_SEGMENT_START_OR_END_EXCEEDS_MAX_SEGMENT`. No conclusion drawn
from those strings alone.

## Header integrity limits the obvious p_flags-skip idea

The new loop's skip predicate `FUN_1574b2f4` is attacker-relevant: a
PT_LOAD record for which it returns zero is not digest-checked. The
predicate uses p_flags bits20..26. However the existing qc-hawi
`uefisecapp-patcher.py` verifies that a SHA-384 digest of
`image[:e_phoff + e_phentsize*e_phnum]` (ELF header plus the full program
header table) is present in the signed hash segment, as well as the code
segment digest. Changing p_flags changes that header blob.

Correction: TZ `.302` `FUN_1574f138` does hash/compare after the segment
loop, but its gate is not generic. Decompiling its gate `FUN_15698238`
shows reads of the platform properties `oem_decryption_service_enabled`
and `oem_decryption_sw_ids`; it byte-swaps the image SWID and checks that
SWID against that OEM decryption allowlist. `FUN_1574f138` is therefore
an OEM decryption-service path, not proof of a generic ELF-header check.
The prior statement that this function demonstrated header integrity was
incorrect and is withdrawn.

We still have the separate fact that the legitimate qc-hawi patcher finds
a signed SHA-384 digest of the ELF header+program headers in the hash
table. That is evidence the format expects the header to be authenticated,
but it does not by itself establish where or whether TZ enforces it. The
generic header-digest check location remains an open question. Until it
is found, a p_flags-only skip cannot be ruled out purely on the basis of
this mistaken f138 attribution. The stock-all-PH review below still shows
that all normal executable/data PT_LOADs enter the fixed segment loop;
the remaining question is whether an unsigned header modification can
make a segment bypass that loop without another enforcement firing.

## Other approaches checked at a high level

- VariableDxe direct write: existing extraction and notes show
  `uefivarstore` largely empty/zero and retail path delegates to secure
  world (`VarStoreQseeStorId`, "deferring varstore to secure world").
  No proven Android-root write path to BootNext/OsIndications was found;
  this does not currently bypass TZ and would require separate RE.
- Patching .301 TZ's old verifier back into .302: TZ itself is a prior
  XBL-authenticated image, so this just moves the problem to XBL/PBL.
  The first XBL segment-hash wrapper examined appears to preserve errors.
- Raw `devinfo`, RPMB, or standard Android property writes do not change
  the secure boot state on a locked `.302` device.

No verified bypass is known at the end of this pass. Remaining promising
static work is limited to subtle parser/verifier view differences,
optional-SWID/exemption paths, callback/finalizer state, and a deeper
audit of XBL's authentication logic.

## Round3: mapping the skip predicate onto the actual UefiSecApp

The stock .302 UefiSecApp has 9 program headers:

```text
0 p_type=0          p_flags=0x07000000 p_offset=0x0
1 p_type=1          p_flags=0x5        p_offset=0x1000   filesz=0x1abd0 (code)
2 p_type=1          p_flags=0x4000004  p_offset=0x1c000  filesz=0x8d    (metadata)
3 p_type=1          p_flags=0x6        p_offset=0x1d000  filesz=0x4c8
4 p_type=1          p_flags=0x6        p_offset=0x1e000  filesz=0x8550
5 p_type=2          p_flags=0x6        p_offset=0x27000  filesz=0x130   (dynamic)
6 p_type=1          p_flags=0x6        p_offset=0x27000  filesz=0x5cc8
7 p_type=0x6474e552 p_flags=0x6        p_offset=0x1d000  filesz=0x4c8
8 p_type=0          p_flags=0x2000000  p_offset=0x2d000  filesz=0x11d8  (hash)
```

Applying the new `FUN1574b2f4` predicate to these records, all five
PT_LOAD records (1,2,3,4,6) meet its checks and are fed to the digest
comparison. The records it skips do not define a separate executable
mapping: p_type=2 dynamic and p_type=0x6474e552 overlap file data already
covered by a checked PT_LOAD; p_type=0 records are header/hash metadata.
The hash segment is used as validator input, not code. This removes the
simplest "put payload in an unchecked executable segment" idea for the
stock UefiSecApp layout.

The bounds check in the new loop computes an effective address from
p_paddr relative to context bases, rejects unsigned overflow for
p_memsz, then bounds-checks the resulting p_filesz range. `FUN1574fda0`
independently rejects p_memsz<p_filesz and zeroes the file-to-memory tail;
the header digest protects p_filesz/p_memsz/p_paddr/p_flags/p_type.
No arithmetic/skip error was identified in this pass. This is not proof
that no parser differential exists, but it narrows the candidate to a more
subtle verifier/loader-view mismatch or a different trusted load path.

## Round5 update: the separate index0 digest call is not a header check

The only other caller of `FUN1574d750` is `FUN157c15e0`, called from the
outer image-auth function `FUN15764874`. Raw assembly at the call site
(`0x15765104`) shows:

```text
0x157650ec  mov  x27, xzr          ; size argument = 0
0x157650f0  mov  x28, xzr          ; hash index = 0
0x157650f4  ldr  x2, [sp, #0xb8]   ; data pointer
0x157650f8  mov  x0, x23
0x157650fc  mov  x1, x28
0x15765100  mov  x3, x27
0x15765104  bl   0x157c15e0
```

`FUN157c15e0` passes the same arguments straight through to
`FUN1574d750(context, index=0, ptr, len=0, digest, digest_len)`. The d750
decompilation has no index-specific or zero-size special case: it calls
the hash init/update/final functions with `param_4` and compares the
result to hash-table entry `index`. Thus this call is a zero-length
digest check (possibly a hash-table self-check), not a digest of the
ELF header's 0x238 bytes. The earlier idea that this was an obvious
"index0 header hash" path is also withdrawn.

`FUN1574b4b0` is another user of the same p_flags mask, but it searches for
the special 0x2000000 segment and invokes a callback; it is not evidence
that the other flag bits are acceptable to the loader. The actual generic
header-integrity enforcement point remains unidentified. This leaves the
p_flags-skip idea as an *unverified candidate*: if no separate header
digest check exists or its coverage differs, making the code record fail
`FUN1574b2f4` could suppress the only code-hash comparison. The difficulty
is that the changed header bytes might also be authenticated elsewhere,
and p_flags bits21..26 may affect how the loader maps the segment.

## Round6 external cross-check: signed hash layout and p_flags semantics

Public Qualcomm boot-image documentation and the U-Boot `mkmbn` patch
describe the MBN hash-table layout. Useful sources:

- Qualcomm, "Secure Boot and Image Authentication" technical overview:
  https://www.qualcomm.com/content/dam/qcomm-martech/dm-assets/documents/secure-boot-and-image-authentication.pdf
  It describes hashing the loaded ELF header+program headers and comparing
  with the first hash-table entry, after authenticating the hash segment.
- U-Boot `tools: qcom: introduce mkmbn library` (May 2026) source for
  Qualcomm ELF program-header flags and hash-table generation:
  https://patchwork.ozlabs.org/project/uboot/patch/20260511-b4-qcom-tooling-improvements-v7-2-0c06346e79a9@linaro.org/mbox/
  The patch defines:
  - segment type mask `0x07000000` (shift 24);
  - type `0x2` = hash segment, type `0x7` = ELF-header placeholder;
  - access-type mask `0x00e00000` (shift 21), with 1 = RO;
  - hash entry order: header+PH digests, empty digest for the hash
    segment, then data digests for each memory segment.

Measured directly on the extracted stock `.302` UefiSecApp:

- hash program header: index 8, file offset `0x2d000`, size `0x11d8`;
- SHA-384(ELF bytes `0..0x238`, equal to header+all 9 PHs) occurs at
  hash-segment offset `0x130`;
- SHA-384(code bytes at file offset `0x1000`, length `0x1abd0`) occurs at
  hash-segment offset `0x160`;
- `0x160-0x130 = 0x30` = one SHA-384 digest. So the actual expected-hash
  array is ordered entry0=header+PH table, entry1=code, then the later
  segment digests. The qc-hawi keymaster patcher also names offset
  `hash_off+0x130` as its signed ELF header digest.

This confirms that the format's entry0 is precisely the modified header
bytes that a p_flags-skip would change. The new segment loop only visits
records passing FUN1574b2f4; it skips PH0. A direct check would normally
call the hash comparator with index0 and length0x238.

Ghidra RefsAt shows only two code references to `FUN1574d750`: the loop
call at `0x1574dcf8`, and the wrapper call at `0x157c163c` from
`FUN157c15e0`. The wrapper's only caller passes index0,length0 as noted
above. No direct d750 call with index0,length0x238 was found. This does
not prove entry0 is unchecked: the outer TZ authentication code uses
other crypto/hash APIs (`FUN156d...`) and could compare the header via a
different function. Indeed the public architecture requires it. The
enforcement location therefore remains unidentified, but treating the
header digest as unverified is now a much weaker hypothesis. The
p_flags-only route should not be prioritized without new evidence of a
gap in that other check.

The p_flags access-type field also makes the idea risky: bit patterns 3/4
in bits21..23 make FUN1574b2f4 skip the record, but they may change the
loader's access/protection class. Setting segment type bits to2 can mark
it as a hash segment. No evidence yet of a skip value that preserves
ordinary executable mapping and permission semantics.

## Round7: p_flags semantics and untested candidate images

coreboot `util/qualcomm/mbn_tools.py` (referenced by the U-Boot mkmbn
patch) defines bits20..27 of the Qualcomm extended p_flags:

- bit20: page mode (0 non-paged, 1 paged);
- bits23..21: access type (0 RW, 1 RO, 2 ZI, 3 NOTUSED, 4 SHARED, 7 RWE);
- bits26..24: segment type (2 hash, 7 ELF-header placeholder);
- bit27: pool index.

`FUN1574b2f4` returns true for `p_type==1`, non-paged (bit20==0),
segment type !=2, and access type !=3,4. Thus paged/SHARED/NOTUSED code
segments fall outside its checked set. In the outer loader loop around
`FUN15764874:593..625`, records are processed on `p_type==1`, without
the b2f4 filter, and copied/mapped using their original offsets and sizes.
This revives the p_flags-skip idea as a concrete *hypothesis*, not proof.

We searched direct code readers of the expected-hash pointer
`context+0xd0`: the hash-table initializer d138 stores it; d750 compares
entries; ea30 only applies cache operations to it; and c178c enumerates
only b2f4-eligible records. `FUN157c178c` skips the PH0 header record as
well. No direct comparison of entry0 with the 0x238-byte loaded header
has yet been located. However the entry0 digest is present in the signed
table and Qualcomm explicitly documents the header compare. Other crypto
APIs in the huge outer auth routine could perform it without using d750.
Whether the header is actually checked is unresolved; it is the critical
assumption for the candidate.

Untested local candidates were generated from the stock .302 UefiSecApp
after running the unmodified qc-hawi UefiSecApp patcher (BootNext 7777,
path `\EFI\Boot\BootMenu.efi`):

- directory: `default-workspace/op16-tz302-pflag-research/`
- generator: `make_pflag_candidates.py` (file-only; no device code)
- manifest: `candidates-manifest.json`
- base qc-hawi image SHA-256
  `1ff68ca6334e4a8e44f1ab7030a9aa967d11ea608e6f5177cf792da8fccf3f03`
- paged: code PH p_flags `0x00100005`, SHA-256
  `e26418cca761bd348223a6c12c887e79395ee803592d824fc5d9133c76aee297`
- shared: code PH p_flags `0x00800005`, SHA-256
  `f977409556fbd74c8bdf17ac327259c32bdfde461eb3d973460579083f2f2d00`
- notused: code PH p_flags `0x00600005`, SHA-256
  `743153a6779b1304bfe2df00c134e3ae4fc2aded9ca1e28524060c346ce69fb8`

Static invariants verified by the generator: from the qc-hawi image only
the single p_flags byte at file offset0x7E is changed; low standard
R|X bits remain5; p_type remains1; offset/filesz/paddr unchanged; signed
hash-segment bytes match stock; an offline transcription of b2f4 returns0
for all three candidates (ZI was rejected because b2f4 returns1 there).
The baseline header digest equals signed entry0, candidates' header
digests do not. Baseline qc-hawi code digest differs from signed entry1,
as expected for the code-injection patch that old .301 TZ fail-open
accepted. **No candidate has been flashed, booted, or tested.** Paged,
SHARED and NOTUSED may be rejected, ignored, or mapped non-executably by
the TZ loader. The signed-entry0/header check remains the main blocker.

### Round8 follow-up on loader handling

An instruction scan for direct tests of the extended p_flags values
(`0x00e00000` access mask, `0x00100000` page bit) did not identify an
obvious acceptance/rejection branch in the outer loader. The outer loop
around FUN15764874:593..625 checks `p_type==1` and creates descriptors
with the original p_flags, before the c1694 verifier state machine runs.
It does explicitly adjust type-4 descriptors (`(flags & 0x07000000)==0x04000000`),
but no equivalent visible branch for page bit or SHARED/NOTUSED was found.
This is weak evidence only: the flags may be consumed indirectly or by a
later stage, and constants may be derived/loaded rather than immediate.
No candidate has been executed, so loader acceptance remains unverified.

### Round9: alias/cleanup checks and immediate-offset search

- The `add x0,x19,#0xd0` near `0x1574b47c` is in `FUN_1574b44c`, a cleanup
  function. It passes `context+0xd0` to `FUN_1574de8c` and zeroes the
  context; it does not compare hashes. Thus the direct/indirect uses of
  the expected pointer still resolve only to initialization, d750 compare,
  c178c enumeration of b2f4-eligible records, cache operations in ea30,
  and cleanup.
- A global RX scan for immediate `0x130` found many unrelated stack
  offsets and struct accesses. The one in the crypto library area,
  `FUN_156da8c8`, uses `0x130` as an error code (`0x400130`), not as the
  UefiSecApp hash-table header length. No direct code read of
  `hash_buffer+0x130` for header verification was identified.
- This strengthens the narrow observation but is not proof of absence:
  the header hash may be compared through a differently organized crypto
  helper or by another verification stage. The three p_flag candidates
  remain UNTESTED and the non-verification of entry0 is still an
  unproven prerequisite. Do not treat it as a working bypass.

### Round11: 0x238-length users checked; no UefiSecApp header digest check found

A scan for immediate `0x238` (the UefiSecApp header+PH-table length) found
40 RX sites. The one in the large ELF-loader-like function `FUN_156fde0c`
was a false lead: that function calls b2f4 while enumerating a different
firmware/protocol list (it logs `fw loading failure for protocol ...`),
and its `0x238` is an unrelated structure offset (the code branches on
protocol/type values and writes a bit mask at local_208+0x238). It does
not hash the UefiSecApp ELF header. Other 0x238 uses are stack/unrelated
struct offsets or arithmetic. No generic TA entry0 comparator has been
located.

The static candidate prerequisite remains unresolved. The three local
images (`paged`, `shared`, `notused`) remain UNTESTED and no device write
has occurred. At this point the decisive next evidence would be a
controlled device-side load result (or a fuller symbolic analysis of the
far call graph), not more pattern searches.

### Round12: owner declined device test; further offline cross-checks

- The owner was asked explicitly for permission for one limited device
  test and declined firmly. Do not ask again or perform that test.
  The plan file is marked declined and is a design record only.
- Raw-pointer and PC-relative address scans (ADRP+ADD/ADR) found no extra
  references to d750, c15e0 or d138 beyond the already-known direct code
  references. No hidden function-pointer call to the comparator surfaced.
- Revisited the alternative digest check in d138. `FUN156a1990` is a
  straightforward hash init/update/final helper: it takes a data pointer,
  a length, an output buffer and digest length. In d138 the length is
  `*(ctx+0x68) + (*(ctx+0xa0) * *(ctx+0x88))`, and a separate condition
  `*(ctx+0xa0) * digest_length == uVar15` matches the hash-table count
  relationship. This strongly corresponds to authenticating the
  hash-table/header-metadata region, not hashing the 0x238-byte ELF
  header. It does not supply the missing entry0 comparison.
- These remain negative findings, not proof that an entry0 check is
  absent. With the owner declining hardware tests, the p_flags candidate
  can only remain an unverified hypothesis.

### Round13: reachable hash/memcmp path enumeration (further negative)

- Enumerated all direct callers of the shared hash-init/update/final
  helpers (`FUN156a1908/1914/1948/1990`). Twelve functions call the
  generic wrapper; only two of them are reachable in the direct call
  graph from outer auth `FUN15764874`: d138 (hash-table context init)
  and `FUN1576c054`. The latter hashes a string whose length is found by
  `FUN1566ddf8` and copies a 32-byte result; it neither reads the 48-byte
  ELF header digest nor compares a digest. Other twelve-wrapper callers
  are not reachable from this auth entry by direct calls.
- The remaining reachable memcmp-calling functions were classified:
  FUN156dc8f4 compares two 16-byte marker tags; FUN156f2180 validates a
  16-byte header-like protocol tag and session hash; FUN1576e9a8
  matches 32-byte opaque IDs in tables/lists; FUN156fb96c/156fbe8c
  search strings/records with variable-length comparisons. None compares
  a 48-byte SHA-384 value from the UefiSecApp hash table. d138 and d750
  were already classified.
- Again this is static negative evidence from the direct, resolved call
  graph. It does not prove no header digest enforcement exists (indirect
  calls, copied function tables, or a different cryptographic routine
  could be missed). The p_flags candidates were not tested and the owner
  declined device testing.

### Round10: loader copy and permission mapping of candidate code

Decompiled the segment-placement helper called from the outer auth routine:

- `FUN157679b8` takes the record, source, destination and copied length.
  It checks p_filesz/p_memsz bounds, does `FUN_1566cf30(dest, param5, src)`
  (copy), then zeroes up to the page-rounded end. If `p_flags & 1`
  (standard PF_X), it also calls `FUN_15669cac` (cache operation) on the
  destination. It has no test of extended access/page-type bits. This
  confirms the outer path at least copies our candidate code segment and
  treats it as executable based on PF_X, even after its p_flags high bits
  changed.
- `FUN_15766b7c`, reached later in the outer load path, maps descriptors.
  In its descriptor loop it derives `uVar1 = *descriptor_flags & ~2`,
  optionally keeps all bits depending on an adjacent byte, and passes
  only `uVar1 & 7` (the standard R/W/X bits) to `FUN_156dbc74` for the
  mapping permission. The extended access/page bits do not appear in
  this permission argument. Its other comparisons on descriptor flags
  use low values such as 6 (standard RW), not the extended masks. This
  is encouraging for the candidate reaching a mapped executable segment,
  but the exact descriptor field correspondence is inferred.
- Still no proof of loader reaching this stage after a failed header
  digest; that check remains the unknown. The p_flag candidates stay
  UNTESTED and should not be treated as working.
