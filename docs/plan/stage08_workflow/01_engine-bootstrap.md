## 阶段八 · 流转：BPM 工作流主线

### 阶段目标

在已有用户、权限、租户、平台能力的基础上，把 Flowable 工作流真正接入业务系统。

### 功能分支：`workflow/engine-bootstrap`

作用：先让 Flowable 进入工程，再抽出 BPM 模块边界。

| 序号 | commit                                                                              | 当前功能                     | 解决问题                  | 下一步 / 新问题             |
|----|-------------------------------------------------------------------------------------|--------------------------|-----------------------|-----------------------|
| 1  | `feat(workflow/engine-bootstrap): add bpm module and flowable dependencies`         | 创建 BPM 模块并接入 Flowable 依赖 | 工作流开始有独立承载模块          | 配置和 profile 还没建立      |
| 2  | `feat(workflow/engine-bootstrap): add flowable local profile config`                | 增加本地 Flowable 配置         | 引擎开始具备启动条件            | 表初始化策略还需完善            |
| 3  | `feat(workflow/engine-bootstrap): configure flowable schema and history behavior`   | 配置表初始化和历史级别              | 工作流基础行为开始稳定           | BPM 与 system 依赖关系还需明确 |
| 4  | `feat(workflow/engine-bootstrap): wire bpm module package scan and starter loading` | 把 BPM 模块接入主容器扫描          | server 容器开始识别 BPM 模块  | 基础服务和 API 还未建立        |
| 5  | `feat(workflow/engine-bootstrap): add bpm base constants and shared dto package`    | 增加 BPM 基础常量和共享 DTO 目录    | 后续定义 / 实例 / 任务模块有统一基础 | 还需要测试引擎启动             |
| 6  | `test(workflow/engine-bootstrap): verify bpm engine startup in local profile`       | 验证 Flowable 引擎可正常启动      | 避免把引擎问题拖到业务阶段才发现      | 下一步进入分类 / 表单 / 模型     |
