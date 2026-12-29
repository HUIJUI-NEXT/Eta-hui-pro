# Eta-hui-pro

![Eta-hui-pro 应用图标](images/app-icon.jpg)

Eta-hui-pro 是面向 Android 的 Eta 增强版，重点优化了专业对话、模型选择、思考强度、工作区权限、任务回顾和玻璃化界面。项目基于 [Eta](https://github.com/Mangi-11/Eta)，由 HUIJUI-NEXT 组织维护。

> 本仓库用于项目介绍、使用说明和界面截图。HUI 修改版 APK、签名材料、API 密钥和修改后的完整源码不会放在这里。上游项目仍由 [Mangi-11/Eta](https://github.com/Mangi-11/Eta) 维护，许可信息请参阅 [GNU GPL v3](https://github.com/Mangi-11/Eta/blob/main/LICENSE)。

## 语言

- [简体中文](README.md)
- [繁體中文](docs/zh-Hant.md)
- [English](docs/en.md)
- [日本語](docs/ja.md)
- [Русский](docs/ru.md)
- [한국어](docs/ko.md)

## 项目亮点

- 在当前对话内独立选择模型，不必跳转到模型供应商页面。
- 在当前对话内调整思考强度，点击思考滑动控件即可查看动态反馈。
- 模型选择和思考强度分别放置，避免误触和配置混淆。
- 每个会话可以单独选择权限。查看、工作区修改和完全访问分开管理。
- 任务完成后显示文件读取、修改和执行结果，方便复核工作过程。
- 支持代码展示、长行换行、复制和继续追问。
- 背景壁纸与玻璃卡片分开设置。壁纸作用于应用背景，卡片保持半透明玻璃效果。
- 应用启动后可以检查 GitHub 仓库版本。发现新版时显示更新提示，点击即可进入更新页。
- 支持 BYOK。用户自行填写服务商 API Key，费用和数据策略由对应服务商决定。

## 使用环境

- Android 14 或更高版本
- ARM64 设备
- 需要使用用户自己配置的模型服务商密钥

## 截图导览

下图按照从首页到更新提示的顺序排列。截图里的界面文字以中文为主，图片用于展示交互结构和视觉效果。

<table>
  <tr>
    <td><img src="images/home-glass-dark.png" alt="首页背景壁纸和玻璃卡片" width="260"></td>
    <td><img src="images/chat-pro-glass-dark.png" alt="专业对话页面" width="260"></td>
    <td><img src="images/chat-pro-details.png" alt="任务详情和回顾" width="260"></td>
  </tr>
  <tr>
    <td align="center">首页背景与玻璃卡片</td>
    <td align="center">专业对话工作区</td>
    <td align="center">任务详情和回顾</td>
  </tr>
  <tr>
    <td><img src="images/dock-model-dark.png" alt="独立模型选择面板" width="260"></td>
    <td><img src="images/dock-effort-dark.png" alt="思考强度滑动面板" width="260"></td>
    <td><img src="images/access-dark.png" alt="会话权限选择" width="260"></td>
  </tr>
  <tr>
    <td align="center">模型选择</td>
    <td align="center">思考强度</td>
    <td align="center">会话权限</td>
  </tr>
  <tr>
    <td><img src="images/code-wrapped.png" alt="代码长行换行显示" width="260"></td>
    <td><img src="images/settings-glass.png" alt="背景壁纸和玻璃样式设置" width="260"></td>
    <td><img src="images/update.png" alt="GitHub 新版本更新提示" width="260"></td>
  </tr>
  <tr>
    <td align="center">代码展示和换行</td>
    <td align="center">背景壁纸与玻璃样式</td>
    <td align="center">更新提示和更新页入口</td>
  </tr>
</table>

## 公开仓库的内容范围

这个仓库适合用来了解产品定位、界面结构和使用方式。发布内容包括多语言说明、截图、更新入口和反馈方式。构建产物、私有服务配置、密钥、签名文件和内部构建脚本保留在发布者的本地环境中。

## 当前发布

[Eta-hui-pro 4.0.8](https://github.com/HUIJUI-NEXT/Eta-hui-pro/releases/tag/v4.0.8) 的下载页只提供一个包含两个 APK 的压缩包和对应的 SHA256 校验文件。

## 反馈和交流

- [加入 QQ 交流群](https://qm.qq.com/q/8oz3e5ZfFe)
- [项目主页和赞助入口](https://huijui123neo.github.io/)
- 使用过程中发现问题，可以在仓库 Issue 中附上设备型号、Android 版本、应用版本和复现步骤。

## 组织和更新

仓库地址是 [HUIJUI-NEXT/Eta-hui-pro](https://github.com/HUIJUI-NEXT/Eta-hui-pro)。应用会检查该仓库的公开版本信息。检测到较新的版本后，应用显示更新提示，用户点击提示即可跳转到 GitHub 更新页查看版本说明。

## 许可说明

Eta-hui-pro 基于 Eta 项目。上游源码和 GPL v3 许可归上游项目所有。使用、修改和再发布时，请同时遵守上游仓库的许可文本和第三方服务商的使用条款。
