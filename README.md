# Poweramp Mode JM21

A quick settings tile for the FiiO JM21 that replaces FiiO's Pure Music mode: it opens **Poweramp** instead of FiiO Music and actually turns things off to save battery.

## Why

The JM21's Pure Music mode hardcodes `com.fiio.music` as the player, so it cannot be changed. It also does not turn off Google services; it only closes recent apps.

## What it does

When the tile is turned **on**:

- Google Play services, Google Services Framework and the Play Store are disabled (`pm disable-user`)
- Wi-Fi turns off, Bluetooth stays on (for Bluetooth headphones)
- Doze (Android's deep sleep) is turned on; FiiO ships with it disabled. Poweramp is added to the Doze whitelist so playback never stops
- Screen-off wake gestures (double tap, tilt and touch to wake) are turned off
- Background apps and FiiO Music are stopped (except Poweramp and Shizuku)
- Poweramp opens

When the tile is turned **off**, Google services, Wi-Fi and the wake gestures come back and Doze is disabled again.

The tile reads its state from whether Google Play services is disabled; it keeps no state of its own.

## Requirements

- Android 13+ (tested on the JM21)
- [Shizuku](https://github.com/RikkaApps/Shizuku) (no root needed)
- Poweramp

## Install

Download the APK from [Releases](https://github.com/egehankara/poweramp-mode-jm21/releases/latest), then:

```sh
adb install poweramp-mode-jm21-1.0.0.apk
adb shell cmd statusbar add-tile dev.egehan.powerampmode/.ModTile
```

Or build it yourself:

```sh
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

A build of your own is signed with a different key, so uninstall the release APK before installing it (and the other way round).

To start Shizuku from a computer:

```sh
adb shell "$(adb shell pm path moe.shizuku.privileged.api | sed 's/package://;s/base.apk//' | tr -d '\r')lib/arm64/libshizuku.so"
```

The tile is called **Poweramp Mode** (**Poweramp Modu** on a Turkish device).

If Shizuku is not running or has not given permission yet, tapping the tile opens the Shizuku app instead. Start Shizuku or allow the permission there, then tap the tile again. After you update the app, Shizuku may ask for permission once more.

If a command fails, the error is shown under the tile name.

## Uninstall

**Turn the mode off first**, then uninstall. Otherwise Google services, Wi-Fi and the wake gestures stay off:

```sh
adb uninstall dev.egehan.powerampmode
```

The tile goes away with the app. If you already uninstalled it with the mode on, turn everything back on by hand:

```sh
adb shell 'for p in com.google.android.gms com.google.android.gsf com.android.vending; do pm enable $p; done
for k in "secure double_tap_to_wake" "secure wake_gesture_enabled" "global ambient_tilt_to_wake" "global ambient_touch_to_wake"; do settings put $k 1; done
dumpsys deviceidle disable all; svc wifi enable'
```

Poweramp stays on the Doze whitelist, which is harmless. To remove it: `adb shell dumpsys deviceidle whitelist -com.maxmpz.audioplayer`.

## Known limits

- Shizuku stops when the device reboots and has to be started again (from a computer or with wireless debugging).
- Doze set by the tile is lost on reboot; turn the mode off and on again after starting Shizuku.
- Turning the mode off sets the wake gestures to on (the JM21 default), not to their earlier values.
- Commands run through Shizuku's private `newProcess` method via reflection. This works with Shizuku 13.x; if it breaks, switch to a `UserService`.
- While the mode is on, apps that need Google services (Play Store, sign-in in some music apps) may not work.

## License

MIT
