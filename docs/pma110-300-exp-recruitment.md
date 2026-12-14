# PMA110 .300 experimental recruitment

Target device:

```text
OnePlus 16 / Find X9 Ultra PMA110
ColorOS 17.0.2.300
```

Required kernel:

```text
6.12.69-android16-6-gb1d12d482d76-ab16966461-4k
```

Test build:

```text
Shark-en 2.6.1-exp
versionCode 20602
SHA-256 55991D23D730B865F4E0AE8DA1176C6CF1B7AB42397288368137D4FD9AB32E18
```

## Requirements

```text
- PMA110 / .300
- exact uname -r above
- temporary root is available
- full partition backup can be taken before testing
- clean boot log can be provided
- tester accepts that this is experimental and may brick the device
```

## Required report

```sh
uname -r
getprop ro.product.device
getprop ro.product.model
getprop ro.build.fingerprint
getprop ro.build.version.incremental
```

App:

```text
versionName
versionCode
manager / backend
```

Logs:

```text
- clean boot logcat from boot to app launch
- the app status shown before pressing start
- the full output after the run
```

## Warning

```text
This is a test build, not a stable release.
Do not test on a daily driver.
Keep a backup and do not wipe it.
```
