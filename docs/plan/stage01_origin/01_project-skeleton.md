## 阶段一 · 起盘：骨架与容器

### 阶段目标

让空目录先变成一个"像这个项目"的工程，而不是先写业务。

### 功能分支：`origin/project-skeleton`

作用：先把工程边界立起来。

| 序号 | commit                                                                                     | 当前功能            | 解决问题            | 下一步 / 新问题               |
|----|--------------------------------------------------------------------------------------------|-----------------|-----------------|-------------------------|
| 1  | `chore(origin/project-skeleton): init empty repository with .gitignore and root README`    | 创建空仓库基础文件       | 项目从空目录进入可维护仓库状态 | 还没有构建系统，下一步建立聚合工程       |
| 2  | `build(origin/project-skeleton): create root pom as aggregator only`                       | 创建根聚合 `pom.xml` | 后续模块有统一挂载点      | 模块目录还不存在，下一步补模块目录       |
| 3  | `chore(origin/project-skeleton): create framework server system infra bpm directories`     | 创建五个核心模块目录      | 架构边界可视化         | 模块还没有各自 pom，下一步增加模块 pom |
| 4  | `build(origin/project-skeleton): add placeholder poms for core modules`                    | 为五个模块增加最小 pom   | 聚合工程第一次可识别所有模块  | 包名和目录规范未文档化，下一步写模块职责规范  |
| 5  | `docs(origin/project-skeleton): document module responsibilities and dependency direction` | 记录模块职责与依赖方向     | 避免后续跨模块乱引用      | 依赖版本仍未统一，下一步进入 BOM 分支   |
