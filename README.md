# RM12 Root

RM12 Root is a one-tap temporary root app for the REDMAGIC 12 Pro. It roots the phone without unlocking the bootloader, the root goes away when the phone restarts, and the app can root it again by itself after each restart.

It is a simplified fork of [Shark-en](https://github.com/kpgc10kai/Shark-en) by [kpgc10kai](https://github.com/kpgc10kai) and its contributors. All of the actual root work is theirs; this fork only makes it easier to use on one phone.

## Screenshots

<p>
  <img src="docs/screenshots/rm12-1-start.png" width="19%" alt="Start screen">
  <img src="docs/screenshots/rm12-2-helper.png" width="19%" alt="Helper switch question">
  <img src="docs/screenshots/rm12-3-running.png" width="19%" alt="Root running">
  <img src="docs/screenshots/rm12-4-door.png" width="19%" alt="Keep the door open question">
  <img src="docs/screenshots/rm12-5-rooted.png" width="19%" alt="Rooted">
</p>
<p>
  <img src="docs/screenshots/rm12-6-fan-lights.png" width="19%" alt="Fan & lights page">
</p>

## Supported phone

Only this exact phone and system version. Anything else will not work.

| | |
|---|---|
| Phone | REDMAGIC 12 Pro (NX819J) |
| System | RedMagicOS 12.0.11_GB, Android 17 |
| Kernel | `6.18.21-android17-5-gedb80646c73d-ab16663371-4k` |
| Security patch | 2026-10-01 |

## Read this first

- **The root is temporary.** It lives in memory only. Restart the phone and it is gone (the app can bring it back, see below).
- **Do not update the phone.** A system update closes the hole this app uses, and there is no way back. The app has a "Block system updates" switch for this.
- **Blocking updates also blocks security fixes.** That is the trade you make for root.
- **Rooting can restart the phone.** Rarely (seen twice in about 25 runs) the phone restarts itself in the middle of rooting. Nothing is lost; unlock it and tap again.
- **Use at your own risk.** No warranty. Tested on one phone.

## How to use

1. Turn on Developer options (Settings > About phone > tap Build number seven times).
2. Install the APK from [Releases](https://github.com/The412Banner/RM12Root/releases) and open it.
3. Tap **One-click root**. The first time, the app asks you to switch on its helper once. After that the helper turns on Wireless debugging, pairs, installs the bundled KernelSU and roots the phone. It takes about half a minute.
   - If the helper is greyed out ("Controlled by Restricted Setting"), Android is blocking it because the app was downloaded. Tap it once and OK, then go to Settings > Apps > RM12 Root, tap the three dots (top right) > **Allow restricted settings**, confirm, and tap One-click root again.
4. When asked, say yes to **keeping the door open** if you want the phone rooted again after every restart without doing anything. It is safe to say yes: the door only lets in this app (see "Is the door safe?" below). With the door open you do not need Wireless debugging any more: you can switch it off, and every future root after a restart goes through the door.

## What this fork adds

- One-tap first-time setup: a helper (an accessibility service, used only on the Settings screens during setup) presses the Wireless debugging and pairing buttons for you.
- KernelSU v3.3.1 is included and installed for you.
- "The door": a fixed adb port (5555) so the app can reach the phone after a restart without Wireless debugging or Wi-Fi.
- Auto root after restart: once the screen is unlocked, the phone roots itself in about 15 seconds.
- "Block system updates" switch: turns off the REDMAGIC updater apps (`com.zte.zdm`, `com.zte.zdmdaemon`) and stops the update service, until you switch it back.
- A plain step list that shows what is happening, a history of past runs, and no upstream update check.
- "Fan & lights" page (needs root, see below).

## Fan & lights

Open it from the main screen. It needs the phone to be rooted.

- **Fan**: on or off. With the fan off, the fan light and battery light can stay on. If the phone's case reaches 45 °C, the fan turns itself back on until the case is down to 40 °C.
- **Fan speed**: the real speed of the fan, measured by the phone, updated every 2 seconds.
- **Speed**: Auto (REDMAGIC decides, as normal) or one of the fan's 5 steps, about 5,000 / 9,800 / 14,000 / 17,900 / 21,500 rpm.
- **Custom speed**: any speed from 20 % to 100 % in 5 % steps (about 4,500 to 21,300 rpm). If a custom speed makes the fan driver stop the fan, the app moves to the nearest step by itself.
- **Fan light** and **Battery light**: on or off, effect and colour each. These use REDMAGIC's own light settings, so they stay in step with the Light Strip settings page.

Your fan choice is set again by itself after each restart, once the app has rooted the phone. Choose Auto to give the fan back to REDMAGIC.

While the app keeps the fan light on with the fan off, REDMAGIC shows its fan icon in the status bar (the light only works while REDMAGIC's own fan switch is on, and the icon follows that switch). Choosing Auto puts the switch, and the icon, back the way REDMAGIC wants it.

**Wireless debugging is only needed once.** The first setup uses it to get in. After the door is open, the app reaches the phone through the door alone, so you can switch Wireless debugging off and it will still root after every restart, even with Wi-Fi off. You only need Wireless debugging again if you close the door and want to set it up again after a restart.

**Is the door safe?** Yes, for normal use. The door is locked: the phone only lets in devices holding a key you have approved, and the only key added by this app is the app's own, which never leaves the phone. Anything else that knocks is refused, or makes the phone show its usual "Allow debugging?" question, which you can simply decline. This is the same lock Android uses for Wireless debugging.

Two honest notes: the door can be reached from the Wi-Fi network the phone is on (not from the internet through a normal home router), so never tap Allow on a debugging question you did not expect; and if you want it fully closed, for example on public Wi-Fi, switch "Keep the door open" off in the app at any time.

## Credits

RM12 Root is built from other people's work. Thank you to:

- [Shark-en](https://github.com/kpgc10kai/Shark-en) by [kpgc10kai](https://github.com/kpgc10kai) and contributors (GPL-3.0): the root tool this app is a fork of, including the ready-made support for this phone's kernel. Shark-en is the English fork of Shark by [Yunnijian](https://github.com/Yunnijian).
- [KernelSU](https://github.com/tiann/KernelSU) by [tiann](https://github.com/tiann) (weishu) and contributors (GPL-3.0): the root manager, included unmodified (v3.3.1).
- [CVE-2026-98260 OnePlus 16 root kit](https://github.com/AzirX1337/CVE-2026-98260-OnePlus16-PYB110-Jailbreak) by [AzirX1337](https://github.com/AzirX1337) (MIT): the original temporary-root work Shark-en builds on.
- [YuKongA/CVE-2026-98260](https://github.com/YuKongA/CVE-2026-98260) by [YuKongA](https://github.com/YuKongA) and woshigenm (MIT): reference work used by Shark-en.
- [Stellar](https://github.com/roro2239/Stellar) by [roro2239](https://github.com/roro2239) (MPL-2.0): the Wireless debugging pairing and connection code.
- [Shizuku API](https://github.com/RikkaApps/Shizuku-API) by [RikkaApps](https://github.com/RikkaApps), [susfs4ksu for LKM](https://github.com/inforcqb/susfs4ksu-for-lkm) by [inforcqb](https://github.com/inforcqb), [Hybrid Mount](https://github.com/Hybrid-Mount/meta-hybrid_mount), [SukiSU Ultra](https://github.com/SukiSU-Nova/SukiSU-Nova), [COUI-Kit](https://github.com/ItosEO/COUI-Kit) by [ItosEO](https://github.com/ItosEO) and [AboutLibraries](https://github.com/mikepenz/AboutLibraries) by [mikepenz](https://github.com/mikepenz): parts carried over from Shark-en.

The full list with licences is in [NOTICE](NOTICE). This project is GPL-3.0 like Shark-en (see [LICENSE](LICENSE)); the source of every change is in this repository.

For the original project and its full documentation, see [Shark-en](https://github.com/kpgc10kai/Shark-en).
