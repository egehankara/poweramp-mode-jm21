<h1 align="center">Poweramp Mode JM21</h1>

<p align="center">
  <b>Le mode Pure Music, avec Poweramp.</b><br>
  Une tuile de réglages rapides pour le FiiO JM21 : elle ouvre Poweramp au lieu de FiiO Music et coupe ce qui vide la batterie pendant l'écoute.
</p>

<p align="center">
  <a href="../../README.md">English</a> · <a href="README.tr.md">Türkçe</a> · <a href="README.ru.md">Русский</a> · <a href="README.pl.md">Polski</a> · <a href="README.de.md">Deutsch</a> · <b>Français</b> · <a href="README.es.md">Español</a> · <a href="README.pt-br.md">Português (Brasil)</a> · <a href="README.ja.md">日本語</a> · <a href="README.ko.md">한국어</a> · <a href="README.zh.md">简体中文</a>
</p>

<p align="center">
  <a href="https://github.com/egehankara/poweramp-mode-jm21/releases/latest"><img src="https://img.shields.io/github/v/release/egehankara/poweramp-mode-jm21?label=télécharger&color=e0457b" alt="Télécharger la dernière version"></a>
  <a href="../../LICENSE"><img src="https://img.shields.io/badge/licence-MIT-555" alt="Licence : MIT"></a>
  <img src="https://img.shields.io/badge/Android-13%2B-3ddc84" alt="Pour Android 13 et plus">
</p>

<p align="center">
  <img src="../tile.png" alt="La tuile Poweramp Mode activée dans les réglages rapides du JM21, à côté de la tuile Internet qui montre que le Wi-Fi est coupé" width="500">
</p>

## Ce qu'elle fait

Le mode Pure Music du JM21 ouvre toujours FiiO Music et laisse tourner les services Google. Touchez plutôt la tuile :

- ▶️ **Poweramp s'ouvre.** FiiO Music et les autres applis en arrière-plan sont arrêtées.
- 🔕 **Les services Google sont désactivés :** services Google Play, Services Framework et Play Store.
- 📶 **Le Wi-Fi se coupe, le Bluetooth reste allumé** pour votre casque.
- 🌙 **Doze (le sommeil profond d'Android) s'active.** FiiO livre l'appareil avec Doze désactivé. Poweramp en est exclu, la lecture ne s'arrête donc jamais.
- 👆 **Les gestes de réveil se désactivent** (double appui, inclinaison et toucher pour réveiller).

Touchez à nouveau et tout revient.

> [!WARNING]
> **Désactivez le mode avant de désinstaller l'appli.** Android ne laisse pas à une appli la possibilité d'annuler ses changements quand elle est supprimée. Si c'est déjà fait, voir la section « Désinstallation » plus bas.

## Installation

Il vous faut [Poweramp](https://powerampapp.com) et [Shizuku](https://shizuku.rikka.app) (pas besoin de root).

1. Sur le JM21, téléchargez **`poweramp-mode-jm21-1.0.0.apk`** depuis la [dernière version](https://github.com/egehankara/poweramp-mode-jm21/releases/latest), touchez-le et autorisez l'installation d'applis inconnues.
2. Déroulez les réglages rapides, touchez le ✏️ crayon et faites glisser **Poweramp Mode** dans le panneau.
3. Lancez Shizuku (voir plus bas).
4. Touchez la tuile. La première fois, Shizuku demande une autorisation : choisissez **Allow all the time**, puis touchez à nouveau la tuile.

**Lancer Shizuku :** il s'arrête à chaque redémarrage. Sans ordinateur, utilisez son option *Démarrer via le débogage sans fil* (Wi-Fi requis, voir le [guide de Shizuku](https://shizuku.rikka.app/guide/setup/)). Depuis un ordinateur, activez le débogage USB dans les options pour les développeurs et lancez :

```sh
adb shell "$(adb shell pm path moe.shizuku.privileged.api | sed 's/package://;s/base.apk//' | tr -d '\r')lib/arm64/libshizuku.so"
```

Si Shizuku ne tourne pas ou n'a pas donné l'autorisation, la tuile ouvre l'appli Shizuku à la place. Si une commande échoue, l'erreur s'affiche sous le nom de la tuile.

<details>
<summary><b>Installation depuis un ordinateur</b></summary>

<br>

```sh
adb install poweramp-mode-jm21-1.0.0.apk
adb shell cmd statusbar add-tile dev.egehan.powerampmode/.ModTile
```

</details>

## Désinstallation

1. **Désactivez le mode.**
2. Paramètres → Applis → Poweramp Mode JM21 → Désinstaller (ou `adb uninstall dev.egehan.powerampmode`). La tuile disparaît avec l'appli.

**Désinstallée avec le mode activé ?**

- **Services Google :** Paramètres → Applis → afficher les applis système → Services Google Play, Google Services Framework et Google Play Store → Activer.
- **Wi-Fi :** rallumez-le dans les réglages rapides.
- **Doze :** revient à la normale après un redémarrage.
- **Gestes de réveil :** le JM21 n'a pas de menu pour eux, réactivez-les depuis un ordinateur :

```sh
adb shell 'for p in com.google.android.gms com.google.android.gsf com.android.vending; do pm enable $p; done
for k in "secure double_tap_to_wake" "secure wake_gesture_enabled" "global ambient_tilt_to_wake" "global ambient_touch_to_wake"; do settings put $k 1; done
dumpsys deviceidle disable all; svc wifi enable'
```

Poweramp reste sur la liste blanche de Doze, ce qui est sans danger. Pour l'en retirer : `adb shell dumpsys deviceidle whitelist -com.maxmpz.audioplayer`.

## Limites connues

- Après un redémarrage, relancez Shizuku, puis désactivez et réactivez le mode une fois : le redémarrage réinitialise Doze.
- Désactiver le mode remet les gestes de réveil sur activé (le réglage par défaut du JM21), pas sur leurs valeurs précédentes.
- Tant que le mode est activé, les applis qui ont besoin des services Google (Play Store, connexion dans certaines applis de musique) peuvent ne pas fonctionner.
- Conçu et testé sur le JM21 (Android 13, firmware 1.1.4).

## Retours

Un bug ou une idée ? [Ouvrez une issue](https://github.com/egehankara/poweramp-mode-jm21/issues/new). Si la tuile économise votre batterie, une ⭐ aide beaucoup.

<details>
<summary><b>Compiler depuis les sources</b></summary>

<br>

Nécessite le JDK 17 et le SDK Android.

```sh
git clone https://github.com/egehankara/poweramp-mode-jm21.git
cd poweramp-mode-jm21
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Votre propre build est signé avec une autre clé : désinstallez l'APK de la version publiée avant de l'installer (et inversement).

La tuile déduit son état du fait que les services Google Play sont désactivés ou non ; elle ne garde aucun état propre. Les commandes passent par la méthode privée `newProcess` de Shizuku, via la réflexion, ce qui fonctionne avec Shizuku 13.x.

</details>

## Licence

[MIT](../../LICENSE)

<sub>Poweramp et FiiO sont des marques de leurs propriétaires respectifs. Ce projet n'est affilié à aucun d'eux.</sub>
