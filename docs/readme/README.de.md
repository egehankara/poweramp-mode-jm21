<h1 align="center">Poweramp Mode JM21</h1>

<p align="center">
  <b>Der Pure-Music-Modus, mit Poweramp.</b><br>
  Eine Schnelleinstellungs-Kachel für den FiiO JM21: Sie öffnet Poweramp statt FiiO Music und schaltet ab, was beim Hören den Akku leert.
</p>

<p align="center">
  <a href="../../README.md">English</a> · <a href="README.tr.md">Türkçe</a> · <a href="README.ru.md">Русский</a> · <a href="README.pl.md">Polski</a> · <b>Deutsch</b> · <a href="README.fr.md">Français</a> · <a href="README.es.md">Español</a> · <a href="README.pt-br.md">Português (Brasil)</a> · <a href="README.ja.md">日本語</a> · <a href="README.ko.md">한국어</a> · <a href="README.zh.md">简体中文</a>
</p>

<p align="center">
  <a href="https://github.com/egehankara/poweramp-mode-jm21/releases/latest"><img src="https://img.shields.io/github/v/release/egehankara/poweramp-mode-jm21?label=download&color=e0457b" alt="Neueste Version herunterladen"></a>
  <a href="../../LICENSE"><img src="https://img.shields.io/badge/lizenz-MIT-555" alt="Lizenz: MIT"></a>
  <img src="https://img.shields.io/badge/Android-13%2B-3ddc84" alt="Für Android 13 und neuer">
</p>

<p align="center">
  <img src="../tile.png" alt="Die eingeschaltete Kachel Poweramp Mode in den Schnelleinstellungen des JM21, daneben die Internet-Kachel, die zeigt, dass WLAN aus ist" width="500">
</p>

## Was sie macht

Der Pure-Music-Modus des JM21 öffnet immer FiiO Music und lässt die Google-Dienste laufen. Tippe stattdessen auf die Kachel:

- ▶️ **Poweramp öffnet sich.** FiiO Music und andere Hintergrund-Apps werden beendet.
- 🔕 **Google-Dienste werden deaktiviert:** Google Play-Dienste, Services Framework und Play Store.
- 📶 **WLAN geht aus, Bluetooth bleibt an** für deine Kopfhörer.
- 🌙 **Doze (Androids Tiefschlaf) wird eingeschaltet.** FiiO liefert das Gerät mit ausgeschaltetem Doze aus. Poweramp ist davon ausgenommen, die Wiedergabe stoppt also nie.
- 👆 **Aufweckgesten werden ausgeschaltet** (Doppeltippen, Anheben und Berühren zum Aufwecken).

Tippe noch einmal, und alles ist wieder da.

> [!WARNING]
> **Schalte den Modus aus, bevor du die App deinstallierst.** Android gibt einer App beim Entfernen keine Chance, ihre Änderungen rückgängig zu machen. Falls du das schon getan hast, siehe den Abschnitt „Deinstallieren“ unten.

## Installation

Du brauchst [Poweramp](https://powerampapp.com) und [Shizuku](https://shizuku.rikka.app) (kein Root nötig).

1. Lade auf dem JM21 **`poweramp-mode-jm21-1.0.0.apk`** aus der [neuesten Version](https://github.com/egehankara/poweramp-mode-jm21/releases/latest) herunter, tippe darauf und erlaube die Installation unbekannter Apps.
2. Zieh die Schnelleinstellungen herunter, tippe auf den ✏️ Stift und zieh **Poweramp Mode** ins Feld.
3. Starte Shizuku (siehe unten).
4. Tippe auf die Kachel. Beim ersten Mal fragt Shizuku nach der Berechtigung: Wähle **Allow all the time** und tippe dann erneut auf die Kachel.

**Shizuku starten:** Es stoppt bei jedem Neustart. Ohne Computer nutzt du die Option *Über kabelloses Debugging starten* (braucht WLAN, siehe die [Shizuku-Anleitung](https://shizuku.rikka.app/guide/setup/)). Vom Computer aus schaltest du USB-Debugging in den Entwickleroptionen ein und führst aus:

```sh
adb shell "$(adb shell pm path moe.shizuku.privileged.api | sed 's/package://;s/base.apk//' | tr -d '\r')lib/arm64/libshizuku.so"
```

Läuft Shizuku nicht oder fehlt die Berechtigung, öffnet die Kachel stattdessen die Shizuku-App. Schlägt ein Befehl fehl, steht der Fehler unter dem Namen der Kachel.

<details>
<summary><b>Installation vom Computer</b></summary>

<br>

```sh
adb install poweramp-mode-jm21-1.0.0.apk
adb shell cmd statusbar add-tile dev.egehan.powerampmode/.ModTile
```

</details>

## Deinstallieren

1. **Schalte den Modus aus.**
2. Einstellungen → Apps → Poweramp Mode JM21 → Deinstallieren (oder `adb uninstall dev.egehan.powerampmode`). Die Kachel verschwindet mit der App.

**Bei eingeschaltetem Modus deinstalliert?**

- **Google-Dienste:** Einstellungen → Apps → System-Apps anzeigen → Google Play-Dienste, Google Services Framework und Google Play Store → Aktivieren.
- **WLAN:** in den Schnelleinstellungen einschalten.
- **Doze:** nach einem Neustart wieder normal.
- **Aufweckgesten:** Der JM21 hat dafür kein Menü, schalte sie also vom Computer aus ein:

```sh
adb shell 'for p in com.google.android.gms com.google.android.gsf com.android.vending; do pm enable $p; done
for k in "secure double_tap_to_wake" "secure wake_gesture_enabled" "global ambient_tilt_to_wake" "global ambient_touch_to_wake"; do settings put $k 1; done
dumpsys deviceidle disable all; svc wifi enable'
```

Poweramp bleibt auf der Doze-Ausnahmeliste, das ist harmlos. Zum Entfernen: `adb shell dumpsys deviceidle whitelist -com.maxmpz.audioplayer`.

## Bekannte Grenzen

- Starte nach einem Neustart Shizuku erneut und schalte den Modus einmal aus und wieder ein: Der Neustart setzt Doze zurück.
- Das Ausschalten des Modus setzt die Aufweckgesten auf an (Standard des JM21), nicht auf ihre früheren Werte.
- Solange der Modus an ist, funktionieren Apps, die Google-Dienste brauchen (Play Store, Anmeldung in manchen Musik-Apps), eventuell nicht.
- Gemacht und getestet auf dem JM21 (Android 13, Firmware 1.1.4).

## Feedback

Einen Fehler gefunden oder eine Idee? [Öffne ein Issue](https://github.com/egehankara/poweramp-mode-jm21/issues/new). Wenn die Kachel deinen Akku schont, hilft ein ⭐.

<details>
<summary><b>Aus dem Quellcode bauen</b></summary>

<br>

Benötigt JDK 17 und das Android SDK.

```sh
git clone https://github.com/egehankara/poweramp-mode-jm21.git
cd poweramp-mode-jm21
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Ein eigener Build ist mit einem anderen Schlüssel signiert, deinstalliere also vorher die Release-APK (und umgekehrt).

Die Kachel liest ihren Zustand daraus, ob die Google Play-Dienste deaktiviert sind, und speichert keinen eigenen Zustand. Befehle laufen per Reflection über Shizukus private Methode `newProcess`; das funktioniert mit Shizuku 13.x.

</details>

## Lizenz

[MIT](../../LICENSE)

<sub>Poweramp und FiiO sind Marken ihrer jeweiligen Inhaber. Dieses Projekt steht mit keinem von beiden in Verbindung.</sub>
