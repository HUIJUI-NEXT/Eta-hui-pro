# HUI Pro 界面改动记录

[返回首页](../README.md) · [查看完整界面差异](https://github.com/HUIJUI-NEXT/Eta-hui-pro/commit/5796ab59bab65a896e9b425bcbe9a5145c1c8c30)

2026 年 12 月 30 日，HUIJUI-NEXT 将 HUI Pro 的视觉样式移植到官方 Eta 4.0.4。下方两次提交将官方源码和界面修改分开，便于逐项复核。

| 阶段 | 可核对的内容 |
| --- | --- |
| [官方快照](https://github.com/Mangi-11/Eta/tree/90e8f7316d2c44d7ee700db83f53b01c66cdad97) | 上游提交 `90e8f7316d2c44d7ee700db83f53b01c66cdad97`，Git 根目录对象 `caabf16735e71b3dcc9e2c5b77e5ad47f95f4e6e` |
| [导入源码](https://github.com/HUIJUI-NEXT/Eta-hui-pro/commit/5ae38645bdb4b79a7b61be97267c32a46aff2f9e) | `app/`、`gradle/`、`scripts/`、Gradle 配置、版本和许可证与上游一致。中文介绍另存为 `README_UPSTREAM.md`。本次界面提交没有新增发布工作流，公开 Release 草稿由维护者手工管理。 |
| [界面改动](https://github.com/HUIJUI-NEXT/Eta-hui-pro/commit/5796ab59bab65a896e9b425bcbe9a5145c1c8c30) | 仅修改 `app/src/main/kotlin/io/github/mangi/eta/ui/` 下 52 个 Kotlin 文件，其中 51 个原有文件和 1 个新文件。新增 409 行，删除 213 行。 |

## 从哪里看起

- [EtaCard.kt](../app/src/main/kotlin/io/github/mangi/eta/ui/components/EtaCard.kt) 定义 22 dp 圆角、半透明底色、斜向高光和描边。34 个页面文件中有 85 处原有卡片改用该组件，点击事件仍交给原控件。
- [ChatMessageItem.kt](../app/src/main/kotlin/io/github/mangi/eta/ui/components/chat/ChatMessageItem.kt) 给用户消息增加主题色渐变，助手回复使用带高光的圆角容器。悬浮模式保留原有背景。
- [AgentChatInputBar.kt](../app/src/main/kotlin/io/github/mangi/eta/ui/components/chat/AgentChatInputBar.kt) 调整输入框内边距、最小高度和按钮样式。发送、停止、编辑仍沿用原有回调。
- [ConversationPanePanel.kt](../app/src/main/kotlin/io/github/mangi/eta/ui/components/pane/ConversationPanePanel.kt) 通过主题色图标、选中行底色和标题颜色标明当前对话。

## 自行复核

在本仓库的完整 Git 克隆中运行下列命令。第一条命令下载上游指定提交，第二条应当没有输出。最后两条分别显示文件统计和逐行差异。

```sh
git fetch --no-tags https://github.com/Mangi-11/Eta.git 90e8f7316d2c44d7ee700db83f53b01c66cdad97
git diff --exit-code 90e8f7316d2c44d7ee700db83f53b01c66cdad97 5ae38645bdb4b79a7b61be97267c32a46aff2f9e -- app gradle scripts gradlew gradlew.bat build.gradle.kts settings.gradle.kts gradle.properties version.properties LICENSE
git diff --stat 5ae38645bdb4b79a7b61be97267c32a46aff2f9e 5796ab59bab65a896e9b425bcbe9a5145c1c8c30
git diff 5ae38645bdb4b79a7b61be97267c32a46aff2f9e 5796ab59bab65a896e9b425bcbe9a5145c1c8c30 -- app/src/main/kotlin/io/github/mangi/eta/ui
```

## 验证结果

在同一台 Windows 构建机上分别运行官方快照和界面版的 `:app:testDebugUnitTest`。界面版另通过了 `:app:assembleDebug`。

| 测试范围 | 通过 | 失败 | 跳过 |
| --- | ---: | ---: | ---: |
| 界面版 `io.github.mangi.eta.ui` | 553 | 0 | 0 |
| 界面版全部单元测试 | 2,480 | 99 | 2 |
| 官方 Eta 快照全部单元测试 | 2,480 | 99 | 2 |

两次失败的测试名称逐项一致，涉及终端、路径、模型配置等。例如部分用例依赖 Windows 环境中不存在的 `/bin/sh`。以上记录只对应这次公开的界面版，未做真机验证。
