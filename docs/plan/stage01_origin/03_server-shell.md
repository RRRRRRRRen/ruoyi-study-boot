## 阶段一 · 起盘：骨架与容器

### 功能分支：`origin/server-shell`

作用：建立真正的应用入口。

| 序号 | commit                                                                           | 当前功能                        | 解决问题            | 下一步 / 新问题         |
|----|----------------------------------------------------------------------------------|-----------------------------|-----------------|-------------------|
| 1  | `feat(origin/server-shell): create server module and application main class`     | 创建 `server` 模块和启动类          | 工程第一次拥有启动入口     | 扫描策略还没定           |
| 2  | `feat(origin/server-shell): configure base package scanning strategy`            | 定义基础包扫描规则                   | 为 module 自动装配打底 | 基础配置文件还没有         |
| 3  | `feat(origin/server-shell): add base application yaml`                           | 增加基础 `application.yaml`     | 应用有最小配置入口       | 本地 profile 还没建立   |
| 4  | `feat(origin/server-shell): add local profile yaml`                              | 增加 `application-local.yaml` | 本地开发环境具备挂载点     | 日志体系还没建立          |
| 5  | `feat(origin/server-shell): add logback baseline configuration`                  | 增加日志配置基线                    | 本地调试与后续排错有共同出口  | 目前只能起壳，还没有 Web 能力 |
| 6  | `test(origin/server-shell): verify spring boot app can start with empty modules` | 增加最小启动验证                    | 确认骨架不是假成功       | 下一步进入公共协议阶段       |
