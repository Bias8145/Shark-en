# Request support for your device

Shark-en can add a device only after the **exact kernel**, firmware, and
security patch are known. Please read this page before opening a request. It
takes about five minutes.

**This is a request, not a support guarantee.** Do not flash anything.

## Before you start

- A Windows, Linux, or macOS PC with `adb` installed
- USB debugging enabled on the phone
- The phone connected by USB and authorized
- The phone is yours and you can reboot it for testing
- A full OTA / firmware link for the exact build (no `boot.img` extraction needed)

## Run these commands on the PC

Do not run them inside a phone terminal. `adb shell` must be in front of every
on-device command.

```bash
adb devices
adb shell uname -r
adb shell uname -a
adb shell getprop ro.build.fingerprint
adb shell getprop ro.build.version.security_patch
adb shell getprop ro.build.version.release
adb shell getprop ro.build.display.id
```

`adb devices` must show the phone as `device`, not `unauthorized`.

If `uname` prints your PC's kernel, the `adb shell` prefix is missing.

## What the request needs

| Item | Why |
| --- | --- |
| Device model and codename | identifies the hardware |
| Full build display ID | identifies the firmware |
| Exact `uname -r` | Shark-en matches the full kernel string |
| Build fingerprint | confirms the build |
| Android version and security patch | compatibility |
| Manager / manager version | KernelSU, KernelSU Next, Magisk, APatch, etc. |
| Backend | Shizuku, Stellar, Wireless ADB |
| Full OTA / firmware link | lets the maintainer analyze the kernel |
| Complete Shark-en log | shows the actual failure |

The form also asks for a short description and an optional `boot.img` link.
A link is enough; do not extract `boot.img` just for this request.

## After submitting

Open the new issue and attach the complete log from **Logs -> Share / Export
log**. Drag the file into a comment. A screenshot of the last few lines is not
enough.

Redact serial numbers, account names, and anything else private.

## Ready?

[Open the device support form](https://github.com/kpgc10kai/Shark-en/issues/new?template=device-support.yml)

Before submitting, search the existing device requests. If your exact model,
firmware, and kernel are already reported, add your information there instead.
The same link can be shared on Twitter/X, Telegram, Discord, or any other
platform.
