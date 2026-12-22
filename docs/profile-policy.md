# Profile-based access and self-risk policy

Updated: 2026-12-22 (with Shark-en 2.6.6 still the current published release;
the device-gate relaxation below is on the next feature branch and is not
in the published APK yet).

Shark-en matches the **exact full kernel release** (`uname -r`) to a known
exploit profile. Device names are not an allowlist. The device table in the
README records configurations that have been tested; its rows are test
records, not the set of devices permitted to run.

## Verified configurations

Only configurations listed in the README as verified (3/3 or 4/4 etc.) have
the stated test history. "Verified" applies to that device, firmware and
backend combination, not to every device that happens to share a kernel
release string.

## Known profile, untested device

If the exact kernel release maps to a known profile but the device or
regional variant is not verified:

- the app selects that profile instead of turning the match into
  `Unsupported device`;
- for known collisions and newly mapped but untested profiles, the Home
  screen displays **Untested device profile**, One-click root requires an
  explicit risk confirmation, and auto-root-on-boot is skipped;
- the user proceeds at their own risk. Crashes, kernel panics, auto-reboots,
  data loss, or an unbootable device are possible. No support, recovery
  method, stability guarantee or ETA is offered;
- use one attempt per clean boot; after a failure or reboot, cold-reboot
  first. Do not retry in the same boot.

Known examples of untested collisions: non-V2562 devices sharing a V2562
kernel release (V2514 has a different timer/cred layout and has been reported
to panic); kunzite-family devices other than the verified POCO M8 5G global
configuration (including `kunzite_p_eea`, and Redmi Note 15 5G with reported
lag/reboots); and OnePlus 13R CPH2691 `17.0.1.200` / kernel
`6.1.157-android14-11-o-gf068d80bf43b`, which statically matches the generic
OP12 `k61157` profile but has no on-device test yet.

When a single kernel release has several device-dependent engines, the app
still uses device identifiers to choose among them. That heuristic is not a
validation of the device-profile pair. Profiles marked experimental in the
README remain behind the experimental build flag; this policy does not
enable those.

## Unknown kernel

An unknown full kernel release remains **Unsupported** because no exploit
profile/offsets have been derived for it. It is not guessed from a model
name or a similar kernel string.

## Issue policy

New kernels/profiles and per-device validation are not offered. New device
support requests will be closed. A user success report for an unverified
device is not a validation and does not change the stable table. Bug reports
with the required details on verified configurations remain welcome; reports
on unverified device-profile combinations are at the reporter's own risk
and no fix is promised.
