## 阶段七 · 筑平台：基础设施能力

### 功能分支：`platform/job-scheduler`

作用：把 Quartz 做成平台任务中心。

| 序号 | commit                                                                   | 当前功能              | 解决问题                | 下一步 / 新问题          |
|----|--------------------------------------------------------------------------|-------------------|---------------------|--------------------|
| 1  | `feat(platform/job-scheduler): add quartz dependencies and local config` | 接入 Quartz 依赖和本地配置 | 任务调度开始具备引擎前提        | 平台抽象还没建立           |
| 2  | `feat(platform/job-scheduler): add job handler abstraction`              | 增加 JobHandler 抽象  | 业务不必直接碰 Quartz 原生接口 | 调度管理器还缺失           |
| 3  | `feat(platform/job-scheduler): add scheduler manager wrapper`            | 增加调度管理器           | 平台层开始有统一调度入口        | 任务表结构还没建立          |
| 4  | `feat(platform/job-scheduler): add infra job and job-log tables sql`     | 增加任务和任务日志表结构      | 任务中心有数据模型           | DO / Mapper 还未建立   |
| 5  | `feat(platform/job-scheduler): add job and job-log data objects`         | 增加任务和日志 DO        | 模型层建立               | Mapper 还未建立        |
| 6  | `feat(platform/job-scheduler): add job and job-log mappers`              | 增加任务和日志 Mapper    | 数据访问链打通             | 任务创建流程还未建立         |
| 7  | `feat(platform/job-scheduler): add job create flow`                      | 增加任务创建逻辑          | 平台开始能新增任务           | 更新流程还未建立           |
| 8  | `feat(platform/job-scheduler): add job update flow`                      | 增加任务更新逻辑          | 任务定义可维护             | 启停逻辑还缺失            |
| 9  | `feat(platform/job-scheduler): add job status start pause flow`          | 增加任务启停逻辑          | 任务调度开始可控            | 触发和同步还没补           |
| 10 | `feat(platform/job-scheduler): add job trigger and sync flow`            | 增加手动触发和同步逻辑       | 平台开始具备运维能力          | 日志查询接口还未对外暴露       |
| 11 | `feat(platform/job-scheduler): add job log query api`                    | 增加任务日志查询接口        | 任务执行不再黑盒            | 管理 controller 还需收口 |
| 12 | `feat(platform/job-scheduler): add job admin controllers`                | 增加任务管理控制器         | 定时任务平台基本可用          | 需要测试主要链路           |
| 13 | `test(platform/job-scheduler): add scheduler and job service tests`      | 补任务中心测试           | 降低调度能力回归风险          | 下一步进入文件存储          |
