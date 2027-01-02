# Eta HUI Pro · Open-source UI edition

[简体中文](../README.md) · [繁體中文](zh-Hant.md) · **English** · [日本語](ja.md) · [Русский](ru.md) · [한국어](ko.md)

[![GNU GPL-3.0](https://img.shields.io/badge/License-GPL--3.0-4263C7)](../LICENSE) [![Eta 4.0.4](https://img.shields.io/badge/Eta-4.0.4-465270)](https://github.com/Mangi-11/Eta/tree/90e8f7316d2c44d7ee700db83f53b01c66cdad97) ![Android 14+](https://img.shields.io/badge/Android-14%2B-2A8667)

This edition brings HUI Pro’s light and dark palettes, translucent cards, chat layout and sidebar styling to the official Eta 4.0.4 codebase. Model calls, task execution, permissions and storage retain their upstream implementations.

> Building this repository produces Eta 4.0.4 with the HUI interface changes. The additional HUI Pro features are excluded, so this source cannot reproduce the full 4.0.8 APKs.

[Review the 52-file UI diff](https://github.com/HUIJUI-NEXT/Eta-hui-pro/commit/5796ab59bab65a896e9b425bcbe9a5145c1c8c30) · [Verification and tests](UI-CHANGES.md) · [EtaCard.kt](../app/src/main/kotlin/io/github/mangi/eta/ui/components/EtaCard.kt)

## v5.2.0 preview

These screenshots show the standard edition of Eta HUI Pro v5.2.0. Select an image to enlarge it. The 4.0.4 UI edition in this repository does not include these plugins.

<table>
  <tr>
    <td width="25%" align="center"><a href="../images/v5.2.0/plugin-center.png"><img src="../images/v5.2.0/plugin-center.png" alt="Plugin center"></a></td>
    <td width="25%" align="center"><a href="../images/v5.2.0/image-creator.png"><img src="../images/v5.2.0/image-creator.png" alt="AI images"></a></td>
    <td width="25%" align="center"><a href="../images/v5.2.0/video-creator.png"><img src="../images/v5.2.0/video-creator.png" alt="AI video"></a></td>
    <td width="25%" align="center"><a href="../images/v5.2.0/plugin-center-glass.png"><img src="../images/v5.2.0/plugin-center-glass.png" alt="Glass theme"></a></td>
  </tr>
  <tr>
    <td align="center">Plugin center</td>
    <td align="center">AI images</td>
    <td align="center">AI video</td>
    <td align="center">Glass theme</td>
  </tr>
</table>

## Design references

These images show the original HUI Pro design. Some interactions shown here, including the wallpaper picker, reasoning controls and workspace actions, are outside the scope of the visual changes.

| Home | Chat | Settings |
| :---: | :---: | :---: |
| ![Home](../images/home-glass-dark.png) | ![Chat](../images/chat-pro-glass-dark.png) | ![Settings](../images/settings-glass.png) |

## Build locally

Use JDK 25, Android SDK Platform 37.2 and the included Gradle Wrapper. The debug build targets ARM64 devices running Android 14 or later.

```sh
git clone https://github.com/HUIJUI-NEXT/Eta-hui-pro.git
cd Eta-hui-pro
./gradlew :app:assembleDebug
```

Windows PowerShell · `.\gradlew.bat :app:assembleDebug`

APK · `app/build/outputs/apk/debug/`

---

Eta © 2026 [蛮吉 (Mangi-11)](https://github.com/Mangi-11/Eta) · HUI Pro UI · HUIJUI-NEXT · 2026-12-30

[GNU GPL v3.0](../LICENSE) · [Third-party notices](THIRD_PARTY_NOTICES.md) · [Eta README](../README_EN.md)
