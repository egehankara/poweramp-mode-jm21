<h1 align="center">Poweramp Mode JM21</h1>

<p align="center">
  <b>Tryb Pure Music, ale z Poweramp.</b><br>
  Kafelek szybkich ustawień dla FiiO JM21: otwiera Poweramp zamiast FiiO Music i wyłącza to, co zużywa baterię, gdy słuchasz muzyki.
</p>

<p align="center">
  <a href="../../README.md">English</a> · <a href="README.tr.md">Türkçe</a> · <a href="README.ru.md">Русский</a> · <b>Polski</b> · <a href="README.de.md">Deutsch</a> · <a href="README.fr.md">Français</a> · <a href="README.es.md">Español</a> · <a href="README.pt-br.md">Português (Brasil)</a> · <a href="README.ja.md">日本語</a> · <a href="README.ko.md">한국어</a> · <a href="README.zh.md">简体中文</a>
</p>

<p align="center">
  <a href="https://github.com/egehankara/poweramp-mode-jm21/releases/latest"><img src="https://img.shields.io/github/v/release/egehankara/poweramp-mode-jm21?label=pobierz&color=e0457b" alt="Pobierz najnowsze wydanie"></a>
  <a href="../../LICENSE"><img src="https://img.shields.io/badge/licencja-MIT-555" alt="Licencja: MIT"></a>
  <img src="https://img.shields.io/badge/Android-13%2B-3ddc84" alt="Dla Androida 13 i nowszych">
</p>

<p align="center">
  <img src="../tile.png" alt="Włączony kafelek Poweramp Mode w szybkich ustawieniach JM21, obok kafelek Internet pokazujący, że Wi-Fi jest wyłączone" width="500">
</p>

## Co robi

Tryb Pure Music w JM21 zawsze otwiera FiiO Music i zostawia usługi Google włączone. Zamiast tego dotknij kafelka:

- ▶️ **Otwiera się Poweramp.** FiiO Music i inne aplikacje w tle zostają zatrzymane.
- 🔕 **Usługi Google zostają wyłączone:** Usługi Google Play, Services Framework i Sklep Play.
- 📶 **Wi-Fi się wyłącza, Bluetooth zostaje włączony** dla twoich słuchawek.
- 🌙 **Włącza się Doze (głęboki sen Androida).** FiiO dostarcza urządzenie z wyłączonym Doze. Poweramp jest z niego wyłączony, więc odtwarzanie nigdy się nie zatrzymuje.
- 👆 **Gesty wybudzania się wyłączają** (podwójne dotknięcie, przechylenie i dotknięcie, by wybudzić).

Dotknij ponownie, a wszystko wróci.

> [!WARNING]
> **Wyłącz tryb przed odinstalowaniem aplikacji.** Android nie daje aplikacji szansy cofnąć zmian przy usuwaniu. Jeśli już ją usunąłeś, zobacz sekcję „Odinstalowanie” poniżej.

## Instalacja

Potrzebujesz [Poweramp](https://powerampapp.com) i [Shizuku](https://shizuku.rikka.app) (bez roota).

1. Na JM21 pobierz **`poweramp-mode-jm21-1.0.0.apk`** z [najnowszego wydania](https://github.com/egehankara/poweramp-mode-jm21/releases/latest), dotknij pliku i zezwól na instalowanie nieznanych aplikacji.
2. Rozwiń szybkie ustawienia, dotknij ✏️ ołówka i przeciągnij **Poweramp Mode** na panel.
3. Uruchom Shizuku (zobacz niżej).
4. Dotknij kafelka. Za pierwszym razem Shizuku poprosi o uprawnienie: wybierz **Allow all the time**, a potem dotknij kafelka jeszcze raz.

**Uruchamianie Shizuku:** zatrzymuje się przy każdym restarcie. Bez komputera użyj opcji *Uruchom przez debugowanie bezprzewodowe* (wymaga Wi-Fi, zobacz [poradnik Shizuku](https://shizuku.rikka.app/guide/setup/)). Z komputera włącz debugowanie USB w opcjach programisty i uruchom:

```sh
adb shell "$(adb shell pm path moe.shizuku.privileged.api | sed 's/package://;s/base.apk//' | tr -d '\r')lib/arm64/libshizuku.so"
```

Jeśli Shizuku nie działa albo kafelek nie ma uprawnienia, kafelek otwiera aplikację Shizuku. Jeśli polecenie się nie powiedzie, błąd pojawi się pod nazwą kafelka.

<details>
<summary><b>Instalacja z komputera</b></summary>

<br>

```sh
adb install poweramp-mode-jm21-1.0.0.apk
adb shell cmd statusbar add-tile dev.egehan.powerampmode/.ModTile
```

</details>

## Odinstalowanie

1. **Wyłącz tryb.**
2. Ustawienia → Aplikacje → Poweramp Mode JM21 → Odinstaluj (albo `adb uninstall dev.egehan.powerampmode`). Kafelek znika razem z aplikacją.

**Odinstalowałeś przy włączonym trybie?**

- **Usługi Google:** Ustawienia → Aplikacje → pokaż aplikacje systemowe → Usługi Google Play, Google Services Framework i Sklep Google Play → Włącz.
- **Wi-Fi:** włącz w szybkich ustawieniach.
- **Doze:** wraca do normy po restarcie.
- **Gesty wybudzania:** JM21 nie ma dla nich menu, więc włącz je z komputera:

```sh
adb shell 'for p in com.google.android.gms com.google.android.gsf com.android.vending; do pm enable $p; done
for k in "secure double_tap_to_wake" "secure wake_gesture_enabled" "global ambient_tilt_to_wake" "global ambient_touch_to_wake"; do settings put $k 1; done
dumpsys deviceidle disable all; svc wifi enable'
```

Poweramp zostaje na białej liście Doze, co jest nieszkodliwe. Aby go usunąć: `adb shell dumpsys deviceidle whitelist -com.maxmpz.audioplayer`.

## Znane ograniczenia

- Po restarcie uruchom ponownie Shizuku, a potem raz wyłącz i włącz tryb: restart resetuje Doze.
- Wyłączenie trybu włącza gesty wybudzania (domyślne na JM21), zamiast przywracać ich wcześniejsze wartości.
- Gdy tryb jest włączony, aplikacje wymagające usług Google (Sklep Play, logowanie w niektórych aplikacjach muzycznych) mogą nie działać.
- Stworzone i przetestowane na JM21 (Android 13, oprogramowanie 1.1.4).

## Opinie

Znalazłeś błąd albo masz pomysł? [Otwórz issue](https://github.com/egehankara/poweramp-mode-jm21/issues/new). Jeśli kafelek oszczędza twoją baterię, ⭐ bardzo pomaga.

<details>
<summary><b>Budowanie ze źródeł</b></summary>

<br>

Wymaga JDK 17 i Android SDK.

```sh
git clone https://github.com/egehankara/poweramp-mode-jm21.git
cd poweramp-mode-jm21
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Twoja własna kompilacja jest podpisana innym kluczem, więc przed jej instalacją odinstaluj APK z wydania (i odwrotnie).

Kafelek odczytuje swój stan z tego, czy Usługi Google Play są wyłączone, i nie przechowuje własnego stanu. Polecenia są uruchamiane przez prywatną metodę Shizuku `newProcess` za pomocą refleksji; działa to z Shizuku 13.x.

</details>

## Licencja

[MIT](../../LICENSE)

<sub>Poweramp i FiiO są znakami towarowymi ich właścicieli. Ten projekt nie jest powiązany z żadnym z nich.</sub>
