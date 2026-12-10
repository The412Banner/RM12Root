# Shark-en work queue

Active test-build index (run, SHA, version per device): `docs/test-builds.md`.

Own-side tasks only. Pick the first executable item; do not end a patrol with
only a status report while an item below is executable.

## Current stable

**2.6.0** — OnePlus 16 (PYB110) .301 / CVE-2026-99491. APK SHA-256
`891F9D994A1D2462914DD68E7AE67A4A1CAAB46F1BE885714582F8424BDB7C20`, versionCode 20600.
Previously stable: 2.5.27 (Redmi K80 stable-gate fix); 2.5.26 (vivo X300 Ultra V2562); 2.5.25 (profile identity); 2.5.24 (Redmi Note 14 4G).

OnePlus 12 6.1 profile: 3/3 clean boots on 9032; included in the stable
supported table (no new version/tag required; the profile is already in 2.5.24).

## Open PRs

None.

## Post-merge gates

- **#122 CVE61157 manager gate** — FinaSU prototype: the base CVE61157
  (OnePlus 12) stage script now takes `PYB110_MANAGER_PKG`, so it can locate
  `me.yuki.fina` and its `libksud.so`. KernelSU remains available; FinaSU is
  offered only on the base CVE61157 profile. Other 6.1.157 profiles remain
  KernelSU-only until their native libraries are rebuilt the same way.
  `assembleDebug` passed. Not tested on an OP12, not released; 3/3 clean
  boots are required before any support claim.

- **#108 vivo X300 Ultra all-manager support** — merged as `75295e3`. V2502 is
  not rebuilt: the build ships the tested `8614B7D4…` runner and CI pins that
  artifact, while still compiling the post-merge source. V2502 was retested
  3/3 on `8614B7D4…` (run 47534600363, logs in
  `ports/v2502/README.md`); do not ship a rebuilt `libv2502.so` until 3/3 is
  reported on the new hash. V2562 remains the tested route.

## Active test builds
  verified in the APK. Root/module reached `RESULT=SUCCESS`, but the device hit
  a post-run SELinux-context crash; testing stopped pending clean policy.
- **#74 OnePlus Pad Go 2** — `padgo2-6.1.157`, BTF `k_itimer.it=0x78`. Build
  2.5.17-exp / 9026 (`47E4F5AA...`) with `-o-` match; run 1 validated, two more
  clean boots with full logs requested.
  distinct from OP12. Test `46867978735` posted.
  `46868820903`; 1/3 success (KernelSU Working), two more clean boots + logs requested.
- **#85 POCO M8 Pro 5G (OS3.0.308)** — released as **2.5.21** after 3/3
  clean boots; no longer a test build. See `ports/flourite-308-61157/README.md`.
- **#76 / #41 Redmi Note 14 Pro 5G** — note14pro profile, test `46772464213`
  posted; exact boot SHA still needed from #41's tester.

## Blocked / waiting on external input



- **#96 Redmi Note 15 Pro 4G (charoite)** — closed 2026-12-06 as a new-device request under the current policy; no triage or profile work.

- **#106 OPPO Find X9 Pro (PLG110)** — closed 2026-12-06 after the reporter
  switched from KernelSU Next 3.4.2 to official KernelSU 3.3.1. The clean
  cold-boot log then showed `LATE_LOAD_RC=0`, `MODULE_LOADED`,
  `RESULT=SUCCESS`; ReZygisk and Vector-SR mounted. No code change was needed.




- **#93 OPPO Reno14 F 5G (CPH2743)** — closed 2026-12-06 as a new-device request under the current policy; no triage or profile work.

- **#90 HONOR Magic7 Pro (PTP-N49)** — kernel 6.6.118-android15-8-gc901ea41aa32-ab15981388-4k maps to CVE66118; 1 success reported, no Logs. Security patch + full uname + 2 more clean boots requested.
- **#91 Realme P4x 5G (RMX5108)** — kernel 6.1.157-android14-11-o-g3d06d91724c unmapped; full template/firmware/OTA/logs requested.



- **Honor Magic 7 Pro (Telegram lead)** — KernelSU-Next history shows CVE-2026-98260-6.6.118 successes, but exact uname -r, firmware, full logs and 3 separate cold boots are missing. Not stable.


- **#81 Xiaomi 15 (dada)** — 3/3 on stable 2.5.17, released as 2.5.18; closed. POCO C75 remains separate.
  older `16.0.5.1301` must not be used.
- **#26 iQOO 15 / X300 Ultra** — closed 2026-12-06; no 1/3 or 2/3 success was reported. Remains unsupported; no stable or partial-success claim.

- **#69 Xiaomi Pad Mini** — 48-hour closure on 2026-12-06; no reply and no 3/3 result after the 2.5.22-exp / 9025 test build. Remains unsupported/experimental; not listed as partial success.
- **#24 Xiaomi Pad 8** — closed 2026-12-06 after the 48-hour no-reply window; 1/3 result remains in README's Experimental devices with partial success as unstable/self-risk.
- **PR #68 Find X9** — merged (`2019d9c`); own OPG07 boot image, 3/3 logs, lib SHA verified. Released as 2.5.19.

## Recently closed`n`n- **#132 Redmi Note 15 4G** — closed 2026-12-10 as a new-device request; no support.
- **#84 POCO F7** — 3/3, released as 2.5.22.

- **#39 Xiaomi 14T Pro** — 3/3, released as 2.5.17.
- **#85 POCO M8 Pro 5G (flourite OS3.0.308)** — 3/3, released as 2.5.21.
- **#78 Redmi Note 15 Pro 5G** — 3/3, released as 2.5.16.
- **#42 REDMAGIC 12 Pro** — released as 2.5.15.
- **#58 vivo X300 Pro PR** — merged, released as 2.5.13. Merged runner retested 3/3 on 2026-12-05 (run `47534600363`, canonical `8614b7d4…`); no pending retest.
- **#45 Lenovo / #51 vivo X300 / #54 OPPO A6 5G / #56 / #62 / #63** — closed
  after failed or unsupported testing.

## OP16 gbl-root-hawi (2026-12-09)

- Full 22-byte loader patch and bootstate-only (0x23474/0x248E8/0x24A10) both
  end in `init_user0_failed` (`misc`: `--prompt_and_wipe_data
  --reason=init_user0_failed`).
- Fastboot-only (0x6AA4 `CBZ -> B`) boots Android normally with
  `verifiedbootstate=orange`, `flash.locked=0`, `vbmeta.device_state=unlocked`.
- Therefore the bootstate group alone breaks userdata initialization; ADRL,
  warning suppression and the fastboot branch are not required for that
  failure. FBE key derivation is the leading mechanism but is not directly
  logged yet.
- Active state: full hawi `uefisecapp/qmcs/persist` with the 22-byte
  `boot.efi`; Android boots `green/locked` and Key Attestation reports
  `T=TEE`. Physical fastboot is still `unlocked: yes`; BL was not re-locked.
  Keymaster is stock; userdata was recreated under this bootstate.
- Failure captures: `gbl-failure-capture/20261209-204608`,
  `gbl-failure-capture/20261209-210153`. Test package:
  `op16-gbl301-fastboot-only`.
- Individual bootstate edits: `0x23474` alone boots; `0x248E8`
  alone and `0x24A10` alone both reproduce `init_user0_failed`. B/C force the
  final bootstate to 0/locked, while A does not. This isolates the final
  bootstate value/sink as the userdata-breaking change. FBE key derivation is
  still the leading mechanism, without a direct key log.

- ADRL-only (`0x2A804..0x2A80A`) boots Android with
  `ro.boot.vbmeta.device_state=locked` while `verifiedbootstate=orange` and
  `flash.locked=0`; FBE/userdata remains intact. This is a partial, property
  level spoof only, not a Strong Integrity solution.

- ADRL+fastboot (`0x2A804..0x2A80A` + `0x6AA4`) boots normally
  with `vbmeta.device_state=locked`, `verifiedbootstate=orange`,
  `flash.locked=0`; no `init_user0_failed`. Useful partial-spoof plus stock
  fastboot build, still not Strong Integrity.




### hawi full bootstate spoof: success

- Full 22-byte boot.efi + **Skyward Recovery UI の手動 Format Data** で
  Android が起動。`mke2fs` を shell から叩く方式は feature 不足で失敗した。
- 起動後: `verifiedbootstate=green`, `flash.locked=1`,
  `vbmeta.device_state=locked`。
- Key Attestation 2.0.3: **Bootloader is locked**, certificate chain `T=TEE`,
  manufacturer OnePlus。TEE/KeyMaster まで locked に見えている。
- 物理 fastboot は `unlocked: yes` のまま。これは TEE attestation spoof で、
  物理再ロックではない。
- 現在の userdata は full hawi の bootstate で作成済み。boot.efi を別構成に
  変えると FBE が壊れるため、full hawi を維持する。
- 詳細: `docs/op16-gbl-bootstate-fbe.md`
### hawi Superfastboot: OEM unlock commands

- BDS was rebuilt from `gbl_root_hawi/submodules/uefi` with:
  `flashing get_unlock_ability` and `oem oem-unlock-toggle` registered.
- Tested in hawi Superfastboot on the unlocked OP16:
  - `fastboot flashing get_unlock_ability` -> `get_unlock_ability: 1`
  - `fastboot oem oem-unlock-toggle` -> OKAY
  - get_unlock_ability again -> 1 (FRP already enabled)
- qmcs images: unlock-test `A03E8A8D...`; first command test
  `FB2587D3...`. Old qmcs and FRP backed up under `bds-test-backup/`:
  qmcs `1EBF38EA...`, FRP `70E58739...`.
- `flashing unlock` handler added to hawi FastbootLib. It reads the
  DeviceInfo blob through `QCOM_VERIFIEDBOOT_PROTOCOL.VBRwDeviceState`
  (READ_CONFIG), checks the magic, and writes `is_unlocked=1` only when
  currently locked. Tested on the unlocked OP16:
  `fastboot flashing unlock` -> `FAILED (remote: 'Device already unlocked')`.
- qmcs test image: `A03E8A8D9AD3C11B17F889EF6A731A152EFADCA2E7A283D369728204DD9E21F4`.
  Android still boots with data intact; no format.
- Real locked-BL unlock remains untested; TEE acceptance is still unknown.
- hawi source for the unlock commands is pushed as branch
  `feat/fastboot-unlock-commands` (commit `fb63c56`), not merged to `main`.
  Files: `FastbootCmds.c`, `DeviceInfoBlob.h`.
- #127 root cause: V2514 used the V2562 engine (`6.12.58-android16-6-g09eda8c8505a-ab15950084-4k`). Kernel log shows `rb_erase / timerqueue_del` NULL deref and `kernel_panic`. Added a device gate so the V2562 profile resolves to `UNSUPPORTED` unless Build identity contains `V2562` (`07be199`). V2514 remains unsupported; no retry. #127 closed as not planned after the gate landed.
- #123: both `kunzite` kernel strings map to the generic CVE66118 entry; the engine is not for the Redmi Note 15 5G. Added a build-identity block so `kunzite` resolves to `UNSUPPORTED` before profile selection (`8b5f572`). Issue left open; no kunzite support promised.
- Locked-BL `flashing unlock` test plan:
  `docs/hawi-fastboot-unlock-testplan.md` (artifacts, stop conditions, no
  `flashing lock`).
- FinaSU OP12 runner committed: `libk61157.so` SHA-256
  `82C0C44010175608572981EB4CF9621D5BECBDD607D578FF40FC998F9A3AA2D3`,
  built with `IC_PROFILE_OP12_61157` and `PYB110_MANAGER_PKG` support
  (`4101eb6`).
- hawi mode1 port target: install the QCOM_VERIFIEDBOOT_PROTOCOL hook in
  `QcomModulePkg/Application/LinuxLoader/LinuxLoader.c` before
  `FastbootInitialize()` and before the default `boot.efi` `LoadImage`.
  READ_CONFIG clears is_unlocked/is_unlock_critical; WRITE_CONFIG and
  WRITE_RPMB_BOOT_INFO are swallowed. This is the same read-only overlay +
  write-swallow design as gbl-chainload mode1, and is preferred over the
  unsafe branch patch at stock ABL `0x1EE90`.
- Mode-1 hook implemented in `VbFakeLock.c`: BDS installs it after
  `SfbInitializeText()` and before the default `boot.efi` / fastboot.
  READ_CONFIG clears is_unlocked/is_unlock_critical; WRITE_CONFIG returns
  success without writing. Test qmcs:
  `qmcs-bds-mode1.img` SHA-256
  `4ED0A2F2F0A8A4CCEFC26434A45A7F67A503224B4C0C74D6690473C4C6A8DA3A`.
- PR #133 `feat(v2562): root the X300 Ultra on 17.1.7.6 with every manager`
  (neyako): checks `assemble-debug`, `rust-runners`, `apk-lib` all SUCCESS;
  mergeable. Adds the 17.1.7.6 V2562 profile, CVE-2026-99491 plant, FinaSU
  module and per-build symbol tables. Not merged; needs maintainer review.
  App diff: V2562 label -> CVE-2026-99491 and one new kernel map
  `6.12.58-android16-6-ga0924fec0959-ab16880834-4k`; it does not remove
  the V2562/kunzite gates. CI checks pass.
- #134 Redmi Note 14 Pro 5G (`note14pro`, supported profile): stage script
  creation fails before plant with `errno=13` (`create ksu_stage.sh failed`).
  Needs app versionCode, full clean-boot log and manager state; `needs-info`.
  Current source already falls back to `g_stage_inline` when the temp file
  cannot be created; the #134 log lacks the `using inline script` line,
  so that run was likely an older native library. Waiting for versionCode.
- #123 kunzite HyperOS 4: refused; new device support remains closed, no
  kunzite profile planned.
### Physical BL lock experiment: gate

- hawi boot path is `Stock UEFI -> patched UefiSecApp -> BDS -> boot.efi`.
  A physical `flashing lock` enables AVB verification of UefiSecApp; the
  patched image is not stock-signed, so BDS/Superfastboot cannot be assumed to
  run after a real lock.
- If stock UefiSecApp/qmcs/persist are restored before locking, the device can
  boot stock, but there is no hawi path left to issue `flashing unlock`.
- Therefore a physical lock cannot test hawi's `flashing unlock` unless a
  pre-lock exploit can load unsigned EFI while locked. That is a separate
  research problem.
- Prerequisites if it is ever attempted: full critical-partition raw backups,
  stock restore images, EDL/firehose access, data-wipe acceptance, and a spare
  device. Do not lock the current test unit without them.
### mode1 test result (2026-12-10)

- qmcs `4ED0A2F2...` with `VbFakeLock` installed. Android booted normally,
  `/data` intact, `verifiedbootstate=green`, `flash.locked=1`,
  `vbmeta.device_state=locked`.
- In stock FastBoot Mode: `getvar unlocked -> no`,
  `get_unlock_ability -> 1`; `fastboot flashing unlock` produced the real
  "By unlocking the bootloader..." warning screen with
  `DO NOT UNLOCK THE BOOTLOADER` selected.
- Cancelled with Power; no DeviceInfo write observed, data remained. The
  physical BL was not re-locked; mode1 is a read overlay + write swallow.
- Not tested: confirming UNLOCK (write swallow) and any wipe/RPMB side effect.
- UefiSecApp static audit: `uefisecapp.img` is a 192,512-byte AArch64
  ELF with no AVB footer, no PE certificate and no section headers;
  `uefi_a.img` is also ELF with no readable verification strings. No embedded
  signature, but external XBL/UEFI verification is still undetermined. Do not
  physical-lock the test unit yet.
- Lock-readiness prerequisite: keep a stock UefiSecApp on the inactive slot,
  verify the stock slot boots, and confirm the bootloader can fall back to it
  before any physical `flashing lock`. XBL contains generic Secure Boot /
  segment-hash strings but no readable `uefisecapp` verification path, so
  external UefiSecApp verification remains unproven.
- qc-hawi XDA-equivalent unlock design:
  `docs/op16-qc-hawi-unlock-flow.md` (UefiSecApp + qmcs + Superfastboot +
  keymaster RPMB patch; six gates, recovery/stop conditions).
- OP16 mode2-inspired unlock design:
  `docs/op16-mode2-inspired-unlock-design.md`. Cached stock ABL on qmcs for
  stock UnlockMenu; keymaster TA patch for actual RPMB unlock; no command
  continuity across fastboot servers.
- #123 third-party kunzite claim on HyperOS 4: noted, but policy unchanged.
  kunzite remains unsupported; gate stays; self-risk only.
- PR #133 remains MERGEABLE / CLEAN with all three checks SUCCESS; no merge
  performed.- #135 Xiaomi 18 Pro (Hongkong) closed as not planned per README policy.
- OP16 stock restore: critical partitions verified stock, then rebooted; unit is
  offline and waiting for boot/ADB. BL lock not executed.- oplusreserve1 backups differ: 20261120 SHA 8442DB4A..., 20261207 unit2
  24A7E0EF..., 112,893 differing bytes around 4.35 MB / 5.43 MB. Candidate
  DeepTest/unlock record region; need provenance (which dump was approved).
  No device write performed.- OTA unaffected-partition baselines (stock .301):
  uefi 3C5A5E3C..., android_esp B925EB10..., uefisecapp C751F54A...,
  keymaster ACFBE07B... . Current device hashes still need temp root;
  persist/frp/misc/oplusreserve1 are stateful and not hash-comparable.- Added `docs/op16-301-stock-restore-manifest.md` with OTA A/B hashes and
  the non-OTA qmcs/persist baselines.- gbl_root_hawi BLTools integration confirmed: `BLTools.inf` is in
  `AndroidToolsPkg.dsc`, `SuperFbText.c` has the "BL Tools" menu entry, and
  `bl_flasher.sh` installs `tools/BLTools.efi`. The write path is real; the
  remaining uncertainties are locked BDS execution and TEE write acceptance.- hawi unlocked test: 2号機 (SM8975, slot b) boots BDS; Android Tools >
  BL Tools reads `Unlock:on Crit:on`. No write performed. Next gate is the
  physically relocked run, then `Unlock Device` write.## Rules

- Tester-facing comments: request/result only. Put technical analysis in docs/workqueue, not in the Issue.\n- When new evidence changes the ask, update the existing comment or state what changed; never append a contradictory conclusion.\n- Before replying to a device/kernel issue, complete the trace in
  `docs/profile-triage.md` (kernel -> enum -> gate -> runtime result).
- Verify profile identity (kernel string, Image SHA-256 and derived offsets/sites/symbols), not model name or region. Region/model aliases with the same verified image may share a profile; different builds need their own boot image check.
- Do not rely on a requester-provided link alone: resolve the exact OTA/boot image from an independent official or mirror source and verify its hash and kernel string before use.
- Stable requires 3/3 separate clean boots, one One-click per boot, no reboot,
  no post-run crash.
- Test builds are experimental pre-release APK assets and Actions artifacts, never stable Releases. Never mark them Latest.
- Reply to Issues with the required information only.
- If the current engine has no realistic path to stable support, close the request as not planned (cannot support) with the reason; reopen only for a new primitive or changed firmware.
- Close a request when there is no response for 48 hours; reopen only with the requested data.
- New device/kernel support requests are closed immediately. No new profiles beyond the already-registered issues; future kernel updates are limited to OnePlus 12, OnePlus 13, OnePlus 15, OnePlus 16, and Find X9 Ultra. Requests sent via Telegram are ignored and deleted.































































































