# Upstream Shark v2.6.35 / CVE-2026-99491 realcred — CPH2841 comparison (2026-12-19)

## Sources inspected

- Upstream binary release:
  [Yunnijian/Shark-Releases v2.6.35](https://github.com/Yunnijian/Shark-Releases/releases/tag/v2.6.35),
  `Shark-v2.6.35.apk`, 26,549,242 bytes, SHA-256
  `78AB80D704BD1CAAFCE0AF38E87877F3C83B010E9D9C4385B024BA1313CB2D7C`.
- Public author source:
  [Yunnijian/CVE-2026-99491](https://github.com/Yunnijian/CVE-2026-99491)
  at commit `568521e` (2026-12-17), especially
  `tools/realcred/exp.c`, `tools/realcred/README.md`,
  `tools/W61821_agent.c`, `tools/W61821_plant.c`, and
  `tools/realcred/pms110-gb1d12d48-cve99491-profile.json`.
- Local fork: `fix/cph2841-securebits-handshake`, app 2.6.3-test
  versionCode 20625, custom `exploit/src/CPH2841_plant.c` /
  `libcph2841.so`.

The upstream `Yunnijian/Shark` source repository is gone (remote returns
404).  The v2.6.35 APK and the author's CVE-2026-99491 repository are the
available upstream implementations.  The public CVE repository is related
source, not proof that the exact APK binary was built from that tree.

## Upstream routing for the CPH2841 kernel

- Upstream v2.6.35 has no `libcph2841.so`.
- `libk61821r.so` contains the exact release string
  `6.12.69-android16-6-gb1d12d482d76-ab16966461-4k` and the realcred engine
  strings (`real_cred`, `cred == real_cred`, `libksud.so`, etc.).
  No `CPH2841` or `oplus_secure_guard_new` string is present in that library.
- `classes.dex` also contains the exact kernel release.  There is no
  `libcph2841` string in the DEX.
- The public profile `pms110-gb1d12d48-cve99491-profile.json` has the same
  exact `release`, `verified: 0`, `ksu_manager: me.weishu.kernelsu`, and a
  label for OnePlus Ace 7 Pro (PMS110).  The kernel release matches CPH2841
  exactly.

Thus upstream handles this kernel family through the generic realcred
chain, not through Shark-en's separate V2562-derived CPH2841 chain.

## Implementation differences

| | Shark-en CPH2841 | Upstream realcred (gb1d profile) | Upstream W61821 default (6.18) |
|---|---|---|---|
| Entry path | app/Shizuku -> `libcph2841.so __plant` | shell -> standalone `exp` | shell -> `k61821w` single ELF |
| Credential path | V2562-derived parent/child UAF writes, custom securebits handshake | forges `init_cred`, swaps cred/real_cred, normalizes through `setcon` | forged cred, minimal fields, no full uid/euid 0 patch |
| Manager handoff | uid-0/full-cap child runs manager's `ksud late-load` | uid-0/full-cap process (same pid) runs manager's `ksud late-load` | manager KO bound offline with symbol table, `finit_module`, then manager ksud |
| SELinux | writes eight zero bytes starting at `selinux_state-7`, ending at the enforce byte; restores enforce via selinuxfs | writes at `selinux_state`, restores the `initialized` byte before `setcon`; no `/sys/fs/selinux/load` or reloadpolicy call in `exp.c` | zeroes `selinux_state`, restores initialized, reloads the running policy via `/sys/fs/selinux/load`; must not reload after the ksu domain is live |
| Oplus guard | child unloads `oplus_secure_guard_new` then parent sets uid/gid 0 | no explicit `oplus_secure_guard_new` unload in `exp.c` | guard unloaded inside the permissive window; default chain avoids full uid/euid 0 because auto-reload + `root_check` can reboot via `com.oplus.exsystemservice` |
| App integration | in-app library call and custom env (PYB110_KSUD, securebits pipe) | standalone binary; needs manager libksud probe; no Shizuku required | standalone binary; not currently wired into Shark-en |

The upstream sequence for the gb1d profile is realcred only.  Its README
marks the gb1d profile as derived but unverified.  Upstream's safer-looking
SELinux policy reload and minimal-uid design belongs to the separate W61821
single-ELF chain, not to the `exp --mode=real_cred` path exercised here.

The local `-7` SELinux write is intentionally different from upstream's
state+0 write: it avoids clearing `initialized` and the `policycap` bytes
that upstream repairs by reloading the policy.  Porting only the upstream
policy-reload step into the CPH2841 chain would therefore not be a
like-for-like fix.

## CPH2841 clean-boot test of upstream realcred

- Pushed upstream `tools/realcred/exp` (SHA-256
  `7F41E7D621F769C5D75A03B55C7CCDD4D5CD45CEAF04F9C605E6E89E637AFBB0`)
  and the gb1d profile (SHA-256
  `E3D9FA0B7B178236C66454219FF501F300B58EAAF8772B2C7B4F5F88652A598A`)
  to `/data/local/tmp/cve99491/`.
- Ran `./exp ksud-probe`: manager `me.weishu.kernelsu`, KMI
  `android16-6.12`, libksud path found.
- For each run: `adb reboot`, wait for `sys.boot_completed=1`, verify
  uid=2000, `u:r:shell:s0`, SELinux Enforcing, no kernelsu in
  `/proc/modules`, then run `./exp --mode=real_cred` from an adb shell.
- All runs printed `cred == real_cred`, `setcon rc=12`, `late-load
  kmi=android16-6.12 rc=0`, `module Live`, and HAL rules
  (`hal_audio_default`, `hal_camera_default`) patched.

| Run | Result | Boot ID before -> after | Log |
|---|---|---|---|
| 1 | success: uid=0, Enforcing, kernelsu Live, no reboot | `10c7611c…` -> same | `E:\rootsec_diag\upstream-realcred-gb1d-1.log` |
| 2 | success: uid=0, Enforcing, kernelsu Live, no reboot | `e54a7792…` -> same | `E:\rootsec_diag\upstream-realcred-gb1d-2.log` |
| 3 | reboot after `oracle capture failed; deterministic reclaim` | `2e14ab8d-…` -> `9e072a40-4dc3-4824-aada-7d8e24a82bcf` | `E:\rootsec_diag\upstream-realcred-gb1d-3.log` |

The third run recovered with uptime ~8.65 s, `sys.boot.reason=reboot`,
no kernelsu in `/proc/modules`.  That is a real device reboot, not a USB
disconnect.

## Conclusion

- Upstream realcred is a viable second implementation for the exact
  CPH2841 kernel: 2 clean-boot successes, no Shizuku dependency, shorter
  path, `init_cred -> setcon` normal cred handoff, manager late-load and
  HAL policy repair all observed.
- It is **not a drop-in stability fix**: the third clean boot rebooted at
  the reclaim stage.  The same class of intermittent reboot occurs outside
  Shark-en's custom CPH2841 chain.  Upstream's own profile is marked
  unverified.
- Do not replace the CPH2841 engine, pins, or the 20625 release candidate
  from this experiment alone.  No app source/binary was changed here.
- Candidate ideas worth a controlled port: the `init_cred -> setcon`
  credential normalization (removes the parent/child securebits retry
  path), and the default W61821 chain's guard/policy discipline.  Each
  requires a larger engine change and must be tested against the common
  reboot failure before promotion.
