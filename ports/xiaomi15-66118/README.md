# Xiaomi 15 (dada)

## Status

**1/1 only. Experimental; not stable.**

## Device

```text
Xiaomi 15 Global
codename dada / 24129PN74G
BP2A.250605.031.A3
OS3.0.303.0.WOCMIXM
Android 16, security patch 2026-08-01
```

Kernel:

```text
6.6.118-android15-8-ge56cf6b09cca-ab15511674-4k
```

## Profile

The kernel string is shared with the POCO C75 (#77), so the app currently
selects the existing `CVE66118` / lake profile. This is a kernel-string match,
not a Xiaomi 15-specific profile.

The first BakaSU run succeeded:

```text
RESULT=SUCCESS
exploit exit=0
uid=0(root)
context=u:r:ksu:s0
SELinux Enforcing
KernelSU module loaded
```

## What is still missing

- APK SHA-256 used for the successful run.
- Two more clean boots with full logs (3/3 total).
- A Xiaomi 15 `boot.img` or full recovery OTA. The public
  `OS3.0.303.0.WOCMIXM` package found so far is firmware-only (modem/dsp/abl),
  with no `boot.img`.
- Independent profile verification. Do not copy the POCO C75 result to this
  device.

Custom manager requests need verifiable provenance; BakaSU is already
supported and does not need a custom addition.
