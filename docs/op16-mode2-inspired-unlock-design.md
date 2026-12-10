# OP16 BL Unlock design (mode2-inspired, qc-hawi)

Date: 2026-12-10
Status: design only. Nothing written to the test unit.
Scope: physically locked PYB110, qc-hawi path, no EDL.

## 1. What mode2 actually is

`gbl-chainload` mode2 is a **payload + hook** design:

```text
efisp
  GBLP1 payload
    cached ABL
    manifest (fakelock_hook / profile_spoof)
    mode2 profile (GM2P, 120 bytes)

ABL
  GBL loader
    -> load payload
    -> install Qseecom / VerifiedBoot hooks
    -> chainload cached ABL
```

`mode2 profile` rewrites KeyMaster commands:

```text
SET_ROT
SET_BOOT_STATE
SET_VBH
SPSS
```

It presents **locked/green to TEE**. It does **not** write RPMB and is not an
unlock by itself.

The cached ABL remains the fastboot server. That is why the stock
`UnlockMenu` can appear: the command is handled by the stock ABL code, not by
a separate GBL fastboot UI.

## 2. OP16 mapping

OP16 has no efisp partition and no GBL loader. The equivalent delivery is:

```text
XBL / UEFI
  -> TZ loads patched UefiSecApp
  -> BootNext -> qmcs
  -> BootMenu.efi
  -> cached stock ABL / Superfastboot
```

Replace the GBLP1 container with qmcs files:

```text
qmcs/EFI/Boot/BootMenu.efi
qmcs/efisp/MemPatchDrv.efi
qmcs/abl/stock-abl.efi          cached stock .301 LinuxLoader
qmcs/payload/keymaster-301-permanent-critical.img
qmcs/payload/keymaster-stock.img
qmcs/payload/mode2-profile.bin  optional GM2P
```

## 3. Two separate goals

```text
A. User-facing stock unlock confirmation
   -> cached stock ABL must be the fastboot server

B. Actual RPMB unlock
   -> patched Keymaster TA
```

Do not conflate them. `flashing unlock` in a custom FastbootLib writes
DeviceInfo only; it does not update RPMB.

## 4. Flow A: stock ABL warning

```text
[device]
1. temp root
2. backup keymaster_a (10 MB), qmcs, uefisecapp_a
3. compose qmcs with BootMenu, MemPatchDrv, cached stock ABL
4. write qmcs first, then patched uefisecapp
5. reboot
6. BootMenu -> "Exit to stock ABL"
7. BootMenu stops its USB and chainloads cached stock ABL
8. stock ABL starts its own fastboot / UnlockMenu
```

```text
[PC]
9. fastboot devices
10. fastboot flashing unlock
11. stock ABL shows DO NOT UNLOCK / UNLOCK
12. user selects with Volume, confirms with Power
```

This is the only way to show the **stock** warning. The command is not
transferred from Superfastboot; the stock ABL fastboot server handles it
from the start. The host may need to reconnect.

Limits:

```text
- DeepTest may block stock ABL fastboot
- if stock ABL cannot be reached while locked, Flow A is unavailable
- no command continuity from Superfastboot
```

## 5. Flow B: actual RPMB unlock

```text
[device]
1. temp root
2. backup keymaster_a
3. write temporary keymaster
4. reboot
5. confirm Android boot / TZ fail-open
6. write permanent/critical keymaster
7. reboot
```

Or via qc-hawi Superfastboot:

```text
fastboot flash keymaster_a keymaster-301-permanent-critical.img
```

Result:

```text
RPMB[0xD]=1
RPMB[0xE]=1
```

This is the actual persistent bootloader state change. It does not perform the
stock wipe/record flow; data/FBE must be handled separately.

## 6. Command surface

```text
oem oem-unlock-toggle      FRP allowed bit
flashing get_unlock_ability
flashing unlock            only meaningful when stock ABL handles it
flash keymaster_a          actual RPMB unlock payload
reboot
```

`flashing unlock` in Superfastboot must not silently write DeviceInfo and
claim success. It should either:

```text
- refuse with "use stock ABL for unlock confirmation", or
- stop USB and chainload stock ABL, requiring a host re-send
```

## 7. Mode2 profile: optional

Use mode2 only if the goal is:

```text
post-unlock TEE attestation says locked/green
```

It is not required for RPMB unlock. If used, the GM2P profile must be loaded
before the cached ABL and must not rewrite `FBE_SET_SEED`.

## 8. Gates

```text
Gate 1  patched UefiSecApp loads while physically locked
Gate 2  BootMenu reaches cached stock ABL / Superfastboot
Gate 3  stock ABL fastboot reachable (Flow A)
Gate 4  stock UnlockMenu accepts Volume/Power
Gate 5  keymaster_a flash succeeds
Gate 6  TZ loads patched Keymaster
Gate 7  RPMB writes is_unlocked/critical
Gate 8  reboot keeps unlocked
Gate 9  unsigned boot flash / boot succeeds
Gate 10 FBE/data state documented
```

Gate 1 is still the largest unknown.

## 9. Verification

```text
1. getvar unlocked -> yes from a build without fake-lock overlay
2. remove qmcs/UefiSecApp hooks -> stock state still unlocked
3. reboot -> still unlocked
4. unsigned boot flash -> boot
5. stock ABL or real Superfastboot state
6. FBE/data explanation
```

## 10. Recovery

```text
- stock keymaster image in qmcs
- stock qmcs / uefisecapp backups
- BootMenu / Superfastboot reachable for restore
- no EDL: a broken keymaster or UefiSecApp can strand the unit
- permanent RPMB write is not undone by restoring the keymaster partition
```

## 11. Non-goals

```text
- no flashing lock
- no EDL
- no claim that DeviceInfo-only flashing unlock equals a real unlock
- no command continuity across Superfastboot -> stock ABL
```
