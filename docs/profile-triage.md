# Profile triage checklist

Use this before answering any device/kernel issue. The goal is to prevent
model-name or region inference from replacing an exact trace. A region/model
alias is acceptable only after the boot image and derived profile are verified
identical.

## Mandatory trace

For the exact `uname -r` string, record all five lines:

```text
uname -r (verbatim):
PROFILE_BY_RELEASE entry:
ExploitKind / profile:
BuildConfig gate (ALLOW_EXPERIMENTAL_PROFILES):
expected runtime result:
```

If any line is missing, do not claim supported/unsupported. Ask for the missing
evidence or mark it unverified.

## Where to check

1. `app/app/src/main/java/com/shark/kty/MainActivity.kt`
   - `PROFILE_BY_RELEASE`
   - `resolveExploit()` and `resolveHyperOs4Variant()`
   - `ALLOW_EXPERIMENTAL_PROFILES` / `UNSUPPORTED` branch
   - the runner selection (`lib*.so`) for the enum
2. The actual APK, not only source:
   - About/versionCode from a screenshot or video
   - `classes*.dex` strings for the kernel and enum
   - the release workflow's `SHARK_ALLOW_EXPERIMENTAL` value
3. Logs:
   - `PROFILE_*`, `site`, `low21`, `[cred]`, `RESULT`, `EXIT`

A kernel string present in an APK is not proof of support. The string must reach
a mapped enum and survive every runtime gate.

## Known families (do not mix)

| Kernel prefix | Family | Example |
|---|---|---|
| `6.1.157` | CVE61157 | Ace5 / X7 Pro / F8 Pro / flourite |
| `6.6.118` | CVE66118 | F7 / X7 Pro HyperOS 4 / X8 Pro Max |
| `6.12.69` | CVE61269 | Note 15 / Xiaomi 17 |
| `6.18.21` | CVE61821 | Xiaomi 18 Pro / Pad 9 Pro Max |
| `6.6.127` | 6.6 probe | iQOO Neo 10 / Samsung A56 (unverified) |

Similar model names are not evidence. POCO F7 is `CVE66118_F7`; it is not
`CVE61157` and is not the X7 Pro/F8 Pro family.

## F7 incident

- The F7 kernel was mapped correctly to `CVE66118_F7`.
- The stable APK had the string and enum, but `ALLOW_EXPERIMENTAL_PROFILES`
  converted it to `UNSUPPORTED` at runtime.
- The first reply incorrectly called it `CVE61157` and blamed an old APK.
- The screenshot/video showed `2.5.20 (1068)`, which already disproved the
  "old APK" theory.

## Before posting

- Does the reply contain the exact `uname -r`?
- Does it name the enum and the gate, not just the model?
- If saying "old APK", is there an About/versionCode screenshot or log?
- Is a hypothesis labeled as a hypothesis?
- Is the required input (boot.img / OTA / full Logs) explicit?

## Display name is not a classifier input

`resolveDeviceName()` returns a user-facing market name. On OPPO/OnePlus/
realme it prefers `ro.vendor.oplus.market.name`; otherwise it builds a
name from manufacturer/brand/model. History logs store that display name as
`MODEL=`. The profile resolver does **not** consume it: it uses the raw
`Build.MODEL`, `Build.DEVICE`, and `Build.PRODUCT` values, which can be
numeric codes such as `PKB110` / `OP5A3DL1`.

Since 2026-12-23 the history header also records the raw
`CLASSIFIER_MODEL=`, `CLASSIFIER_DEVICE=`, and `CLASSIFIER_PRODUCT=` values.
Never copy a title, port label, screenshot display name, or old `MODEL=`
line into the classifier-input slot.

## Evidence standard after the #236 misdiagnosis

On 2026-12-23 I saw an issue whose pasted log said `MODEL=OPPO Find X8`,
read the resolver's `contains("X8")` branch, and announced a confirmed
regression to the POCO X8 Pro Max experimental path. The reporter's raw
values were `ro.product.model=PKB110` and `ro.product.device=OP5A3DL1`;
the app selected the generic CVE66118 profile and the report was a
successful untested-device run. The claim was wrong. A preview on an
unrelated OnePlus 12 could not confirm anything about the Find X8 branch.

Required practice:

1. A code-path hypothesis is not a confirmed regression. Use wording such
   as "possible" only when useful; otherwise request the missing raw
   fields first.
2. To say "confirmed", cite the reporter's raw `ro.product.model`,
   `ro.product.device`, and `ro.product.product` (or `Build.*`), the
   Shark-en versionName/versionCode, and the actual log/result. Screenshot
   display names and a pasted `MODEL=` line are not enough.
3. Label `needs-info` and do not change code, merge, or release on an
   unconfirmed device-routing cause. Building or testing on a different
   device does not confirm the target-device path.
4. If new facts refute the diagnosis, edit the original comment promptly,
   mark the hypothesis withdrawn, request no unnecessary user testing,
   revert the code, remove the obsolete branch, and record the correction
   in `docs/workqueue.md`.
