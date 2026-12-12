<h1 align="center">Poweramp Mode JM21</h1>

<p align="center">
  <b>El modo Pure Music, con Poweramp.</b><br>
  Un mosaico de ajustes rápidos para el FiiO JM21: abre Poweramp en lugar de FiiO Music y apaga lo que gasta la batería mientras escuchas.
</p>

<p align="center">
  <a href="../../README.md">English</a> · <a href="README.tr.md">Türkçe</a> · <a href="README.ru.md">Русский</a> · <a href="README.pl.md">Polski</a> · <a href="README.de.md">Deutsch</a> · <a href="README.fr.md">Français</a> · <b>Español</b> · <a href="README.pt-br.md">Português (Brasil)</a> · <a href="README.ja.md">日本語</a> · <a href="README.ko.md">한국어</a> · <a href="README.zh.md">简体中文</a>
</p>

<p align="center">
  <a href="https://github.com/egehankara/poweramp-mode-jm21/releases/latest"><img src="https://img.shields.io/github/v/release/egehankara/poweramp-mode-jm21?label=descargar&color=e0457b" alt="Descargar la última versión"></a>
  <a href="../../LICENSE"><img src="https://img.shields.io/badge/licencia-MIT-555" alt="Licencia: MIT"></a>
  <img src="https://img.shields.io/badge/Android-13%2B-3ddc84" alt="Para Android 13 o posterior">
</p>

<p align="center">
  <img src="../tile.png" alt="El mosaico Poweramp Mode activado en los ajustes rápidos del JM21, junto al mosaico de Internet que muestra que el Wi-Fi está apagado" width="500">
</p>

## Qué hace

El modo Pure Music del JM21 siempre abre FiiO Music y deja los servicios de Google funcionando. En su lugar, toca el mosaico:

- ▶️ **Se abre Poweramp.** FiiO Music y las demás apps en segundo plano se detienen.
- 🔕 **Los servicios de Google se desactivan:** Servicios de Google Play, Services Framework y Play Store.
- 📶 **El Wi-Fi se apaga y el Bluetooth sigue encendido** para tus auriculares.
- 🌙 **Se activa Doze (el sueño profundo de Android).** FiiO lo trae desactivado. Poweramp queda fuera de él, así que la reproducción nunca se detiene.
- 👆 **Los gestos para activar la pantalla se apagan** (doble toque, inclinar y tocar para activar).

Tócalo otra vez y todo vuelve.

> [!WARNING]
> **Apaga el modo antes de desinstalar la app.** Android no le da a una app la oportunidad de deshacer sus cambios cuando se elimina. Si ya lo hiciste, mira la sección «Desinstalar» más abajo.

## Instalación

Necesitas [Poweramp](https://powerampapp.com) y [Shizuku](https://shizuku.rikka.app) (sin root).

1. En el JM21, descarga **`poweramp-mode-jm21-1.0.0.apk`** de la [última versión](https://github.com/egehankara/poweramp-mode-jm21/releases/latest), tócalo y permite instalar apps desconocidas.
2. Despliega los ajustes rápidos, toca el ✏️ lápiz y arrastra **Poweramp Mode** al panel.
3. Inicia Shizuku (ver abajo).
4. Toca el mosaico. La primera vez Shizuku pide permiso: elige **Allow all the time** y luego toca el mosaico otra vez.

**Iniciar Shizuku:** se detiene en cada reinicio. Sin ordenador, usa su opción *Iniciar mediante depuración inalámbrica* (necesita Wi-Fi, consulta la [guía de Shizuku](https://shizuku.rikka.app/guide/setup/)). Desde un ordenador, activa la depuración USB en las opciones para desarrolladores y ejecuta:

```sh
adb shell "$(adb shell pm path moe.shizuku.privileged.api | sed 's/package://;s/base.apk//' | tr -d '\r')lib/arm64/libshizuku.so"
```

Si Shizuku no está en marcha o no ha dado permiso, el mosaico abre la app de Shizuku. Si un comando falla, el error aparece debajo del nombre del mosaico.

<details>
<summary><b>Instalar desde un ordenador</b></summary>

<br>

```sh
adb install poweramp-mode-jm21-1.0.0.apk
adb shell cmd statusbar add-tile dev.egehan.powerampmode/.ModTile
```

</details>

## Desinstalar

1. **Apaga el modo.**
2. Ajustes → Aplicaciones → Poweramp Mode JM21 → Desinstalar (o `adb uninstall dev.egehan.powerampmode`). El mosaico desaparece con la app.

**¿La desinstalaste con el modo encendido?**

- **Servicios de Google:** Ajustes → Aplicaciones → mostrar apps del sistema → Servicios de Google Play, Google Services Framework y Google Play Store → Habilitar.
- **Wi-Fi:** enciéndelo desde los ajustes rápidos.
- **Doze:** vuelve a la normalidad tras reiniciar.
- **Gestos para activar:** el JM21 no tiene menú para ellos, así que actívalos desde un ordenador:

```sh
adb shell 'for p in com.google.android.gms com.google.android.gsf com.android.vending; do pm enable $p; done
for k in "secure double_tap_to_wake" "secure wake_gesture_enabled" "global ambient_tilt_to_wake" "global ambient_touch_to_wake"; do settings put $k 1; done
dumpsys deviceidle disable all; svc wifi enable'
```

Poweramp sigue en la lista blanca de Doze, lo cual es inofensivo. Para quitarlo: `adb shell dumpsys deviceidle whitelist -com.maxmpz.audioplayer`.

## Limitaciones conocidas

- Tras reiniciar, vuelve a iniciar Shizuku y luego apaga y enciende el modo una vez: el reinicio restablece Doze.
- Apagar el modo pone los gestos para activar en encendido (lo predeterminado del JM21), no en sus valores anteriores.
- Mientras el modo está encendido, las apps que necesitan los servicios de Google (Play Store, el inicio de sesión de algunas apps de música) pueden no funcionar.
- Hecho y probado en el JM21 (Android 13, firmware 1.1.4).

## Comentarios

¿Encontraste un error o tienes una idea? [Abre un issue](https://github.com/egehankara/poweramp-mode-jm21/issues/new). Si el mosaico te ahorra batería, una ⭐ ayuda.

<details>
<summary><b>Compilar desde el código</b></summary>

<br>

Requiere JDK 17 y el SDK de Android.

```sh
git clone https://github.com/egehankara/poweramp-mode-jm21.git
cd poweramp-mode-jm21
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Tu propia compilación se firma con otra clave, así que desinstala el APK publicado antes de instalarla (y al revés).

El mosaico lee su estado según si los Servicios de Google Play están desactivados; no guarda estado propio. Los comandos se ejecutan mediante el método privado `newProcess` de Shizuku por reflexión, lo que funciona con Shizuku 13.x.

</details>

## Licencia

[MIT](../../LICENSE)

<sub>Poweramp y FiiO son marcas de sus respectivos propietarios. Este proyecto no está afiliado a ninguno de ellos.</sub>
