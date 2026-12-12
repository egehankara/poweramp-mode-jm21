<h1 align="center">Poweramp Mode JM21</h1>

<p align="center">
  <b>Poweramp で使う Pure Music モード。</b><br>
  FiiO JM21 用のクイック設定タイルです。FiiO Music の代わりに Poweramp を開き、音楽を聴いている間にバッテリーを消費するものをオフにします。
</p>

<p align="center">
  <a href="../../README.md">English</a> · <a href="README.tr.md">Türkçe</a> · <a href="README.ru.md">Русский</a> · <a href="README.pl.md">Polski</a> · <a href="README.de.md">Deutsch</a> · <a href="README.fr.md">Français</a> · <a href="README.es.md">Español</a> · <a href="README.pt-br.md">Português (Brasil)</a> · <b>日本語</b> · <a href="README.ko.md">한국어</a> · <a href="README.zh.md">简体中文</a>
</p>

<p align="center">
  <a href="https://github.com/egehankara/poweramp-mode-jm21/releases/latest"><img src="https://img.shields.io/github/v/release/egehankara/poweramp-mode-jm21?label=ダウンロード&color=e0457b" alt="最新版をダウンロード"></a>
  <a href="../../LICENSE"><img src="https://img.shields.io/badge/ライセンス-MIT-555" alt="ライセンス: MIT"></a>
  <img src="https://img.shields.io/badge/Android-13%2B-3ddc84" alt="Android 13 以降に対応">
</p>

<p align="center">
  <img src="../tile.png" alt="JM21 のクイック設定でオンになっている Poweramp Mode タイルと、Wi-Fi がオフであることを示すインターネットタイル" width="500">
</p>

## できること

JM21 の Pure Music モードは必ず FiiO Music を開き、Google サービスも動いたままです。代わりにこのタイルをタップすると:

- ▶️ **Poweramp が開きます。** FiiO Music などのバックグラウンドアプリは停止されます。
- 🔕 **Google サービスが無効になります:** Google Play 開発者サービス、Services Framework、Play ストア。
- 📶 **Wi-Fi はオフ、Bluetooth はオンのまま**(ヘッドホン用)。
- 🌙 **Doze(Android のディープスリープ)がオンになります。** FiiO は出荷時にオフにしています。Poweramp は対象外なので、再生が止まることはありません。
- 👆 **画面消灯中の起動ジェスチャーがオフになります**(ダブルタップ、持ち上げ、タッチでの起動)。

もう一度タップすると、すべて元に戻ります。

> [!WARNING]
> **アプリをアンインストールする前にモードをオフにしてください。** Android はアプリが削除されるときに変更を元に戻す機会を与えません。すでに削除してしまった場合は、下の「アンインストール」を見てください。

## インストール

[Poweramp](https://powerampapp.com) と [Shizuku](https://shizuku.rikka.app) が必要です(root は不要)。

1. JM21 で[最新リリース](https://github.com/egehankara/poweramp-mode-jm21/releases/latest)から **`poweramp-mode-jm21-1.0.0.apk`** をダウンロードしてタップし、提供元不明のアプリのインストールを許可します。
2. クイック設定を引き下げ、✏️ 鉛筆をタップして **Poweramp Mode** をパネルにドラッグします。
3. Shizuku を起動します(下記参照)。
4. タイルをタップします。初回は Shizuku が許可を求めるので **Allow all the time** を選び、もう一度タイルをタップします。

**Shizuku の起動:** 再起動のたびに停止します。パソコンなしなら *ワイヤレスデバッグで起動* を使います(Wi-Fi が必要、[Shizuku のガイド](https://shizuku.rikka.app/guide/setup/)を参照)。パソコンからなら、開発者向けオプションで USB デバッグをオンにして次を実行します:

```sh
adb shell "$(adb shell pm path moe.shizuku.privileged.api | sed 's/package://;s/base.apk//' | tr -d '\r')lib/arm64/libshizuku.so"
```

Shizuku が動いていないか許可がない場合、タイルは代わりに Shizuku アプリを開きます。コマンドが失敗すると、エラーがタイル名の下に表示されます。

<details>
<summary><b>パソコンからインストール</b></summary>

<br>

```sh
adb install poweramp-mode-jm21-1.0.0.apk
adb shell cmd statusbar add-tile dev.egehan.powerampmode/.ModTile
```

</details>

## アンインストール

1. **モードをオフにします。**
2. 設定 → アプリ → Poweramp Mode JM21 → アンインストール(または `adb uninstall dev.egehan.powerampmode`)。タイルもアプリと一緒に消えます。

**モードがオンのままアンインストールしてしまった場合:**

- **Google サービス:** 設定 → アプリ → システムアプリを表示 → Google Play 開発者サービス、Google Services Framework、Google Play ストア → 有効にする。
- **Wi-Fi:** クイック設定でオンにします。
- **Doze:** 再起動すれば元に戻ります。
- **起動ジェスチャー:** JM21 にはこの設定メニューがないので、パソコンからオンにします:

```sh
adb shell 'for p in com.google.android.gms com.google.android.gsf com.android.vending; do pm enable $p; done
for k in "secure double_tap_to_wake" "secure wake_gesture_enabled" "global ambient_tilt_to_wake" "global ambient_touch_to_wake"; do settings put $k 1; done
dumpsys deviceidle disable all; svc wifi enable'
```

Poweramp は Doze のホワイトリストに残りますが、害はありません。外すには: `adb shell dumpsys deviceidle whitelist -com.maxmpz.audioplayer`。

## 既知の制限

- 再起動後は Shizuku を再び起動し、モードを一度オフにしてからオンにしてください。再起動で Doze がリセットされます。
- モードをオフにすると、起動ジェスチャーは以前の値ではなくオン(JM21 の初期値)になります。
- モードがオンの間、Google サービスが必要なアプリ(Play ストア、一部の音楽アプリのログイン)は動かないことがあります。
- JM21(Android 13、ファームウェア 1.1.4)で作成・テストしています。

## フィードバック

バグを見つけた、またはアイデアがありますか?[Issue を作成](https://github.com/egehankara/poweramp-mode-jm21/issues/new)してください。タイルがバッテリーの節約に役立ったら、⭐ をもらえると励みになります。

<details>
<summary><b>ソースからビルド</b></summary>

<br>

JDK 17 と Android SDK が必要です。

```sh
git clone https://github.com/egehankara/poweramp-mode-jm21.git
cd poweramp-mode-jm21
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

自分でビルドした APK は別の鍵で署名されるため、インストール前にリリース版の APK をアンインストールしてください(逆の場合も同じです)。

タイルは Google Play 開発者サービスが無効かどうかで状態を判断し、独自の状態は保存しません。コマンドはリフレクション経由で Shizuku の非公開メソッド `newProcess` を使って実行され、Shizuku 13.x で動作します。

</details>

## ライセンス

[MIT](../../LICENSE)

<sub>Poweramp と FiiO はそれぞれの所有者の商標です。このプロジェクトはどちらとも提携していません。</sub>
