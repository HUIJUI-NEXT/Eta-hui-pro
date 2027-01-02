<div align="center">
  <img src="images/app-icon.jpg" width="100" alt="Eta HUI Pro">
  <h1>Eta HUI Pro</h1>
  <p>基于 Android 原生助手 Eta 的开源界面版</p>
  <p>
    <a href="LICENSE"><img alt="GNU GPL-3.0" src="https://img.shields.io/badge/License-GPL--3.0-4263C7"></a>
    <a href="https://github.com/Mangi-11/Eta/tree/90e8f7316d2c44d7ee700db83f53b01c66cdad97"><img alt="Upstream Eta 4.0.4" src="https://img.shields.io/badge/Eta-4.0.4-465270"></a>
    <img alt="Android 14 and up" src="https://img.shields.io/badge/Android-14%2B-2A8667?logo=android&amp;logoColor=white">
    <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-2.5.0-7754BF?logo=kotlin&amp;logoColor=white">
    <a href="app/src/main/kotlin/io/github/mangi/eta/ui"><img alt="Jetpack Compose" src="https://img.shields.io/badge/Jetpack-Compose-3565B3?logo=jetpackcompose&amp;logoColor=white"></a>
  </p>
  <p><b>简体中文</b> · <a href="docs/zh-Hant.md">繁體中文</a> · <a href="docs/en.md">English</a> · <a href="docs/ja.md">日本語</a> · <a href="docs/ru.md">Русский</a> · <a href="docs/ko.md">한국어</a></p>
</div>

本仓库由 HUIJUI-NEXT 维护。我们在 [Mangi-11/Eta 4.0.4](https://github.com/Mangi-11/Eta/tree/90e8f7316d2c44d7ee700db83f53b01c66cdad97) 的基础上，移植了 HUI Pro 的主题、玻璃卡片、对话排版与侧栏样式。模型调用、任务执行、权限管理和数据存储沿用上游实现。

**从这里构建得到的是 Eta 4.0.4 界面版。** HUI Pro 的额外功能实现不在本仓库中，这份代码无法复现完整 4.0.8 安装包。

[查看 52 个界面文件的改动](https://github.com/HUIJUI-NEXT/Eta-hui-pro/commit/5796ab59bab65a896e9b425bcbe9a5145c1c8c30) · [核对源码与测试结果](docs/UI-CHANGES.md) · [阅读上游说明](README_UPSTREAM.md)

## v5.2.0 界面预览

这四张图来自 Eta HUI Pro v5.2.0 标准版。点击可查看大图。仓库里的 4.0.4 界面版不包含这些插件。

<table>
  <tr>
    <td width="25%" align="center"><a href="images/v5.2.0/plugin-center.png"><img src="images/v5.2.0/plugin-center.png" alt="插件中心"></a></td>
    <td width="25%" align="center"><a href="images/v5.2.0/image-creator.png"><img src="images/v5.2.0/image-creator.png" alt="AI 生图"></a></td>
    <td width="25%" align="center"><a href="images/v5.2.0/video-creator.png"><img src="images/v5.2.0/video-creator.png" alt="AI 视频"></a></td>
    <td width="25%" align="center"><a href="images/v5.2.0/plugin-center-glass.png"><img src="images/v5.2.0/plugin-center-glass.png" alt="玻璃主题"></a></td>
  </tr>
  <tr>
    <td align="center">插件中心</td>
    <td align="center">AI 生图</td>
    <td align="center">AI 视频</td>
    <td align="center">玻璃主题</td>
  </tr>
</table>

## 界面设计

<table>
  <tr>
    <td width="33%"><img src="images/home-glass-dark.png" alt="深色首页的标题与快捷卡片"></td>
    <td width="33%"><img src="images/chat-pro-glass-dark.png" alt="对话消息层次和底部输入栏"></td>
    <td width="33%"><img src="images/settings-glass.png" alt="浅色设置页和圆角分组"></td>
  </tr>
  <tr>
    <td align="center">首页 · 标题与留白</td>
    <td align="center">对话 · 消息与输入栏</td>
    <td align="center">设置 · 玻璃卡片</td>
  </tr>
</table>

以上是 HUI Pro 原有的界面设计参考图。图中的壁纸选取、思考控制和工作区操作等完整交互不在本次移植范围内。公开版采用渐变背景和半透明卡片。

| 界面 | 可直接查看的实现 |
| --- | --- |
| 主题与背景 | [深浅色板](app/src/main/kotlin/io/github/mangi/eta/ui/app/AgentAppTheme.kt) · [页面背景](app/src/main/kotlin/io/github/mangi/eta/ui/components/ScaffoldPage.kt) |
| 玻璃卡片 | [圆角、半透明底色与渐变描边](app/src/main/kotlin/io/github/mangi/eta/ui/components/EtaCard.kt) · [设置分组](app/src/main/kotlin/io/github/mangi/eta/ui/screens/settings/SettingsScreen.kt) |
| 对话 | [消息气泡与回复卡片](app/src/main/kotlin/io/github/mangi/eta/ui/components/chat/ChatMessageItem.kt) · [输入栏与发送按钮](app/src/main/kotlin/io/github/mangi/eta/ui/components/chat/AgentChatInputBar.kt) |
| 侧栏 | [快捷入口、分组和选中状态](app/src/main/kotlin/io/github/mangi/eta/ui/components/pane/ConversationPanePanel.kt) |

## 本地构建

使用 JDK 25、Android SDK Platform 37.2 和仓库自带的 Gradle Wrapper。调试包适用于 Android 14 及以上的 ARM64 设备。首次构建需要联网下载依赖。

```sh
git clone https://github.com/HUIJUI-NEXT/Eta-hui-pro.git
cd Eta-hui-pro
./gradlew :app:assembleDebug
```

Windows PowerShell 使用 `.\gradlew.bat :app:assembleDebug`。生成的调试包位于 `app/build/outputs/apk/debug/`。本地构建无需 HUI Pro 的发布证书。

## 来源与许可

Eta © 2026 [蛮吉（Mangi-11）](https://github.com/Mangi-11)。HUIJUI-NEXT 于 2026 年 12 月 30 日移植界面样式。公开代码采用 [GNU GPL v3.0](LICENSE)，第三方组件保留各自的许可与声明。

[上游中文说明](README_UPSTREAM.md) · [Upstream English README](README_EN.md) · [第三方声明](docs/THIRD_PARTY_NOTICES.md) · [终端原生组件](docs/TERMINAL_NATIVE.md)
