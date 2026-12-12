<h1 align="center">Poweramp Mode JM21</h1>

<p align="center">
  <b>Режим Pure Music, но с Poweramp.</b><br>
  Плитка быстрых настроек для FiiO JM21: открывает Poweramp вместо FiiO Music и отключает всё, что расходует батарею, пока вы слушаете музыку.
</p>

<p align="center">
  <a href="../../README.md">English</a> · <a href="README.tr.md">Türkçe</a> · <b>Русский</b> · <a href="README.pl.md">Polski</a> · <a href="README.de.md">Deutsch</a> · <a href="README.fr.md">Français</a> · <a href="README.es.md">Español</a> · <a href="README.pt-br.md">Português (Brasil)</a> · <a href="README.ja.md">日本語</a> · <a href="README.ko.md">한국어</a> · <a href="README.zh.md">简体中文</a>
</p>

<p align="center">
  <a href="https://github.com/egehankara/poweramp-mode-jm21/releases/latest"><img src="https://img.shields.io/github/v/release/egehankara/poweramp-mode-jm21?label=скачать&color=e0457b" alt="Скачать последнюю версию"></a>
  <a href="../../LICENSE"><img src="https://img.shields.io/badge/лицензия-MIT-555" alt="Лицензия: MIT"></a>
  <img src="https://img.shields.io/badge/Android-13%2B-3ddc84" alt="Для Android 13 и новее">
</p>

<p align="center">
  <img src="../tile.png" alt="Включённая плитка Poweramp Mode в быстрых настройках JM21, рядом плитка «Интернет», показывающая, что Wi-Fi выключен" width="500">
</p>

## Что она делает

Режим Pure Music на JM21 всегда открывает FiiO Music и оставляет сервисы Google работающими. Вместо него нажмите на плитку:

- ▶️ **Открывается Poweramp.** FiiO Music и другие фоновые приложения останавливаются.
- 🔕 **Сервисы Google отключаются:** Сервисы Google Play, Services Framework и Play Маркет.
- 📶 **Wi-Fi выключается, Bluetooth остаётся включённым** для ваших наушников.
- 🌙 **Включается Doze (глубокий сон Android).** FiiO поставляет устройство с выключенным Doze. Poweramp исключён из него, поэтому воспроизведение никогда не прерывается.
- 👆 **Жесты пробуждения выключаются** (двойное касание, наклон и касание для пробуждения).

Нажмите ещё раз, и всё вернётся.

> [!WARNING]
> **Выключите режим перед удалением приложения.** Android не даёт приложению возможности отменить свои изменения при удалении. Если вы уже удалили его, см. раздел «Удаление» ниже.

## Установка

Нужны [Poweramp](https://powerampapp.com) и [Shizuku](https://shizuku.rikka.app) (root не нужен).

1. На JM21 скачайте **`poweramp-mode-jm21-1.0.0.apk`** из [последней версии](https://github.com/egehankara/poweramp-mode-jm21/releases/latest), нажмите на файл и разрешите установку неизвестных приложений.
2. Откройте быстрые настройки, нажмите ✏️ карандаш и перетащите **Poweramp Mode** на панель.
3. Запустите Shizuku (см. ниже).
4. Нажмите на плитку. В первый раз Shizuku запросит разрешение: выберите **Allow all the time**, затем нажмите на плитку ещё раз.

**Запуск Shizuku:** он останавливается при каждой перезагрузке. Без компьютера используйте его вариант *Запуск через беспроводную отладку* (нужен Wi-Fi, см. [руководство Shizuku](https://shizuku.rikka.app/guide/setup/)). С компьютера включите отладку по USB в параметрах разработчика и выполните:

```sh
adb shell "$(adb shell pm path moe.shizuku.privileged.api | sed 's/package://;s/base.apk//' | tr -d '\r')lib/arm64/libshizuku.so"
```

Если Shizuku не запущен или у плитки нет разрешения, она открывает приложение Shizuku. Если команда завершится ошибкой, ошибка появится под названием плитки.

<details>
<summary><b>Установка с компьютера</b></summary>

<br>

```sh
adb install poweramp-mode-jm21-1.0.0.apk
adb shell cmd statusbar add-tile dev.egehan.powerampmode/.ModTile
```

</details>

## Удаление

1. **Выключите режим.**
2. Настройки → Приложения → Poweramp Mode JM21 → Удалить (или `adb uninstall dev.egehan.powerampmode`). Плитка исчезнет вместе с приложением.

**Удалили при включённом режиме?**

- **Сервисы Google:** Настройки → Приложения → показать системные приложения → Сервисы Google Play, Google Services Framework и Google Play Маркет → Включить.
- **Wi-Fi:** включите в быстрых настройках.
- **Doze:** вернётся в норму после перезагрузки.
- **Жесты пробуждения:** на JM21 для них нет меню, включите их с компьютера:

```sh
adb shell 'for p in com.google.android.gms com.google.android.gsf com.android.vending; do pm enable $p; done
for k in "secure double_tap_to_wake" "secure wake_gesture_enabled" "global ambient_tilt_to_wake" "global ambient_touch_to_wake"; do settings put $k 1; done
dumpsys deviceidle disable all; svc wifi enable'
```

Poweramp остаётся в белом списке Doze, это безвредно. Чтобы убрать его: `adb shell dumpsys deviceidle whitelist -com.maxmpz.audioplayer`.

## Известные ограничения

- После перезагрузки снова запустите Shizuku, затем один раз выключите и включите режим: перезагрузка сбрасывает Doze.
- Выключение режима включает жесты пробуждения (по умолчанию на JM21), а не возвращает их прежние значения.
- Пока режим включён, приложения, которым нужны сервисы Google (Play Маркет, вход в некоторых музыкальных приложениях), могут не работать.
- Сделано и проверено на JM21 (Android 13, прошивка 1.1.4).

## Обратная связь

Нашли ошибку или есть идея? [Создайте issue](https://github.com/egehankara/poweramp-mode-jm21/issues/new). Если плитка экономит вашу батарею, ⭐ очень поможет.

<details>
<summary><b>Сборка из исходников</b></summary>

<br>

Нужны JDK 17 и Android SDK.

```sh
git clone https://github.com/egehankara/poweramp-mode-jm21.git
cd poweramp-mode-jm21
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Ваша сборка подписана другим ключом, поэтому перед её установкой удалите APK из релиза (и наоборот).

Плитка определяет своё состояние по тому, отключены ли Сервисы Google Play, и не хранит собственного состояния. Команды выполняются через приватный метод Shizuku `newProcess` с помощью рефлексии; это работает с Shizuku 13.x.

</details>

## Лицензия

[MIT](../../LICENSE)

<sub>Poweramp и FiiO являются товарными знаками их владельцев. Этот проект не связан ни с одним из них.</sub>
