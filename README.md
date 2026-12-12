<h1 align="center">Poweramp Mode JM21</h1>

<p align="center">
  <b>Pure Music mode, with Poweramp.</b><br>
  A quick settings tile for the FiiO JM21: it opens Poweramp instead of FiiO Music and turns off what drains the battery while you listen.
</p>

<p align="center">
  <b>English</b> · <a href="docs/readme/README.tr.md">Türkçe</a> · <a href="docs/readme/README.ru.md">Русский</a> · <a href="docs/readme/README.pl.md">Polski</a> · <a href="docs/readme/README.de.md">Deutsch</a> · <a href="docs/readme/README.fr.md">Français</a> · <a href="docs/readme/README.es.md">Español</a> · <a href="docs/readme/README.pt-br.md">Português (Brasil)</a> · <a href="docs/readme/README.ja.md">日本語</a> · <a href="docs/readme/README.ko.md">한국어</a> · <a href="docs/readme/README.zh.md">简体中文</a>
</p>

<p align="center">
  <a href="https://github.com/egehankara/poweramp-mode-jm21/releases/latest"><img src="https://img.shields.io/github/v/release/egehankara/poweramp-mode-jm21?label=download&color=e0457b" alt="Download the latest release"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-MIT-555" alt="License: MIT"></a>
  <img src="https://img.shields.io/badge/Android-13%2B-3ddc84" alt="For Android 13 and later">
</p>

<p align="center">
  <img src="docs/tile.png" alt="The Poweramp Mode tile turned on in the JM21's quick settings, next to the Internet tile showing that Wi-Fi is off" width="500">
</p>

## What it does

The JM21's Pure Music mode always opens FiiO Music, and it leaves Google services running. Tap the tile instead:

- ▶️ **Poweramp opens.** FiiO Music and other background apps are stopped.
- 🔕 **Google services are disabled:** Play services, Services Framework and the Play Store.
- 📶 **Wi-Fi turns off, Bluetooth stays on** for your headphones.
- 🌙 **Doze (Android's deep sleep) turns on.** FiiO ships with it off. Poweramp is kept out of it, so playback never stops.
- 👆 **Wake gestures turn off** (double tap, tilt and touch to wake).

Tap again and everything comes back.

> [!WARNING]
> **Turn the mode off before you uninstall the app.** Android gives an app no chance to undo its changes when it is removed. See [Uninstall](#uninstall) if you already did.

## Install

You need [Poweramp](https://powerampapp.com) and [Shizuku](https://shizuku.rikka.app) (no root needed).

1. Download **`poweramp-mode-jm21-1.0.0.apk`** from the [latest release](https://github.com/egehankara/poweramp-mode-jm21/releases/latest) on the JM21, tap it and allow installing unknown apps.
2. Pull down quick settings, tap the ✏️ pencil and drag **Poweramp Mode** into the panel.
3. Start Shizuku (see below).
4. Tap the tile. Shizuku asks for permission the first time: choose **Allow all the time**, then tap the tile again.

**Starting Shizuku:** it stops on every reboot. Without a computer, use its *Start via Wireless debugging* option (needs Wi-Fi, see the [Shizuku guide](https://shizuku.rikka.app/guide/setup/)). From a computer, turn on USB debugging in Developer options and run:

```sh
adb shell "$(adb shell pm path moe.shizuku.privileged.api | sed 's/package://;s/base.apk//' | tr -d '\r')lib/arm64/libshizuku.so"
```

If Shizuku is not running or has no permission, the tile opens the Shizuku app instead. If a command fails, the error is shown under the tile's name.

<details>
<summary><b>Install from a computer</b></summary>

<br>

```sh
adb install poweramp-mode-jm21-1.0.0.apk
adb shell cmd statusbar add-tile dev.egehan.powerampmode/.ModTile
```

</details>

## Uninstall

1. **Turn the mode off.**
2. Settings → Apps → Poweramp Mode JM21 → Uninstall (or `adb uninstall dev.egehan.powerampmode`). The tile goes away with the app.

**Uninstalled it with the mode on?**

- **Google services:** Settings → Apps → show system apps → Google Play services, Google Services Framework and Google Play Store → Enable.
- **Wi-Fi:** turn it on in quick settings.
- **Doze:** back to normal after a reboot.
- **Wake gestures:** the JM21 has no menu for these, so turn them on from a computer:

```sh
adb shell 'for p in com.google.android.gms com.google.android.gsf com.android.vending; do pm enable $p; done
for k in "secure double_tap_to_wake" "secure wake_gesture_enabled" "global ambient_tilt_to_wake" "global ambient_touch_to_wake"; do settings put $k 1; done
dumpsys deviceidle disable all; svc wifi enable'
```

Poweramp stays on the Doze whitelist, which is harmless. To remove it: `adb shell dumpsys deviceidle whitelist -com.maxmpz.audioplayer`.

## Known limits

- After a reboot, start Shizuku again, then turn the mode off and on once: Doze is reset by the reboot.
- Turning the mode off sets the wake gestures to on (the JM21 default), not to their earlier values.
- While the mode is on, apps that need Google services (the Play Store, sign-in in some music apps) may not work.
- Made and tested on the JM21 (Android 13, firmware 1.1.4).

## Feedback

Found a bug or have an idea? [Open an issue](https://github.com/egehankara/poweramp-mode-jm21/issues/new). If the tile saves your battery, a ⭐ helps.

<details>
<summary><b>Build from source</b></summary>

<br>

Requires JDK 17 and the Android SDK.

```sh
git clone https://github.com/egehankara/poweramp-mode-jm21.git
cd poweramp-mode-jm21
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

A build of your own is signed with a different key, so uninstall the release APK before installing it (and the other way round).

The tile reads its state from whether Google Play services is disabled; it keeps no state of its own. Commands run through Shizuku's private `newProcess` method via reflection, which works with Shizuku 13.x.

</details>

## License

[MIT](LICENSE)

<sub>Poweramp and FiiO are trademarks of their owners. This project is not affiliated with either.</sub>
