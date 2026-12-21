# CPH2649 17.0.2.300 — static profile screen (2026-12-21 JST)

Status: **static screen only; no device test and no Shark-en code change**.
This build was not tested before the user supplied the OTA link on
2026-12-21.  It has a different kernel from the supported CPH2649 g4127
build, so it is a new profile candidate, not a repeat of the .202 test.

## OTA

- Version: **CPH2649_17.0.2.300(EX01)**
- OTA ID: **CPH2649_11.H.10_3100_202612081707**
- post-build: `OnePlus/CPH2649IN/OP5D55L1:17/CP2A.260605.016/V.R4T3.456e089-1df6ee4-1df6c34:user/release-keys`
- post-build-incremental: `V.R4T3.456e089-1df6ee4-1df6c34`
- Security patch: 2026-12-01
- ZIP: 8,968,678,359 bytes
  - MD5 `47be82faccfaa93c46a403defb1886e3` (matches `x-oss-meta-filemd5`)
  - SHA-256 `61E601A6E826F904EA25C4F03F29236D0934994FD47727560FD6CCE6E9E3CC4A`
- Local ZIP: `E:\rootsec_diag\op13-cph2649-ota-300\CPH2649_17.0.2.300.zip`
- Source: official user-supplied signed URL.  The URL is GET-signed; HEAD
  gives a misleading OSS SignatureDoesNotMatch.  A Range GET confirmed it and
  the full GET download completed before the signed expiry.
- Payload has 54 partitions (listed in `extract_boot.py` output).

## New kernel / Shark-en status

- New `boot.img` SHA-256: `17D8D5FA10CEEF532E2E6298BDCD16B928C5930B0DBB3BC4A2DAD391CE8E2712`
- Kernel release: **`6.6.118-android15-8-gcfe96e1b603c-ab16683816-4k`**
- Raw kernel image SHA-256: `4B190249BD9845F134D081B255D5E9F1CB5056A5E08491034866A330CDC718FC`
- Built `Wed Oct 21 21:38:07 UTC 2026` (from the kernel version string).
- This release is **not present** in current Shark-en main (`MainActivity.kt`,
  README, or the native profile source).  CPH2649 currently maps only the
  older g4127 release; this .300 build would not reach a profile without a
  new mapping.

`shark-port pipeline` against `Shark-en-port/port/baselines/k66118-cph2653.json`:

- engine: **k66118**
- classification: **same-layout** (BTF layout matches)
- differences: only `timer_site` and `timer_low21`
  - `timer_site`: `0xffffffc080195d48` -> **`0xffffffc080195d6c`**
  - `timer_low21`: `0x195d48` -> **`0x195d6c`**
- unchanged fields include `copy_low21=0xab93c`, `selinux_state=0xffffffc08236a2e0`,
  `panic_on_warn=0xffffffc08211ae0c`, `task_cred=0x820`, `k_itimer_it=0x78`
  and the remaining BTF symbols.
- The existing g4127 CPH2649 profile carries `K66118_FLAG_RELIABILITY` in
  `exploit/src/K66118_plant.c`; any new entry should be reviewed on that basis.
- Static report: `E:\rootsec_diag\op13-cph2649-ota-300\pipeline-report.txt`;
  derived profile JSON is nested in that report.

## What this does and does not establish

- The kernel is a same-layout **candidate** for the existing k66118 engine,
  with two site-address changes.
- It is not covered by the earlier CPH2649 17.0.1.202 validation (which itself
  was incomplete: 1/3 with the 2.6.3-test build, plus an unexplained timeout
  in the 2.6.1 baseline).
- No candidate entry was written to Shark-en, no native library or APK was
  built, and no device test or flash was performed.  On-device 3/3 clean-boot
  validation is required before any support claim.
