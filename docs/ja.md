# Eta HUI Pro · オープンソース UI 版

[简体中文](../README.md) · [繁體中文](zh-Hant.md) · [English](en.md) · **日本語** · [Русский](ru.md) · [한국어](ko.md)

[![GNU GPL-3.0](https://img.shields.io/badge/License-GPL--3.0-4263C7)](../LICENSE) [![Eta 4.0.4](https://img.shields.io/badge/Eta-4.0.4-465270)](https://github.com/Mangi-11/Eta/tree/90e8f7316d2c44d7ee700db83f53b01c66cdad97) ![Android 14+](https://img.shields.io/badge/Android-14%2B-2A8667)

公式の Eta 4.0.4 に、HUI Pro のライト・ダークテーマ、半透明のカード、チャットのレイアウト、サイドバーの配色を移植しました。モデルの呼び出し、タスク実行、権限管理、データ保存には上流の実装を使用しています。

> ここでビルドできるのは Eta 4.0.4 の UI 版です。HUI Pro 独自の追加機能は含まれないため、完全版 4.0.8 の APK は再現できません。

[UI の変更点を見る（52 ファイル）](https://github.com/HUIJUI-NEXT/Eta-hui-pro/commit/5796ab59bab65a896e9b425bcbe9a5145c1c8c30) · [検証方法とテスト結果](UI-CHANGES.md) · [EtaCard.kt](../app/src/main/kotlin/io/github/mangi/eta/ui/components/EtaCard.kt)

## v5.2.0 画面プレビュー

Eta HUI Pro v5.2.0 標準版の画面です。画像をクリックすると拡大できます。このリポジトリの 4.0.4 UI 版には、これらのプラグインは含まれていません。

<table>
  <tr>
    <td width="25%" align="center"><a href="../images/v5.2.0/plugin-center.png"><img src="../images/v5.2.0/plugin-center.png" alt="プラグイン一覧"></a></td>
    <td width="25%" align="center"><a href="../images/v5.2.0/image-creator.png"><img src="../images/v5.2.0/image-creator.png" alt="AI 画像生成"></a></td>
    <td width="25%" align="center"><a href="../images/v5.2.0/video-creator.png"><img src="../images/v5.2.0/video-creator.png" alt="AI 動画生成"></a></td>
    <td width="25%" align="center"><a href="../images/v5.2.0/plugin-center-glass.png"><img src="../images/v5.2.0/plugin-center-glass.png" alt="ガラステーマ"></a></td>
  </tr>
  <tr>
    <td align="center">プラグイン一覧</td>
    <td align="center">AI 画像生成</td>
    <td align="center">AI 動画生成</td>
    <td align="center">ガラステーマ</td>
  </tr>
</table>

## デザイン例

画像は HUI Pro のデザイン資料です。壁紙の選択、推論強度の調整、ワークスペース操作など、画像内の一部の機能は移植の対象外です。

| ホーム | チャット | 設定 |
| :---: | :---: | :---: |
| ![ホーム](../images/home-glass-dark.png) | ![チャット](../images/chat-pro-glass-dark.png) | ![設定](../images/settings-glass.png) |

## ローカルビルド

JDK 25、Android SDK Platform 37.2、同梱の Gradle Wrapper を使用します。Android 14 以降の ARM64 端末に対応しています。

```sh
git clone https://github.com/HUIJUI-NEXT/Eta-hui-pro.git
cd Eta-hui-pro
./gradlew :app:assembleDebug
```

Windows PowerShell · `.\gradlew.bat :app:assembleDebug`

APK · `app/build/outputs/apk/debug/`

---

Eta © 2026 [蛮吉 (Mangi-11)](https://github.com/Mangi-11/Eta) · HUI Pro UI · HUIJUI-NEXT · 2026-12-30

[GNU GPL v3.0](../LICENSE) · [第三者のライセンス](THIRD_PARTY_NOTICES.md) · [Eta README](../README_EN.md)
