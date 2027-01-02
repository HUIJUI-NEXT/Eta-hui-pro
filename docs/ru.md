# Eta HUI Pro · Версия с открытым кодом интерфейса

[简体中文](../README.md) · [繁體中文](zh-Hant.md) · [English](en.md) · [日本語](ja.md) · **Русский** · [한국어](ko.md)

[![GNU GPL-3.0](https://img.shields.io/badge/License-GPL--3.0-4263C7)](../LICENSE) [![Eta 4.0.4](https://img.shields.io/badge/Eta-4.0.4-465270)](https://github.com/Mangi-11/Eta/tree/90e8f7316d2c44d7ee700db83f53b01c66cdad97) ![Android 14+](https://img.shields.io/badge/Android-14%2B-2A8667)

В официальную кодовую базу Eta 4.0.4 перенесены светлая и тёмная палитры HUI Pro, полупрозрачные карточки, оформление чата и боковой панели. Вызовы моделей, выполнение задач, управление разрешениями и хранение данных остались такими же, как в Eta.

> Из этого репозитория можно собрать Eta 4.0.4 с изменённым интерфейсом. Реализация дополнительных функций HUI Pro сюда не входит, поэтому воспроизвести полные APK версии 4.0.8 из этих исходников нельзя.

[Изменения интерфейса в 52 файлах](https://github.com/HUIJUI-NEXT/Eta-hui-pro/commit/5796ab59bab65a896e9b425bcbe9a5145c1c8c30) · [Проверка и результаты тестов](UI-CHANGES.md) · [EtaCard.kt](../app/src/main/kotlin/io/github/mangi/eta/ui/components/EtaCard.kt)

## Интерфейс v5.2.0

На снимках показана стандартная версия Eta HUI Pro v5.2.0. Нажмите на изображение, чтобы увеличить его. В версии 4.0.4 из этого репозитория этих плагинов нет.

<table>
  <tr>
    <td width="25%" align="center"><a href="../images/v5.2.0/plugin-center.png"><img src="../images/v5.2.0/plugin-center.png" alt="Плагины"></a></td>
    <td width="25%" align="center"><a href="../images/v5.2.0/image-creator.png"><img src="../images/v5.2.0/image-creator.png" alt="Генерация изображений"></a></td>
    <td width="25%" align="center"><a href="../images/v5.2.0/video-creator.png"><img src="../images/v5.2.0/video-creator.png" alt="Генерация видео"></a></td>
    <td width="25%" align="center"><a href="../images/v5.2.0/plugin-center-glass.png"><img src="../images/v5.2.0/plugin-center-glass.png" alt="Стеклянная тема"></a></td>
  </tr>
  <tr>
    <td align="center">Плагины</td>
    <td align="center">Генерация изображений</td>
    <td align="center">Генерация видео</td>
    <td align="center">Стеклянная тема</td>
  </tr>
</table>

## Примеры оформления

На изображениях показан дизайн HUI Pro. Некоторые элементы, включая выбор обоев, настройку глубины рассуждений и операции с рабочей областью, показаны только для иллюстрации.

| Главный экран | Чат | Настройки |
| :---: | :---: | :---: |
| ![Главный экран](../images/home-glass-dark.png) | ![Чат](../images/chat-pro-glass-dark.png) | ![Настройки](../images/settings-glass.png) |

## Локальная сборка

Потребуются JDK 25, Android SDK Platform 37.2 и Gradle Wrapper из репозитория. Сборка предназначена для устройств ARM64 с Android 14 или новее.

```sh
git clone https://github.com/HUIJUI-NEXT/Eta-hui-pro.git
cd Eta-hui-pro
./gradlew :app:assembleDebug
```

Windows PowerShell · `.\gradlew.bat :app:assembleDebug`

APK · `app/build/outputs/apk/debug/`

---

Eta © 2026 [蛮吉 (Mangi-11)](https://github.com/Mangi-11/Eta) · HUI Pro UI · HUIJUI-NEXT · 2026-12-30

[GNU GPL v3.0](../LICENSE) · [Лицензии сторонних компонентов](THIRD_PARTY_NOTICES.md) · [Eta README](../README_EN.md)
