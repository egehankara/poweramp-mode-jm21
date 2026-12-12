<h1 align="center">Poweramp Mode JM21</h1>

<p align="center">
  <b>O modo Pure Music, com o Poweramp.</b><br>
  Um bloco de configurações rápidas para o FiiO JM21: abre o Poweramp em vez do FiiO Music e desliga o que gasta a bateria enquanto você ouve.
</p>

<p align="center">
  <a href="../../README.md">English</a> · <a href="README.tr.md">Türkçe</a> · <a href="README.ru.md">Русский</a> · <a href="README.pl.md">Polski</a> · <a href="README.de.md">Deutsch</a> · <a href="README.fr.md">Français</a> · <a href="README.es.md">Español</a> · <b>Português (Brasil)</b> · <a href="README.ja.md">日本語</a> · <a href="README.ko.md">한국어</a> · <a href="README.zh.md">简体中文</a>
</p>

<p align="center">
  <a href="https://github.com/egehankara/poweramp-mode-jm21/releases/latest"><img src="https://img.shields.io/github/v/release/egehankara/poweramp-mode-jm21?label=baixar&color=e0457b" alt="Baixar a versão mais recente"></a>
  <a href="../../LICENSE"><img src="https://img.shields.io/badge/licença-MIT-555" alt="Licença: MIT"></a>
  <img src="https://img.shields.io/badge/Android-13%2B-3ddc84" alt="Para Android 13 ou mais recente">
</p>

<p align="center">
  <img src="../tile.png" alt="O bloco Poweramp Mode ligado nas configurações rápidas do JM21, ao lado do bloco Internet mostrando que o Wi-Fi está desligado" width="500">
</p>

## O que ele faz

O modo Pure Music do JM21 sempre abre o FiiO Music e deixa os serviços do Google rodando. Em vez disso, toque no bloco:

- ▶️ **O Poweramp abre.** O FiiO Music e os outros apps em segundo plano são parados.
- 🔕 **Os serviços do Google são desativados:** Google Play Services, Services Framework e Play Store.
- 📶 **O Wi-Fi desliga e o Bluetooth continua ligado** para seus fones.
- 🌙 **O Doze (o sono profundo do Android) liga.** A FiiO entrega o aparelho com ele desligado. O Poweramp fica de fora, então a reprodução nunca para.
- 👆 **Os gestos para despertar desligam** (toque duplo, inclinar e tocar para despertar).

Toque de novo e tudo volta.

> [!WARNING]
> **Desligue o modo antes de desinstalar o app.** O Android não dá a um app a chance de desfazer suas mudanças quando ele é removido. Se você já fez isso, veja a seção "Desinstalar" mais abaixo.

## Instalação

Você precisa do [Poweramp](https://powerampapp.com) e do [Shizuku](https://shizuku.rikka.app) (sem root).

1. No JM21, baixe **`poweramp-mode-jm21-1.0.0.apk`** da [versão mais recente](https://github.com/egehankara/poweramp-mode-jm21/releases/latest), toque nele e permita instalar apps desconhecidos.
2. Puxe as configurações rápidas, toque no ✏️ lápis e arraste **Poweramp Mode** para o painel.
3. Inicie o Shizuku (veja abaixo).
4. Toque no bloco. Na primeira vez o Shizuku pede permissão: escolha **Allow all the time** e depois toque no bloco de novo.

**Iniciar o Shizuku:** ele para a cada reinicialização. Sem computador, use a opção *Iniciar via depuração sem fio* (precisa de Wi-Fi, veja o [guia do Shizuku](https://shizuku.rikka.app/guide/setup/)). Pelo computador, ative a depuração USB nas opções do desenvolvedor e rode:

```sh
adb shell "$(adb shell pm path moe.shizuku.privileged.api | sed 's/package://;s/base.apk//' | tr -d '\r')lib/arm64/libshizuku.so"
```

Se o Shizuku não estiver rodando ou não tiver dado permissão, o bloco abre o app do Shizuku. Se um comando falhar, o erro aparece embaixo do nome do bloco.

<details>
<summary><b>Instalar pelo computador</b></summary>

<br>

```sh
adb install poweramp-mode-jm21-1.0.0.apk
adb shell cmd statusbar add-tile dev.egehan.powerampmode/.ModTile
```

</details>

## Desinstalar

1. **Desligue o modo.**
2. Configurações → Apps → Poweramp Mode JM21 → Desinstalar (ou `adb uninstall dev.egehan.powerampmode`). O bloco some junto com o app.

**Desinstalou com o modo ligado?**

- **Serviços do Google:** Configurações → Apps → mostrar apps do sistema → Google Play Services, Google Services Framework e Google Play Store → Ativar.
- **Wi-Fi:** ligue nas configurações rápidas.
- **Doze:** volta ao normal depois de reiniciar.
- **Gestos para despertar:** o JM21 não tem menu para eles, então ligue-os pelo computador:

```sh
adb shell 'for p in com.google.android.gms com.google.android.gsf com.android.vending; do pm enable $p; done
for k in "secure double_tap_to_wake" "secure wake_gesture_enabled" "global ambient_tilt_to_wake" "global ambient_touch_to_wake"; do settings put $k 1; done
dumpsys deviceidle disable all; svc wifi enable'
```

O Poweramp continua na lista de exceções do Doze, o que é inofensivo. Para removê-lo: `adb shell dumpsys deviceidle whitelist -com.maxmpz.audioplayer`.

## Limitações conhecidas

- Depois de reiniciar, inicie o Shizuku de novo e então desligue e ligue o modo uma vez: a reinicialização zera o Doze.
- Desligar o modo deixa os gestos para despertar ligados (o padrão do JM21), não nos valores anteriores.
- Com o modo ligado, apps que precisam dos serviços do Google (Play Store, login em alguns apps de música) podem não funcionar.
- Feito e testado no JM21 (Android 13, firmware 1.1.4).

## Feedback

Achou um bug ou tem uma ideia? [Abra uma issue](https://github.com/egehankara/poweramp-mode-jm21/issues/new). Se o bloco economiza sua bateria, uma ⭐ ajuda.

<details>
<summary><b>Compilar a partir do código</b></summary>

<br>

Requer JDK 17 e o Android SDK.

```sh
git clone https://github.com/egehankara/poweramp-mode-jm21.git
cd poweramp-mode-jm21
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Sua própria compilação é assinada com outra chave, então desinstale o APK da versão publicada antes de instalá-la (e vice-versa).

O bloco lê seu estado conforme o Google Play Services está desativado ou não; ele não guarda estado próprio. Os comandos rodam pelo método privado `newProcess` do Shizuku via reflexão, o que funciona com o Shizuku 13.x.

</details>

## Licença

[MIT](../../LICENSE)

<sub>Poweramp e FiiO são marcas de seus respectivos donos. Este projeto não tem vínculo com nenhum deles.</sub>
