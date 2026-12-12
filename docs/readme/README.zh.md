<h1 align="center">Poweramp Mode JM21</h1>

<p align="center">
  <b>用 Poweramp 的纯音乐模式。</b><br>
  一个用于 FiiO JM21 的快捷设置图块：打开 Poweramp 而不是 FiiO Music，并在你听歌时关闭耗电的东西。
</p>

<p align="center">
  <a href="../../README.md">English</a> · <a href="README.tr.md">Türkçe</a> · <a href="README.ru.md">Русский</a> · <a href="README.pl.md">Polski</a> · <a href="README.de.md">Deutsch</a> · <a href="README.fr.md">Français</a> · <a href="README.es.md">Español</a> · <a href="README.pt-br.md">Português (Brasil)</a> · <a href="README.ja.md">日本語</a> · <a href="README.ko.md">한국어</a> · <b>简体中文</b>
</p>

<p align="center">
  <a href="https://github.com/egehankara/poweramp-mode-jm21/releases/latest"><img src="https://img.shields.io/github/v/release/egehankara/poweramp-mode-jm21?label=下载&color=e0457b" alt="下载最新版本"></a>
  <a href="../../LICENSE"><img src="https://img.shields.io/badge/许可证-MIT-555" alt="许可证：MIT"></a>
  <img src="https://img.shields.io/badge/Android-13%2B-3ddc84" alt="适用于 Android 13 及以上">
</p>

<p align="center">
  <img src="../tile.png" alt="JM21 快捷设置中已开启的 Poweramp Mode 图块，旁边的互联网图块显示 Wi-Fi 已关闭" width="500">
</p>

## 它做什么

JM21 的纯音乐（Pure Music）模式总是打开 FiiO Music，而且让 Google 服务继续运行。改为点按这个图块：

- ▶️ **打开 Poweramp。** FiiO Music 和其他后台应用会被停止。
- 🔕 **停用 Google 服务：** Google Play 服务、Services Framework 和 Play 商店。
- 📶 **关闭 Wi-Fi，蓝牙保持开启**，供你的耳机使用。
- 🌙 **开启 Doze（Android 的深度休眠）。** FiiO 出厂时将其关闭。Poweramp 不受其影响，所以播放永远不会中断。
- 👆 **关闭唤醒手势**（双击、抬起和触摸唤醒）。

再点一次，一切恢复原样。

> [!WARNING]
> **卸载应用前请先关闭该模式。** Android 不会在应用被移除时给它撤销更改的机会。如果已经卸载，请看下方的「卸载」一节。

## 安装

需要 [Poweramp](https://powerampapp.com) 和 [Shizuku](https://shizuku.rikka.app)（无需 root）。

1. 在 JM21 上从[最新版本](https://github.com/egehankara/poweramp-mode-jm21/releases/latest)下载 **`poweramp-mode-jm21-1.0.0.apk`**，点按它并允许安装未知应用。
2. 下拉快捷设置，点按 ✏️ 铅笔，把 **Poweramp Mode** 拖到面板中。
3. 启动 Shizuku（见下文）。
4. 点按图块。第一次 Shizuku 会请求授权：选择 **Allow all the time**，然后再点按一次图块。

**启动 Shizuku：** 每次重启后它都会停止。没有电脑时，使用它的*通过无线调试启动*选项（需要 Wi-Fi，见 [Shizuku 指南](https://shizuku.rikka.app/guide/setup/)）。用电脑时，在开发者选项中开启 USB 调试，然后运行：

```sh
adb shell "$(adb shell pm path moe.shizuku.privileged.api | sed 's/package://;s/base.apk//' | tr -d '\r')lib/arm64/libshizuku.so"
```

如果 Shizuku 未运行或尚未授权，图块会改为打开 Shizuku 应用。如果某条命令失败，错误会显示在图块名称下方。

<details>
<summary><b>用电脑安装</b></summary>

<br>

```sh
adb install poweramp-mode-jm21-1.0.0.apk
adb shell cmd statusbar add-tile dev.egehan.powerampmode/.ModTile
```

</details>

## 卸载

1. **关闭该模式。**
2. 设置 → 应用 → Poweramp Mode JM21 → 卸载（或 `adb uninstall dev.egehan.powerampmode`）。图块会随应用一起消失。

**在模式开启时卸载了？**

- **Google 服务：** 设置 → 应用 → 显示系统应用 → Google Play 服务、Google Services Framework 和 Google Play 商店 → 启用。
- **Wi-Fi：** 在快捷设置中打开。
- **Doze：** 重启后恢复正常。
- **唤醒手势：** JM21 没有这些手势的设置菜单，所以请用电脑开启：

```sh
adb shell 'for p in com.google.android.gms com.google.android.gsf com.android.vending; do pm enable $p; done
for k in "secure double_tap_to_wake" "secure wake_gesture_enabled" "global ambient_tilt_to_wake" "global ambient_touch_to_wake"; do settings put $k 1; done
dumpsys deviceidle disable all; svc wifi enable'
```

Poweramp 会留在 Doze 白名单中，这没有害处。如需移除：`adb shell dumpsys deviceidle whitelist -com.maxmpz.audioplayer`。

## 已知限制

- 重启后请重新启动 Shizuku，然后把模式关闭再开启一次：重启会重置 Doze。
- 关闭模式会把唤醒手势设为开启（JM21 的默认值），而不是恢复到之前的值。
- 模式开启期间，需要 Google 服务的应用（Play 商店、部分音乐应用的登录）可能无法使用。
- 在 JM21（Android 13，固件 1.1.4）上制作并测试。

## 反馈

发现了 bug 或有想法？[提交 issue](https://github.com/egehankara/poweramp-mode-jm21/issues/new)。如果这个图块帮你省了电，点个 ⭐ 会很有帮助。

<details>
<summary><b>从源码构建</b></summary>

<br>

需要 JDK 17 和 Android SDK。

```sh
git clone https://github.com/egehankara/poweramp-mode-jm21.git
cd poweramp-mode-jm21
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

你自己构建的版本使用不同的密钥签名，所以安装前请先卸载发布版 APK（反之亦然）。

图块根据 Google Play 服务是否被停用来判断自身状态，不保存任何自己的状态。命令通过反射调用 Shizuku 的私有方法 `newProcess` 执行，适用于 Shizuku 13.x。

</details>

## 许可证

[MIT](../../LICENSE)

<sub>Poweramp 和 FiiO 是其各自所有者的商标。本项目与二者均无关联。</sub>
