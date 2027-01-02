# Eta HUI Pro · 오픈 소스 UI 버전

[简体中文](../README.md) · [繁體中文](zh-Hant.md) · [English](en.md) · [日本語](ja.md) · [Русский](ru.md) · **한국어**

[![GNU GPL-3.0](https://img.shields.io/badge/License-GPL--3.0-4263C7)](../LICENSE) [![Eta 4.0.4](https://img.shields.io/badge/Eta-4.0.4-465270)](https://github.com/Mangi-11/Eta/tree/90e8f7316d2c44d7ee700db83f53b01c66cdad97) ![Android 14+](https://img.shields.io/badge/Android-14%2B-2A8667)

공식 Eta 4.0.4에 HUI Pro의 라이트·다크 테마, 반투명 카드, 대화 레이아웃과 사이드바 스타일을 적용했습니다. 모델 호출, 작업 실행, 권한 관리와 데이터 저장은 기존 Eta 구현을 그대로 사용합니다.

> 이 저장소에서 빌드할 수 있는 버전은 UI를 변경한 Eta 4.0.4입니다. HUI Pro의 추가 기능 구현은 포함하지 않아 전체 4.0.8 APK를 재현할 수 없습니다.

[UI 파일 52개의 변경 사항 보기](https://github.com/HUIJUI-NEXT/Eta-hui-pro/commit/5796ab59bab65a896e9b425bcbe9a5145c1c8c30) · [검증 방법과 테스트 결과](UI-CHANGES.md) · [EtaCard.kt](../app/src/main/kotlin/io/github/mangi/eta/ui/components/EtaCard.kt)

## v5.2.0 화면 미리보기

Eta HUI Pro v5.2.0 표준판의 화면입니다. 이미지를 누르면 크게 볼 수 있습니다. 이 저장소의 4.0.4 UI 버전에는 해당 플러그인이 포함되어 있지 않습니다.

<table>
  <tr>
    <td width="25%" align="center"><a href="../images/v5.2.0/plugin-center.png"><img src="../images/v5.2.0/plugin-center.png" alt="플러그인 센터"></a></td>
    <td width="25%" align="center"><a href="../images/v5.2.0/image-creator.png"><img src="../images/v5.2.0/image-creator.png" alt="AI 이미지 생성"></a></td>
    <td width="25%" align="center"><a href="../images/v5.2.0/video-creator.png"><img src="../images/v5.2.0/video-creator.png" alt="AI 동영상 생성"></a></td>
    <td width="25%" align="center"><a href="../images/v5.2.0/plugin-center-glass.png"><img src="../images/v5.2.0/plugin-center-glass.png" alt="글래스 테마"></a></td>
  </tr>
  <tr>
    <td align="center">플러그인 센터</td>
    <td align="center">AI 이미지 생성</td>
    <td align="center">AI 동영상 생성</td>
    <td align="center">글래스 테마</td>
  </tr>
</table>

## 디자인 참고 이미지

아래 이미지는 HUI Pro의 디자인을 보여 줍니다. 배경 화면 선택, 추론 강도 조절, 작업 공간 조작 등 일부 기능은 이번 UI 이식 범위에 포함되지 않습니다.

| 홈 | 대화 | 설정 |
| :---: | :---: | :---: |
| ![홈](../images/home-glass-dark.png) | ![대화](../images/chat-pro-glass-dark.png) | ![설정](../images/settings-glass.png) |

## 로컬 빌드

JDK 25, Android SDK Platform 37.2와 저장소에 포함된 Gradle Wrapper를 사용하세요. Android 14 이상을 실행하는 ARM64 기기를 지원합니다.

```sh
git clone https://github.com/HUIJUI-NEXT/Eta-hui-pro.git
cd Eta-hui-pro
./gradlew :app:assembleDebug
```

Windows PowerShell · `.\gradlew.bat :app:assembleDebug`

APK · `app/build/outputs/apk/debug/`

---

Eta © 2026 [蛮吉 (Mangi-11)](https://github.com/Mangi-11/Eta) · HUI Pro UI · HUIJUI-NEXT · 2026-12-30

[GNU GPL v3.0](../LICENSE) · [타사 라이선스](THIRD_PARTY_NOTICES.md) · [Eta README](../README_EN.md)
