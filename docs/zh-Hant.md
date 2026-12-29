**語言**  [简体中文](../README.md) · [繁體中文](zh-Hant.md) · [English](en.md) · [日本語](ja.md) · [Русский](ru.md) · [한국어](ko.md)

# Eta-hui-pro

Eta-hui-pro 是以 [Eta](https://github.com/Mangi-11/Eta) 為基礎的 Android 增強版，由 HUIJUI-NEXT 組織維護。它把專業對話、模型切換、思考強度、工作區權限、任務回顧，以及背景壁紙和玻璃卡片整理成一套更清楚的操作流程。

本倉庫提供多語言介紹、使用說明和截圖。HUI 版 APK、API Key、簽名檔和修改後的完整原始碼不會放在公開倉庫。上游專案的原始碼和授權請參閱 [Mangi-11/Eta](https://github.com/Mangi-11/Eta) 及 [GNU GPL v3](https://github.com/Mangi-11/Eta/blob/main/LICENSE)。

## 適用環境

- Android 14 或更新版本
- ARM64 裝置
- 由使用者自行設定模型服務商 API Key

## 專業對話

專業對話畫面把工作內容、模型選擇和任務狀態集中在同一個會話中。模型選擇和思考強度是兩個獨立的操作入口。點擊模型按鈕只會打開模型面板，點擊思考強度滑動控件才會調整思考級別，兩者不會互相跳轉。

思考強度滑動控件會用動態反馈表達目前檔位。實際可用的模型、檔位和參數仍由所選服務商決定，應以服務商的回應為準。

## 權限與任務回顧

每個會話可以分開設定工作區權限。

| 權限 | 用途 |
| --- | --- |
| 僅檢視 | 讀取和分析檔案，避免修改工作區 |
| 工作區修改 | 允許在指定工作區內修改檔案 |
| 完整存取 | 只在明確信任任務時使用 |

任務結束後可以查看檔案讀取、修改和執行結果。這有助於確認模型做過哪些操作，也方便在下一輪對話中提出更精準的追問。

## 背景壁紙與玻璃卡片

背景壁紙屬於整個應用背景設定，玻璃卡片則屬於內容容器的視覺樣式。兩者分開處理，設定壁紙時不會把玻璃卡片改成不透明圖片。卡片保留半透明、圓角和背景模糊效果，文字和按鈕仍維持可讀性。

## BYOK 與資料責任

Eta-hui-pro 採用 BYOK。使用者自行輸入服務商 API Key，模型費用、請求記錄和資料保留政策由對應服務商決定。請勿把 API Key 放進截圖、Issue 或公開貼文中。

## GitHub 更新提醒

應用會檢查 [HUIJUI-NEXT/Eta-hui-pro](https://github.com/HUIJUI-NEXT/Eta-hui-pro) 的公開版本資訊。當偵測到較新版本時，應用會顯示更新提醒。點擊提醒即可跳轉到 GitHub 更新頁查看版本內容。

## 截圖導覽

圖片中的介面文字以簡體中文為主，目的是展示功能結構和視覺效果。更新提示截圖使用示範資料。

<table>
  <tr>
    <td><img src="../images/home-glass-dark.png" alt="首頁背景壁紙與玻璃卡片" width="260"></td>
    <td><img src="../images/chat-pro-glass-dark.png" alt="專業對話頁面" width="260"></td>
    <td><img src="../images/chat-pro-details.png" alt="任務詳情與回顧" width="260"></td>
  </tr>
  <tr>
    <td align="center">首頁背景與玻璃卡片</td>
    <td align="center">專業對話工作區</td>
    <td align="center">任務詳情與回顧</td>
  </tr>
  <tr>
    <td><img src="../images/dock-model-dark.png" alt="獨立模型選擇面板" width="260"></td>
    <td><img src="../images/dock-effort-dark.png" alt="思考強度滑動面板" width="260"></td>
    <td><img src="../images/access-dark.png" alt="會話權限選擇" width="260"></td>
  </tr>
  <tr>
    <td align="center">模型選擇</td>
    <td align="center">思考強度</td>
    <td align="center">會話權限</td>
  </tr>
  <tr>
    <td><img src="../images/code-wrapped.png" alt="程式碼長行換行顯示" width="260"></td>
    <td><img src="../images/settings-glass.png" alt="背景壁紙與玻璃樣式設定" width="260"></td>
    <td><img src="../images/update.png" alt="GitHub 新版本更新提醒" width="260"></td>
  </tr>
  <tr>
    <td align="center">程式碼展示與換行</td>
    <td align="center">背景壁紙與玻璃樣式</td>
    <td align="center">更新提醒與更新頁入口</td>
  </tr>
</table>

## 交流與授權

- [加入 QQ 群](https://qm.qq.com/q/8oz3e5ZfFe)
- [專案首頁與贊助入口](https://huijui123neo.github.io/)
- 問題回報時，請附上裝置型號、Android 版本、應用版本和重現步驟。

Eta-hui-pro 基於 Eta 專案。使用、修改和再發布時，請同時遵守上游 GPL v3 授權和第三方服務商的使用條款。

---

**語言**  [简体中文](../README.md) · [繁體中文](zh-Hant.md) · [English](en.md) · [日本語](ja.md) · [Русский](ru.md) · [한국어](ko.md)
