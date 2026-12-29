**Languages**  [简体中文](../README.md) · [繁體中文](zh-Hant.md) · [English](en.md) · [日本語](ja.md) · [Русский](ru.md) · [한국어](ko.md)

# Eta-hui-pro

Eta-hui-pro is an enhanced Android client built on [Eta](https://github.com/Mangi-11/Eta) and maintained by the HUIJUI-NEXT organization. It focuses on professional conversations, clear model controls, reasoning effort feedback, workspace permissions, task reviews, and a background with translucent glass cards.

This repository contains the project overview, usage notes, multilingual documentation, and screenshots. It does not publish the HUI APK, API keys, signing files, or the complete modified source tree. The upstream project and license are available at [Mangi-11/Eta](https://github.com/Mangi-11/Eta) and [GNU GPL v3](https://github.com/Mangi-11/Eta/blob/main/LICENSE).

## Requirements

- Android 14 or later
- An ARM64 device
- An API key configured by the user for the selected model provider

## Professional conversations

The professional conversation view keeps the work request, model controls, permissions, and task state in one place. Model selection and reasoning effort are separate controls. Tapping the model control opens the model list. Tapping the reasoning slider changes the effort level and shows live visual feedback. Neither control redirects to the provider screen.

The available models, effort levels, and request parameters are determined by the selected provider. The application does not promise a model that the provider does not expose.

## Workspace permissions and task review

Permissions can be chosen per conversation.

| Permission | Intended use |
| --- | --- |
| View only | Read and analyze files without modifying the workspace |
| Workspace changes | Edit files inside the selected workspace |
| Full access | Use only for a task that has been explicitly trusted |

After a task finishes, the conversation can show which files were read, changed, or used during the task. This makes it easier to review the result and ask for a focused follow-up.

## Background wallpaper and glass cards

The wallpaper belongs to the application background. Glass cards belong to content containers. They are configured separately, so changing the wallpaper does not turn the cards into opaque image panels. The cards keep translucent surfaces, rounded corners, and background blur while preserving readable text and controls.

## BYOK and data responsibility

Eta-hui-pro uses a BYOK model. The user supplies the provider API key. Pricing, request logging, retention, and model behavior are governed by the selected provider. Never place an API key in a screenshot, issue, or public message.

## GitHub update notification

The app checks the public version information at [HUIJUI-NEXT/Eta-hui-pro](https://github.com/HUIJUI-NEXT/Eta-hui-pro). When a newer version is found, the app shows an update notice. Selecting the notice opens the GitHub update page so the user can read what changed.

## Screenshot guide

The screenshots mainly show a Simplified Chinese interface. They document the layout and interaction structure. The update notice uses demonstration data.

<table>
  <tr>
    <td><img src="../images/home-glass-dark.png" alt="Home background wallpaper and glass cards" width="260"></td>
    <td><img src="../images/chat-pro-glass-dark.png" alt="Professional conversation view" width="260"></td>
    <td><img src="../images/chat-pro-details.png" alt="Task details and review" width="260"></td>
  </tr>
  <tr>
    <td align="center">Home background and glass cards</td>
    <td align="center">Professional conversation</td>
    <td align="center">Task details and review</td>
  </tr>
  <tr>
    <td><img src="../images/dock-model-dark.png" alt="Independent model selection panel" width="260"></td>
    <td><img src="../images/dock-effort-dark.png" alt="Reasoning effort slider" width="260"></td>
    <td><img src="../images/access-dark.png" alt="Conversation permission selection" width="260"></td>
  </tr>
  <tr>
    <td align="center">Model selection</td>
    <td align="center">Reasoning effort</td>
    <td align="center">Conversation permissions</td>
  </tr>
  <tr>
    <td><img src="../images/code-wrapped.png" alt="Wrapped long code lines" width="260"></td>
    <td><img src="../images/settings-glass.png" alt="Wallpaper and glass style settings" width="260"></td>
    <td><img src="../images/update.png" alt="GitHub update notice" width="260"></td>
  </tr>
  <tr>
    <td align="center">Code presentation and wrapping</td>
    <td align="center">Wallpaper and glass style</td>
    <td align="center">Update notice and update page</td>
  </tr>
</table>

## Feedback and license

- [Join the QQ group](https://qm.qq.com/q/8oz3e5ZfFe)
- [Project page and sponsorship](https://huijui123neo.github.io/)
- When reporting a problem, include the device model, Android version, app version, and reproduction steps.

Eta-hui-pro is based on Eta. Any use, modification, or redistribution must follow the upstream GPL v3 license and the terms of the selected model provider.

---

**Languages**  [简体中文](../README.md) · [繁體中文](zh-Hant.md) · [English](en.md) · [日本語](ja.md) · [Русский](ru.md) · [한국어](ko.md)
