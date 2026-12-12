# Poweramp Modu

FiiO JM21 için hızlı ayarlar (bildirim paneli) düğmesi. FiiO'nun Pure Music modunun yerine geçer: FiiO Music yerine **Poweramp** açar ve pil için Google servislerini gerçekten kapatır.

## Neden

JM21'in Pure Music modu `com.fiio.music` uygulamasını kod içinde sabit olarak açar, değiştirilemez. Ayrıca Google servislerini kapatmaz; yalnızca son uygulamaları kapatır.

## Ne yapar

Düğme **açılınca**:

- Google Play Hizmetleri, Google Services Framework ve Play Store kapatılır (`pm disable-user`)
- Wi-Fi kapanır, Bluetooth açık kalır (Bluetooth kulaklık için)
- Arka plandaki uygulamalar ve FiiO Music durdurulur (Poweramp ve Shizuku hariç)
- Poweramp açılır

Düğme **kapanınca** Google servisleri ve Wi-Fi geri açılır.

Düğmenin durumu Google Play Hizmetleri'nin açık/kapalı olmasından okunur; ayrı bir kayıt tutulmaz.

## Gerekenler

- Android 13+ (JM21'de denendi)
- [Shizuku](https://github.com/RikkaApps/Shizuku) (root gerekmez)
- Poweramp

## Kurulum

```sh
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell cmd statusbar add-tile dev.egehan.powerampmodu/.ModTile
```

Shizuku'yu bilgisayardan başlatmak için:

```sh
adb shell "$(adb shell pm path moe.shizuku.privileged.api | sed 's/package://;s/base.apk//' | tr -d '\r')lib/arm64/libshizuku.so"
```

İlk basışta Shizuku izin ister; izin verip tekrar basın.

## Bilinen sınırlar

- Cihaz yeniden başlayınca Shizuku kapanır; yeniden başlatılması gerekir (bilgisayardan ya da kablosuz hata ayıklama ile).
- Komutlar Shizuku'nun gizli `newProcess` metoduna yansıma (reflection) ile çalıştırılır. Shizuku 13.x ile çalışır; ileride bozulursa `UserService`'e geçilmeli.
- Mod açıkken Google servisleri gerektiren uygulamalar (Play Store, bazı müzik uygulamalarının girişi) çalışmayabilir.
