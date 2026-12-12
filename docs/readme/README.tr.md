<h1 align="center">Poweramp Mode JM21</h1>

<p align="center">
  <b>Pure Music modu, Poweramp ile.</b><br>
  FiiO JM21 için bir hızlı ayar kutucuğu: FiiO Music yerine Poweramp'i açar ve sen dinlerken pili tüketenleri kapatır.
</p>

<p align="center">
  <a href="../../README.md">English</a> · <b>Türkçe</b> · <a href="README.ru.md">Русский</a> · <a href="README.pl.md">Polski</a> · <a href="README.de.md">Deutsch</a> · <a href="README.fr.md">Français</a> · <a href="README.es.md">Español</a> · <a href="README.pt-br.md">Português (Brasil)</a> · <a href="README.ja.md">日本語</a> · <a href="README.ko.md">한국어</a> · <a href="README.zh.md">简体中文</a>
</p>

<p align="center">
  <a href="https://github.com/egehankara/poweramp-mode-jm21/releases/latest"><img src="https://img.shields.io/github/v/release/egehankara/poweramp-mode-jm21?label=indir&color=e0457b" alt="Son sürümü indir"></a>
  <a href="../../LICENSE"><img src="https://img.shields.io/badge/lisans-MIT-555" alt="Lisans: MIT"></a>
  <img src="https://img.shields.io/badge/Android-13%2B-3ddc84" alt="Android 13 ve sonrası için">
</p>

<p align="center">
  <img src="../tile.png" alt="JM21'in hızlı ayarlarında açık duran Poweramp Modu kutucuğu, yanında Wi-Fi'nin kapalı olduğunu gösteren İnternet kutucuğu" width="500">
</p>

## Ne yapar

JM21'in Pure Music modu her zaman FiiO Music'i açar ve Google servislerini çalışır halde bırakır. Onun yerine kutucuğa dokun:

- ▶️ **Poweramp açılır.** FiiO Music ve arka plandaki diğer uygulamalar durdurulur.
- 🔕 **Google servisleri devre dışı kalır:** Play Hizmetleri, Services Framework ve Play Store.
- 📶 **Wi-Fi kapanır, Bluetooth açık kalır,** kulaklığın için.
- 🌙 **Doze (Android'in derin uykusu) açılır.** FiiO bunu kapalı gönderiyor. Poweramp bunun dışında tutulur, yani çalma hiç durmaz.
- 👆 **Uyandırma hareketleri kapanır** (çift dokunma, eğme ve dokunarak uyandırma).

Tekrar dokun, her şey geri gelir.

> [!WARNING]
> **Uygulamayı kaldırmadan önce modu kapat.** Android, kaldırılan bir uygulamaya yaptıklarını geri alma şansı vermiyor. Çoktan kaldırdıysan aşağıdaki Kaldırma bölümüne bak.

## Kurulum

[Poweramp](https://powerampapp.com) ve [Shizuku](https://shizuku.rikka.app) gerekli (root gerekmez).

1. JM21'de [son sürümden](https://github.com/egehankara/poweramp-mode-jm21/releases/latest) **`poweramp-mode-jm21-1.0.0.apk`** dosyasını indir, dokun ve bilinmeyen uygulamaları yüklemeye izin ver.
2. Hızlı ayarları aşağı çek, ✏️ kaleme dokun ve **Poweramp Modu** kutucuğunu panele sürükle.
3. Shizuku'yu başlat (aşağıya bak).
4. Kutucuğa dokun. Shizuku ilk seferde izin ister: **Allow all the time** seç, sonra kutucuğa tekrar dokun.

**Shizuku'yu başlatmak:** her yeniden başlatmada durur. Bilgisayarsız, *Kablosuz hata ayıklama ile başlat* seçeneğini kullan (Wi-Fi gerekir, [Shizuku kılavuzuna](https://shizuku.rikka.app/guide/setup/) bak). Bilgisayardan, Geliştirici seçeneklerinde USB hata ayıklamayı aç ve şunu çalıştır:

```sh
adb shell "$(adb shell pm path moe.shizuku.privileged.api | sed 's/package://;s/base.apk//' | tr -d '\r')lib/arm64/libshizuku.so"
```

Shizuku çalışmıyorsa ya da izin yoksa kutucuk onun yerine Shizuku uygulamasını açar. Bir komut hata verirse hata kutucuğun adının altında görünür.

<details>
<summary><b>Bilgisayardan kurulum</b></summary>

<br>

```sh
adb install poweramp-mode-jm21-1.0.0.apk
adb shell cmd statusbar add-tile dev.egehan.powerampmode/.ModTile
```

</details>

## Kaldırma

1. **Modu kapat.**
2. Ayarlar → Uygulamalar → Poweramp Mode JM21 → Kaldır (ya da `adb uninstall dev.egehan.powerampmode`). Kutucuk uygulamayla birlikte gider.

**Mod açıkken mi kaldırdın?**

- **Google servisleri:** Ayarlar → Uygulamalar → sistem uygulamalarını göster → Google Play Hizmetleri, Google Services Framework ve Google Play Store → Etkinleştir.
- **Wi-Fi:** hızlı ayarlardan aç.
- **Doze:** yeniden başlatınca normale döner.
- **Uyandırma hareketleri:** JM21'de bunların menüsü yok, bilgisayardan aç:

```sh
adb shell 'for p in com.google.android.gms com.google.android.gsf com.android.vending; do pm enable $p; done
for k in "secure double_tap_to_wake" "secure wake_gesture_enabled" "global ambient_tilt_to_wake" "global ambient_touch_to_wake"; do settings put $k 1; done
dumpsys deviceidle disable all; svc wifi enable'
```

Poweramp, Doze muafiyet listesinde kalır, bu zararsızdır. Silmek için: `adb shell dumpsys deviceidle whitelist -com.maxmpz.audioplayer`.

## Bilinen sınırlar

- Yeniden başlattıktan sonra Shizuku'yu tekrar başlat, sonra modu bir kez kapatıp aç: Doze yeniden başlatmada sıfırlanıyor.
- Modu kapatmak uyandırma hareketlerini önceki değerlerine değil, açık konuma (JM21'in varsayılanı) getirir.
- Mod açıkken Google servislerine ihtiyaç duyan uygulamalar (Play Store, bazı müzik uygulamalarında giriş) çalışmayabilir.
- JM21'de yapıldı ve test edildi (Android 13, yazılım 1.1.4).

## Geri bildirim

Hata mı buldun, fikrin mi var? [Issue aç](https://github.com/egehankara/poweramp-mode-jm21/issues/new). Kutucuk pilini kurtarıyorsa bir ⭐ çok işe yarar.

<details>
<summary><b>Kaynaktan derleme</b></summary>

<br>

JDK 17 ve Android SDK gerekir.

```sh
git clone https://github.com/egehankara/poweramp-mode-jm21.git
cd poweramp-mode-jm21
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Kendi derlemen farklı bir anahtarla imzalanır, o yüzden kurmadan önce release APK'yı kaldır (tersi için de aynısı).

Kutucuk durumunu Google Play Hizmetleri'nin devre dışı olup olmamasından okur, kendi durum kaydı yoktur. Komutlar Shizuku'nun özel `newProcess` metoduyla reflection üzerinden çalışır, Shizuku 13.x ile çalışıyor.

</details>

## Lisans

[MIT](../../LICENSE)

<sub>Poweramp ve FiiO sahiplerinin ticari markalarıdır. Bu proje ikisiyle de bağlantılı değildir.</sub>
