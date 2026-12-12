<h1 align="center">Poweramp Mode JM21</h1>

<p align="center">
  <b>Poweramp로 쓰는 Pure Music 모드.</b><br>
  FiiO JM21용 빠른 설정 타일입니다. FiiO Music 대신 Poweramp를 열고, 음악을 듣는 동안 배터리를 잡아먹는 것들을 끕니다.
</p>

<p align="center">
  <a href="../../README.md">English</a> · <a href="README.tr.md">Türkçe</a> · <a href="README.ru.md">Русский</a> · <a href="README.pl.md">Polski</a> · <a href="README.de.md">Deutsch</a> · <a href="README.fr.md">Français</a> · <a href="README.es.md">Español</a> · <a href="README.pt-br.md">Português (Brasil)</a> · <a href="README.ja.md">日本語</a> · <b>한국어</b> · <a href="README.zh.md">简体中文</a>
</p>

<p align="center">
  <a href="https://github.com/egehankara/poweramp-mode-jm21/releases/latest"><img src="https://img.shields.io/github/v/release/egehankara/poweramp-mode-jm21?label=다운로드&color=e0457b" alt="최신 버전 다운로드"></a>
  <a href="../../LICENSE"><img src="https://img.shields.io/badge/라이선스-MIT-555" alt="라이선스: MIT"></a>
  <img src="https://img.shields.io/badge/Android-13%2B-3ddc84" alt="Android 13 이상">
</p>

<p align="center">
  <img src="../tile.png" alt="JM21 빠른 설정에서 켜진 Poweramp Mode 타일과, Wi-Fi가 꺼져 있음을 보여 주는 인터넷 타일" width="500">
</p>

## 하는 일

JM21의 Pure Music 모드는 항상 FiiO Music을 열고 Google 서비스는 그대로 켜 둡니다. 대신 이 타일을 누르세요:

- ▶️ **Poweramp가 열립니다.** FiiO Music과 다른 백그라운드 앱은 중지됩니다.
- 🔕 **Google 서비스가 비활성화됩니다:** Google Play 서비스, Services Framework, Play 스토어.
- 📶 **Wi-Fi는 꺼지고 블루투스는 켜진 채로 남습니다** (헤드폰용).
- 🌙 **Doze(Android의 깊은 절전)가 켜집니다.** FiiO는 이 기능을 끈 채로 출고합니다. Poweramp는 예외로 두므로 재생이 절대 멈추지 않습니다.
- 👆 **화면 깨우기 동작이 꺼집니다** (두 번 탭, 기울이기, 터치해서 깨우기).

다시 누르면 모든 것이 돌아옵니다.

> [!WARNING]
> **앱을 삭제하기 전에 모드를 끄세요.** Android는 앱이 삭제될 때 변경 사항을 되돌릴 기회를 주지 않습니다. 이미 삭제했다면 아래 "삭제" 섹션을 보세요.

## 설치

[Poweramp](https://powerampapp.com)와 [Shizuku](https://shizuku.rikka.app)가 필요합니다 (루팅 불필요).

1. JM21에서 [최신 릴리스](https://github.com/egehankara/poweramp-mode-jm21/releases/latest)의 **`poweramp-mode-jm21-1.0.0.apk`** 를 내려받아 누르고, 알 수 없는 앱 설치를 허용합니다.
2. 빠른 설정을 내리고 ✏️ 연필을 누른 뒤 **Poweramp Mode** 를 패널로 끌어옵니다.
3. Shizuku를 시작합니다 (아래 참고).
4. 타일을 누릅니다. 처음에는 Shizuku가 권한을 묻습니다. **Allow all the time** 을 고른 뒤 타일을 다시 누르세요.

**Shizuku 시작하기:** 재부팅할 때마다 멈춥니다. 컴퓨터 없이 하려면 *무선 디버깅으로 시작* 옵션을 쓰세요 (Wi-Fi 필요, [Shizuku 가이드](https://shizuku.rikka.app/guide/setup/) 참고). 컴퓨터에서 하려면 개발자 옵션에서 USB 디버깅을 켜고 다음을 실행합니다:

```sh
adb shell "$(adb shell pm path moe.shizuku.privileged.api | sed 's/package://;s/base.apk//' | tr -d '\r')lib/arm64/libshizuku.so"
```

Shizuku가 실행 중이 아니거나 권한이 없으면 타일이 대신 Shizuku 앱을 엽니다. 명령이 실패하면 오류가 타일 이름 아래에 표시됩니다.

<details>
<summary><b>컴퓨터에서 설치</b></summary>

<br>

```sh
adb install poweramp-mode-jm21-1.0.0.apk
adb shell cmd statusbar add-tile dev.egehan.powerampmode/.ModTile
```

</details>

## 삭제

1. **모드를 끕니다.**
2. 설정 → 앱 → Poweramp Mode JM21 → 제거 (또는 `adb uninstall dev.egehan.powerampmode`). 타일도 앱과 함께 사라집니다.

**모드를 켠 채로 삭제했다면?**

- **Google 서비스:** 설정 → 앱 → 시스템 앱 표시 → Google Play 서비스, Google Services Framework, Google Play 스토어 → 사용.
- **Wi-Fi:** 빠른 설정에서 켭니다.
- **Doze:** 재부팅하면 원래대로 돌아옵니다.
- **깨우기 동작:** JM21에는 이 설정 메뉴가 없으므로 컴퓨터에서 켭니다:

```sh
adb shell 'for p in com.google.android.gms com.google.android.gsf com.android.vending; do pm enable $p; done
for k in "secure double_tap_to_wake" "secure wake_gesture_enabled" "global ambient_tilt_to_wake" "global ambient_touch_to_wake"; do settings put $k 1; done
dumpsys deviceidle disable all; svc wifi enable'
```

Poweramp는 Doze 예외 목록에 남지만 해롭지 않습니다. 빼려면: `adb shell dumpsys deviceidle whitelist -com.maxmpz.audioplayer`.

## 알려진 제한

- 재부팅 후에는 Shizuku를 다시 시작하고 모드를 한 번 껐다 켜세요. 재부팅하면 Doze가 초기화됩니다.
- 모드를 끄면 깨우기 동작은 이전 값이 아니라 켜짐(JM21 기본값)으로 설정됩니다.
- 모드가 켜져 있는 동안 Google 서비스가 필요한 앱(Play 스토어, 일부 음악 앱의 로그인)은 작동하지 않을 수 있습니다.
- JM21(Android 13, 펌웨어 1.1.4)에서 만들고 테스트했습니다.

## 피드백

버그를 찾았거나 아이디어가 있나요? [이슈를 열어 주세요](https://github.com/egehankara/poweramp-mode-jm21/issues/new). 타일이 배터리를 아껴 준다면 ⭐ 하나가 큰 힘이 됩니다.

<details>
<summary><b>소스에서 빌드</b></summary>

<br>

JDK 17과 Android SDK가 필요합니다.

```sh
git clone https://github.com/egehankara/poweramp-mode-jm21.git
cd poweramp-mode-jm21
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

직접 빌드한 APK는 다른 키로 서명되므로, 설치하기 전에 릴리스 APK를 삭제하세요 (반대도 마찬가지입니다).

타일은 Google Play 서비스가 비활성화되어 있는지로 상태를 판단하며, 자체 상태는 저장하지 않습니다. 명령은 리플렉션으로 Shizuku의 비공개 메서드 `newProcess` 를 통해 실행되며, Shizuku 13.x에서 작동합니다.

</details>

## 라이선스

[MIT](../../LICENSE)

<sub>Poweramp와 FiiO는 각 소유자의 상표입니다. 이 프로젝트는 둘 중 어느 쪽과도 관련이 없습니다.</sub>
