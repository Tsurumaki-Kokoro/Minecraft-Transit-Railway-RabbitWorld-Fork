# RabbitWorld MTR

面向 RabbitWorld 整合包和服务器维护的 [Minecraft Transit Railway](https://github.com/Minecraft-Transit-Railway/Minecraft-Transit-Railway) fork。基于上游 MTR 4.1.0-beta.2，在 Minecraft 1.21.1 上维护 NeoForge 构建，重点改进线路图、车厂排班和站台设施。

[![NeoForge 1.21.1 构建](https://github.com/Tsurumaki-Kokoro/Minecraft-Transit-Railway-RabbitWorld-Fork/actions/workflows/build.yml/badge.svg?branch=1.21)](https://github.com/Tsurumaki-Kokoro/Minecraft-Transit-Railway-RabbitWorld-Fork/actions/workflows/build.yml?query=branch%3A1.21)

[下载最新版本](https://github.com/Tsurumaki-Kokoro/Minecraft-Transit-Railway-RabbitWorld-Fork/releases/latest) · [使用与运行](docs/RUNNING.md) · [从源码构建](docs/BUILD.md) · [报告问题](https://github.com/Tsurumaki-Kokoro/Minecraft-Transit-Railway-RabbitWorld-Fork/issues)

## 下载与安装

| 项目 | 要求 |
| --- | --- |
| Minecraft | 1.21.1 |
| 模组加载器 | NeoForge 21.1 系列，CI 使用 21.1.233 |
| Java 运行环境 | Java 21 |

1. 从 [GitHub Releases](https://github.com/Tsurumaki-Kokoro/Minecraft-Transit-Railway-RabbitWorld-Fork/releases) 下载 `MTR-neoforge-*.jar`。
2. 将 JAR 放入客户端或服务端的 `mods` 目录。已有 MTR 时，先移出旧 JAR，以免同一个模组 ID 被加载两次。
3. 联机时，客户端与服务端使用同一发行版。

RabbitWorld 的发布标签独立于上游版本。例如 `rabbitworld-v0.5.0` 对应模组内部版本 `4.1.0-beta.2.rabbitworld.5`。详细变更见各版本发布说明。

## 和上游相比有哪些变化

- **线路图**支持共线区段合并和多次分岔。短支线可以提前收尾，横竖版站名与换乘文字更易读。
- **车厂排班**可以一键清空当前模式的时刻表，支持现实时间和游戏时间。
- **运行与渲染**修复了电梯渲染、半高站台门斜边和立即发车的跨日计算。
- **首次启动**默认跳过 MTR 警告页倒计时，可在 `config/mtr.json` 中恢复。

基础玩法和站台搭建见 [MTR Wiki](https://wiki.minecrafttransitrailway.com/start)，扩展模组与资源包见 [MTR 扩展目录](https://addons.minecrafttransitrailway.com/)。

## 分支与贡献

- [`1.21`](https://github.com/Tsurumaki-Kokoro/Minecraft-Transit-Railway-RabbitWorld-Fork/tree/1.21) 是 NeoForge 1.21.1 的维护分支。GitHub Actions 从这里构建发布产物，相关 PR 也应以它为目标。
- [`master`](https://github.com/Tsurumaki-Kokoro/Minecraft-Transit-Railway-RabbitWorld-Fork/tree/master) 保留旧版 MTR 4.0.5 源码。

反馈问题时，请附上 RabbitWorld 版本、NeoForge 版本、复现步骤和相关日志。PR 请注明验证结果，涉及界面或渲染的改动可附截图。

## 从源码构建

准备 Git、PowerShell 7 和 Node.js 24。设置 `JAVA_HOME` 指向 JDK 25，`JAVA21_HOME` 指向 JDK 21，然后在仓库根目录运行：

```powershell
pwsh -File gradle/build-neoforge.ps1
```

脚本会构建固定版本的 Transport Simulation Core、生成网页和配置源码、运行测试，并把 JAR 输出到 `build/release/`。离线构建和其他细节见 [构建指南](docs/BUILD.md)。

开发文档：[架构](docs/ARCHITECTURE.md) · [API](docs/API.md) · [Schema](docs/SCHEMA.md) · [性能](docs/PERFORMANCE.md) · [迁移](docs/MIGRATIONS.md) · [开发进度](docs/PENDING.md)。

## 致谢与许可证

感谢 Jonathan Ho 和 [Minecraft Transit Railway 上游贡献者](https://github.com/Minecraft-Transit-Railway/Minecraft-Transit-Railway/graphs/contributors)。本项目沿用 [MIT 许可证](LICENSE)，随模组分发的 Noto 和[正風毛筆字體](https://github.com/max32002/masafont)采用 [SIL Open Font License](https://openfontlicense.org/)。
