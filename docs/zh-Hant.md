# Eta HUI Pro · 開源介面版

[简体中文](../README.md) · **繁體中文** · [English](en.md) · [日本語](ja.md) · [Русский](ru.md) · [한국어](ko.md)

[![GNU GPL-3.0](https://img.shields.io/badge/License-GPL--3.0-4263C7)](../LICENSE) [![Eta 4.0.4](https://img.shields.io/badge/Eta-4.0.4-465270)](https://github.com/Mangi-11/Eta/tree/90e8f7316d2c44d7ee700db83f53b01c66cdad97) ![Android 14+](https://img.shields.io/badge/Android-14%2B-2A8667)

這個版本以官方 Eta 4.0.4 為基礎，加入 HUI Pro 的淺色與深色主題、半透明卡片、對話排版及側邊欄樣式。模型呼叫、工作執行、權限和儲存均沿用上游實作。

> 這份原始碼可建置 Eta 4.0.4 介面版。HUI Pro 額外功能的實作未收錄，無法用它重建完整的 4.0.8 安裝包。

[檢視 52 個檔案的介面差異](https://github.com/HUIJUI-NEXT/Eta-hui-pro/commit/5796ab59bab65a896e9b425bcbe9a5145c1c8c30) · [驗證方式與測試結果](UI-CHANGES.md) · [EtaCard.kt](../app/src/main/kotlin/io/github/mangi/eta/ui/components/EtaCard.kt)

## 介面設計參考

下圖展示 HUI Pro 的設計。桌布選擇、思考強度和工作區操作等完整互動不在移植範圍內。

| 首頁 | 對話 | 設定 |
| :---: | :---: | :---: |
| ![首頁](../images/home-glass-dark.png) | ![對話](../images/chat-pro-glass-dark.png) | ![設定](../images/settings-glass.png) |

## 本機建置

使用 JDK 25、Android SDK Platform 37.2 及專案內的 Gradle Wrapper。支援 Android 14 以上的 ARM64 裝置。

```sh
git clone https://github.com/HUIJUI-NEXT/Eta-hui-pro.git
cd Eta-hui-pro
./gradlew :app:assembleDebug
```

Windows PowerShell · `.\gradlew.bat :app:assembleDebug`

APK · `app/build/outputs/apk/debug/`

---

Eta © 2026 [蛮吉 (Mangi-11)](https://github.com/Mangi-11/Eta) · HUI Pro UI · HUIJUI-NEXT · 2026-12-30

[GNU GPL v3.0](../LICENSE) · [第三方聲明](THIRD_PARTY_NOTICES.md) · [Eta README](../README_EN.md)
