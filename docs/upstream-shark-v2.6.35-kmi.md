# Upstream Shark v2.6.35 — 6.18 manager KMI split (2026-12-17)

## Scope

Upstream source remains unavailable. This is APK-only inspection of
`Yunnijian/Shark-Releases` v2.6.34 vs v2.6.35 plus the current Shark-en tree.
No device test was performed.

## Related public source

The Shark application source is gone, but the public
[Yunnijian/CVE-2026-99491](https://github.com/Yunnijian/CVE-2026-99491)
repository now contains the corresponding 6.18 KMI-split reference logic.
This is a related exploit source, not proof of the exact code linked into the
Shark v2.6.35 APK, but the helpers match the release note and the new strings
seen in the APK:

- `tools/W61821_plant.c` has `kmi_split_alt()` (around lines 326-360) and a
  two-pass `ksud debug extract-binary` loop (around lines 382-396).  The
  alternate spelling is `android17-6.18-kg<generation>`, with the generation
  taken from the kernel banner's `-android17-<N>-` and clamped to 5-6.
- `tools/realcred/exp.c` has `ksu_derive_kmi()` (around lines 2634-2695).  It
  probes the manager's `libksud.so` for the split assets
  (`android17-6.18-kg5_kernelsu.ko` / `-kg6_kernelsu.ko`) and keeps both the
  primary and alternate KMI.  Its late-load path (around lines 2923-2957)
  retries with the alternate KMI if the first candidate does not bring the
  module up.

This confirms that the v2.6.35 change is two-part: manager asset selection
and late-load candidate fallback.  Passing a different single KMI value is not
the same fix.

## Official manager APK checks (2026-12-17)

- [FinaSU v2.0.6](https://github.com/LyraVoid/FinaSU/releases/tag/v2.0.6)
  (`me.yuki.fina`, versionCode 33434, versionName v2.0.6, APK SHA-256
  `7bdb0440d9b8cb01b915adc225c6eee0cf3f6d14545f090ac804bd2b4a2c8dad`):
  - Official release assets include `aarch64_android17-6.18-kg5_kernelsu.ko`
    and `-kg6`, but no bare `android17-6.18` KO.
  - The APK's `libksud.so` contains only the split assets (kg5/kg6) and no
    bare asset; the full APK scan also finds only split spellings.
  - **FinaSU v2.0.6 is therefore a confirmed split-KMI manager.**
- [SukiSU Nova v3.0.0](https://github.com/SukiSU-Nova/SukiSU-Nova/releases/tag/v3.0.0)
  (`com.sukisu.nova`, versionCode 35000, versionName v3.0.0, APK SHA-256
  `1202adb835a64d8b3df703da7884a2966f8728c131cffb29fb5f48d31d81ac85`):
  - The released APK contains the bare
    `android17-6.18_kernelsu.ko`, with no kg5/kg6 strings.
  - The official release assets likewise list the bare 6.18 KO only.
  - The upstream v2.6.35 note names SukiSU Nova v3.0.0, but this is **not
    confirmed by the official v3.0.0 release**; it may refer to a newer
    SukiSU Nova build.

Consequently, the currently confirmed exposure is **FinaSU v2.0.6 on 6.18**.
The earlier statement that SukiSU Nova v3.0.0 is already split should not be
relied on until a newer official build is verified.

## Release

- Tag: `v2.6.35`, published 2026-12-17T14:18:52Z
- APK: `Shark-v2.6.35.apk` (26,549,242 bytes), SHA-256
  `78AB80D704BD1CAAFCE0AF38E87877F3C83B010E9D9C4385B024BA1313CB2D7C`
- versionCode 138 / versionName 2.6.35 (package `com.shark.kty`)
- Release note summary:
  - New managers (FinaSU v2.0.6, SukiSU Nova v3.0.0, etc.) split the
    `android17-6.18` KMI into `android17-6.18-kg5` / `android17-6.18-kg6`
    builds, selected by the kernel version generation
    (`-android17-<N>-`).
  - All chains (finit_module KO retrieval and `ksud late-load`) now use dual
    KMI candidates with automatic fallback: new managers go to `-kg5`, older
    managers keep the old name.
  - All kernel payloads were rebuilt.
  - Explicitly named: all 6.18 kernels, including OnePlus 16 (PYB110) kernels
    `6.18.21-android17-5-g5489049a8442-ab16881216-4k` and
    `6.18.21-android17-5-g7fcbffcad3e1-ab16353812-4k`.

## APK diff vs v2.6.34

Both APKs have 141 entries; no entries were added or removed. Changed entries:

- `AndroidManifest.xml`
- `classes.dex` (same byte size, changed hash)
- `assets/dexopt/baseline.prof`
- `lib/arm64-v8a/libk61157.so`
- `lib/arm64-v8a/libk61238.so`
- `lib/arm64-v8a/libk61258x.so`
- `lib/arm64-v8a/libk61269.so`
- `lib/arm64-v8a/libk61821.so`
- `lib/arm64-v8a/libk61821r.so`
- `lib/arm64-v8a/libk61821w.so`
- `lib/arm64-v8a/libk61821x.so`
- `lib/arm64-v8a/libk66118.so`

`libksud_universal.so`, `libsusfs_guard_lkm*.so`, `libadb.so`, and the other
libs are unchanged.

## KMI-related string changes

- All changed kernel libs except `libk61821r.so` gain `-android17-`.
- `libk61157`, `libk61238`, `libk61258x`, `libk61269`, and `libk66118` gain
  `android17-6.18`.
- `libk61821r.so` adds/replaces the manager/ksud diagnostics:
  - added `[*] manager=%s kmi=%s%s%s`
  - added `g_ksud_kmi_alt`
  - changed `[*] ksud` and `[*] late-load` logs to include alternate-KMI state
- `libk61821w.so` adds `kmi_split_alt`.
- The DEX string set is unchanged; the logic change is effectively in compiled
  code and the native payloads, not a new manifest permission or new literal
  manager name.

This is consistent with the release note: alternate KMI selection and fallback
logic added across the 6.18 kernel payloads, including the OP16 engine
(`libk61821r`).

## Current Shark-en behavior

The current Shark-en source has a single KMI value and does not contain
`kg5` / `kg6` or alternate-KMI candidate logic:

- `exploit/rust-k61821/src/main.rs`
  - `let kmi = env_or("PYB110_KMI", "android17-6.18");`
  - passes one KMI to the plant.
- `exploit/src/K61821_plant.c`
  - `const char *kmi = getenv("PYB110_KMI");`
  - falls back to `android17-6.18`
  - builds one command:
    `'%s' late-load --kmi %s --allow-shell --package-name %s`
- `exploit/rust-kplant/src/main.rs`
  - single KMI selection (`k61821p` uses `android17-6.18`).
- No `kg5`, `kg6`, `-android17-`, or alternate-KMI helper was found in the
  current Shark-en tree.

Shark-en uses the selected manager's own `ksud` and LKM in normal mode.
`Dynamic Switching` uses the bundled `libksud_universal.so` universal loader;
that library is unchanged in upstream v2.6.35.

## Shark-en 6.18 binary provenance

The KMI change cannot be fixed by only editing the Rust/C KMI default:

- The app maps the OP16 `.301` kernel
  `6.18.21-android17-5-g5489049a8442-ab16881216-4k` to
  `ExploitKind.WACOM61821R`, which launches `libk61821r.so` with
  `--mode=real_cred` (`MainActivity.kt` around lines 2807 and 3147).
  The checked-in `jniLibs/arm64-v8a/libk61821r.so` is a prebuilt 2,305,832-byte
  library; `exploit/build-all.sh` builds `libk61821.so` but not this library.
- The other 6.18 variants (`libk61821p.so`, `libk61821p553.so`,
  `libk61821g805.so`, `libk61821g805b.so`) are also prebuilt in `jniLibs` and
  are not in the current `build-all.sh` list.
- A byte scan of all six 6.18 libraries in `jniLibs` found zero occurrences of
  `android17-6.18-kg5`, `android17-6.18-kg6`, `g_ksud_kmi_alt`, or
  `kmi_split_alt`; their manager KMI handling is the older single-candidate
  form.

Therefore a proper fix requires updating or rebuilding those prebuilt 6.18
libs (for example, evaluating the corresponding upstream v2.6.35 binaries or
building from source) and validating manager asset selection/late-load on a
device.  Editing only the current Rust/C defaults would not cover the OP16
real_cred path.

## Assessment

- **Likely affected**: normal-mode manager loading on 6.18 chains when the
  installed manager is a split-KMI manager.  This is **confirmed for FinaSU
  v2.0.6**.  SukiSU Nova v3.0.0's official build still uses the bare KMI and
  is not yet confirmed as affected; newer builds may change.  Shark-en
  currently supplies a single `android17-6.18` KMI and has no automatic
  candidate fallback.
- **Not confirmed**: no device test with the new manager APKs, and the
  manager's own `ksud` might accept or internally map the old KMI in some
  versions. Upstream changed this in the exploit chain, so this needs direct
  validation.
- **Different path**: Dynamic Switching's universal loader may not need the
  same change, since upstream's `libksud_universal.so` is unchanged. Do not
  assume normal-mode behavior from the universal path.
- Upstream source is unavailable; no exact upstream code diff can be produced
  from the APK. The release note is the primary description of intent.

## Follow-up

1. Obtain/test FinaSU v2.0.6 on an OP16 (6.18.21, kernel `g5489049a8442` or
   `g7fcbffcad3e1`) in normal manager mode.
2. Compare `ksud late-load --kmi android17-6.18` vs
   `android17-6.18-kg5` behavior and the manager's embedded LKM filenames.
3. If the new managers fail with the old KMI, add a dual-candidate KMI fallback
   to the 6.18 chains (manager asset probe + late-load retry), then retest old
   and new managers on a clean boot.
4. Do not change pins/code based only on the release note. No device was
   available for this check.
