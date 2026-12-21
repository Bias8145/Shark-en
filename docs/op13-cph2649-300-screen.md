# CPH2649 17.0.2.300 — static profile screen (2026-12-21 JST)

Status: **candidate integrated into main for the converted CPH2649 .300 build;
combined signed test APK 20608 built.  Owner accepted the validation result
on 2026-12-21: 5 successes / 1 auto-reboot in 6 attempts; not clean 3/3 and
no stability is guaranteed.**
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
- At main `2fb182d` this release was not present in `MainActivity.kt`,
  README, or the native profile source.  CPH2649 mapped only the older g4127
  release.  The candidate implementation is on `feat/op13-cph2649-300`.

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

## Mitigation check — begin_new_exec call order

- Raw kernel extracted to `work_mit/Image`; `derive_offsets.py` produced
  `kallsyms.txt`.  The `begin_new_exec` disassembly (function
  `0xffffffc0803d4de4`, script `check_begin_new_exec_order.py`) shows:
  `unshare_files` -> `set_mm_exe_file` -> `exec_task_namespaces` ->
  `posix_cpu_timers_exit` (calls at `...5160`, `...5184`, `...51f0`,
  `...5208`).
- This is the **old order** (`cleanup_first=false`), not the early
  POSIX-timer cleanup that was found in CPH2841 .300 and judged to mitigate
  the known 98260 exec-failure trigger.  So that specific mitigation was
  **not** applied to CPH2649 .300.
- That makes the kernel a plausible candidate, but it is not proof of
  exploitability or stability.

## What this does and does not establish

- The kernel is a same-layout **candidate** for the existing k66118 engine,
  with two site-address changes.
- It is not covered by the earlier CPH2649 17.0.1.202 validation (which itself
  was incomplete: 1/3 with the 2.6.3-test build, plus an unexplained timeout
  in the 2.6.1 baseline).
- Candidate added on branch `feat/op13-cph2649-300` (commit `8b9d3f7`) and
  integrated into main on 2026-12-21 so a converted CPH2649 `.300` is not
  classified as Unsupported: new `K66118_plant.c`
  entry (`timer_site 0xffffffc080195d6c`, `timer_low21 0x195d6c`,
  `K66118_FLAG_RELIABILITY`, `off_task_cred=0x820`), MainActivity mapping,
  README and Unreleased entries.
- `cargo build --release --features k66118` succeeded; rebuilt
  `libk66118.so` is 451,872 bytes, SHA-256
  `17F37539C7135F84176B6770C7B99B139B9BFDDBD11D86BE06B14920C6E08CB4`
  and embeds both old g4127 and new gcfe96 kernel strings.
- `assembleDebug` and `assembleRelease` succeeded.  Signed test APK:
  `E:\rootsec_diag\op13-cph2649-ota-300\Shark-en_2.6.4-cph2649-test.apk`,
  versionName `2.6.4-cph2649-test`, versionCode 20607, 32,802,790 bytes,
  SHA-256 `69752B2C03B9B1BAABC29B1D3A618B36DACDFD8EBF5A63BF3040DEAAC35A35FA`.
  APK signer verified as V2 and matches the release certificate SHA-256
  `6fdc...9f36`.
- After integrating the branch code into main (with accepted PJZ110 .300
  and CPH2649 .300 present together), rebuilt Cargo release and Gradle
  release successfully.  Combined signed test APK:
  `E:\rootsec_diag\Shark-en_2.6.4-300-test.apk`,
  versionName `2.6.4-300-test`, versionCode 20608, 32,802,778 bytes,
  SHA-256 `BF53450E146AFA7853EA6E13E18C338555FF1ED7996A0B9A72772836479173F5`.
  Signer V2 matches the release certificate (`6FDCE1B1…9F36`); its
  `libk66118.so` is 451,872 bytes, SHA-256 `17F37539…8CB4`, containing
  all four relevant kernel strings (PJZ gb1422/ge106, CPH2649 gc4127/gcfe96).
  Official 2.6.4 does **not** include this profile; use the rebuilt test
  build for the converted device.
- Device validation on the converted CPH2649 (Shark-en 20608) was
  performed on 2026-12-21: run1 auto-rebooted during fake_uid and
  runs2–6 succeeded, giving 5 successes / 1 auto-reboot in 6 attempts.
  The owner accepted this result; it is not clean 3/3 and no stability
  is guaranteed.  Full attempts and evidence are in
  `docs/op13-cph2649-300-validation.md`.
