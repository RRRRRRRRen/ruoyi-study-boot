# 从 0 复刻 `ruoyi-vue-pro`（主干 + BPM）学习与实现计划

## 1. 计划边界

### 1.1 已确认范围
- 从空目录开始复刻，不直接复用现有源码。
- 当前阶段只产出学习与复刻计划，不开始写复刻代码。
- 学习范围包含：
  - `yudao-dependencies`
  - `yudao-framework`
  - `yudao-server`
  - `yudao-module-system`
  - `yudao-module-infra`
  - `yudao-module-bpm`
- 前端暂不纳入复刻。
- 商城、支付、会员、CRM、ERP、AI、IoT、公众号、报表等扩展模块暂不纳入。

### 1.2 这份计划的目标
这份文档不是“抄源码目录的目录树”，而是把项目拆成一条适合学习的复刻路线：
- 每个阶段都有名字，而不是只有序号。
- 每个阶段都包含多个功能分支，而不是一个阶段只做一件事。
- 每个功能分支都拆成一组更细粒度的 commit。
- 每个 commit 都尽量说明：
  - 当前实现了什么
  - 解决了什么问题
  - 为什么现在做它
  - 还引入了什么新问题 / 下一步补什么

---

## 2. 阅读源码后的总体判断

## 2.1 这不是“一个后台项目”，而是一套分层平台
这个仓库真正值得学习的地方，不是某个 CRUD，而是下面这套组织方式：

1. `yudao-dependencies`
   - 做版本收口，统一依赖版本与编译行为。
2. `yudao-framework`
   - 把 Web、MyBatis、Redis、Security、Tenant、DataPermission、MQ、Job、Excel、WebSocket 等能力做成 starter。
3. `yudao-server`
   - 只是启动容器，不承担核心业务。
4. `yudao-module-system`
   - 承担系统管理主线：认证、用户、角色、菜单、部门、岗位、租户、字典、日志、短信、邮件、OAuth2、社交登录等。
5. `yudao-module-infra`
   - 承担平台底座：配置、文件、日志、任务、代码生成、数据源配置、Redis 监控。
6. `yudao-module-bpm`
   - 基于 Flowable 的流程设计、流程定义、流程实例、任务审批、OA 请假样例等。

### 2.2 为什么 BPM 要纳入，但不能最先学
`bpm` 模块在源码里依赖：
- `system`
- `framework` 的 web / security / mybatis / tenant / data-permission
- Flowable 引擎

所以 BPM 必须纳入学习，但顺序上应晚于：
- 认证
- 用户组织权限
- 租户化
- 平台基础设施

否则你会在还没搞清楚“谁发起流程、谁审批、权限怎么判断、租户怎么隔离”之前，就被 Flowable 的流程概念打断。

### 2.3 这套架构真正的学习重点
真正应该学习的是：
- 为什么要把公共能力做成 starter
- 为什么 `server` 是容器，`module` 是业务
- 为什么 `system` 和 `infra` 要分开
- 为什么权限分成“登录认证、菜单权限、数据权限、租户隔离”四层
- 为什么 BPM 不是独立世界，而是建立在用户、权限、表单、通知、组织结构之上

---

## 3. 源码功能地图

## 3.1 框架层能力地图（`yudao-framework`）

| 能力域 | 作用 | 学习优先级 |
| --- | --- | --- |
| `yudao-common` | 返回体、异常、分页、枚举、公共工具 | 必学 |
| `starter-web` | API 前缀、全局异常、统一返回、CORS、Swagger | 必学 |
| `starter-mybatis` | Mapper 扫描、分页、BaseDO、BaseMapperX、自动填充 | 必学 |
| `starter-redis` | RedisTemplate、缓存、序列化规范 | 必学 |
| `starter-security` | Token 认证、Security 上下文、方法鉴权 | 必学 |
| `starter-biz-tenant` | 租户上下文、租户拦截器、租户缓存 | 必学 |
| `starter-biz-data-permission` | 部门/用户维度的数据权限 | 必学 |
| `starter-job` | Quartz 封装 | 必学 |
| `starter-mq` | Redis/RabbitMQ/Kafka/RocketMQ 抽象 | 主干建议先 Redis 版 |
| `starter-excel` | 导入导出支持 | 必学，但可以后置 |
| `starter-test` | 测试基建 | 必学 |
| `starter-websocket` | WebSocket 推送 | 可选 |
| `starter-monitor` | 监控、指标、链路 | 后置 |
| `starter-protection` | 锁、幂等、限流 | 后置 |

## 3.2 `system` 模块功能地图（按源码 controller 分组）

### 管理端功能
- `auth`：后台认证、登录、刷新令牌、登出
- `captcha`：图形验证码
- `user`：后台用户、个人中心
- `dept`：部门、岗位
- `permission`：菜单、角色、角色菜单、用户角色
- `tenant`：租户、租户套餐
- `dict`：字典类型、字典数据
- `logger`：登录日志、操作日志
- `notice`：公告
- `notify`：站内通知模板、站内消息
- `sms`：短信渠道、短信模板、短信日志、回调
- `mail`：邮件账号、模板、发送日志
- `oauth2`：client、approve、token、open、user
- `socail`：社交客户端、社交用户绑定
- `ip`：地区查询

### 应用端功能
- `app/dict`
- `app/ip`
- `app/tenant`

## 3.3 `infra` 模块功能地图（按源码 controller 分组）

### 管理端功能
- `config`：参数配置
- `logger`：API 访问日志、API 错误日志
- `job`：任务管理、任务日志
- `file`：文件配置、文件上传、预签名、下载、删除
- `db`：数据源配置
- `codegen`：代码生成器
- `redis`：Redis 监控
- `demo`：示例模块，建议只阅读，不纳入复刻

### 应用端功能
- `app/file`

## 3.4 `bpm` 模块功能地图（按源码目录整理）

### 流程定义侧
- `BpmCategoryController`：流程分类
- `BpmFormController`：流程表单
- `BpmModelController`：流程模型（简单设计器 / BPMN）
- `BpmProcessDefinitionController`：流程定义部署与查询
- `BpmProcessExpressionController`：流程表达式
- `BpmProcessListenerController`：流程监听器
- `BpmUserGroupController`：用户组

### 流程运行侧
- `BpmProcessInstanceController`：流程实例
- `BpmProcessInstanceCopyController`：抄送
- `BpmTaskController`：待办、审批、驳回、转办、委派、加签、减签等

### 样例业务
- `BpmOALeaveController`：OA 请假示例

### 服务层功能
- `definition/*`：分类、表单、模型、定义、表达式、监听器、用户组
- `task/*`：流程实例、任务、抄送
- `oa/*`：请假单与状态联动
- `message/*`：流程消息通知
- `trigger/*`：表单更新、HTTP 回调、同步请求等触发器

---

## 4. Git 管理约定

## 4.1 分支命名规则
建议采用：`阶段名/功能名`

示例：
- `origin/project-skeleton`
- `protocol/common-contract`
- `security/admin-auth`
- `org/role-menu-auth`
- `saas/tenant-package`
- `platform/file-storage`
- `workflow/process-instance-task`

## 4.2 Commit 标题模板
建议格式：

```text
feat(功能分支): 这次真正交付的能力
```

示例：

```text
feat(security/admin-auth): add username password login pipeline
```

## 4.3 Commit 说明模板
建议每个 commit 说明都尽量带上以下信息：

```text
- 当前功能：
- 解决问题：
- 为什么现在做：
- 引入问题：
- 下一提交：
```

## 4.4 更细粒度的 commit 拆分规则
- 一个 commit 最好只解决一类问题，不要同时做“建表 + 业务 + controller + 测试”。
- 推荐拆分顺序：
  1. 建立模块/包结构
  2. 增加配置项/常量/枚举
  3. 建表或补 SQL
  4. 增加 DO / DTO / VO
  5. 增加 Mapper / Repository
  6. 增加 Service 接口
  7. 增加 Service 实现
  8. 增加 Controller
  9. 接缓存/事件/日志/权限/租户
  10. 增加测试
  11. 补文档
- 复杂功能默认按 8~12 个 commit 拆；中等功能按 6~9 个 commit 拆；简单功能按 4~6 个 commit 拆。

---

## 5. 总体阶段总览

| 阶段 | 阶段名 | 核心目标 | 包含功能分支 |
| --- | --- | --- | --- |
| 阶段一 | 起盘：骨架与容器 | 从空目录变成可启动的多模块工程 | `origin/project-skeleton`、`origin/dependency-bom`、`origin/server-shell` |
| 阶段二 | 立规：公共协议与 Web 规范 | 统一返回、异常、API 路由、接口文档 | `protocol/common-contract`、`protocol/web-convention`、`protocol/api-docs` |
| 阶段三 | 落地：数据与缓存底座 | 建立 DB、Mapper、BaseDO、Redis、测试基建 | `data/mybatis-base`、`data/redis-cache`、`data/test-baseline` |
| 阶段四 | 守门：安全链与后台认证 | 建立安全过滤链、登录态、后台登录闭环 | `security/security-chain`、`security/admin-auth`、`security/captcha-auth` |
| 阶段五 | 定组织：用户组织与权限主线 | 用户、部门、岗位、角色、菜单、数据权限 | `org/user-dept-post`、`org/role-menu-auth`、`org/dict-log-notice` |
| 阶段六 | 进化：SaaS 租户化 | 把原本单体后台升级成多租户系统 | `saas/tenant-context`、`saas/tenant-package`、`saas/tenant-adaptation` |
| 阶段七 | 筑平台：基础设施能力 | 配置、任务、文件、数据源、代码生成、Redis 监控 | `platform/config-log`、`platform/job-scheduler`、`platform/file-storage`、`platform/datasource-codegen`、`platform/redis-observability` |
| 阶段八 | 流转：BPM 工作流主线 | 把 Flowable 与业务系统真正接起来 | `workflow/engine-bootstrap`、`workflow/form-category-model`、`workflow/definition-deploy`、`workflow/process-instance-task`、`workflow/oa-leave-demo`、`workflow/expression-listener-group` |
| 阶段九 | 补强：消息、开放身份与异步化 | 短信、邮件、OAuth2、社交登录、消息异步 | `extension/sms-mail-notify`、`extension/oauth2-social`、`extension/mq-async-integration` |
| 阶段十 | 收官：测试、文档、里程碑 | 补测试、补文档、整理阶段成果 | `finish/refactor-tests`、`finish/docs-milestones` |

---

## 6. 详细阶段与功能拆解

## 阶段一 · 起盘：骨架与容器

### 阶段目标
让空目录先变成一个“像这个项目”的工程，而不是先写业务。

### 功能分支：`origin/project-skeleton`
作用：先把工程边界立起来。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `chore(origin/project-skeleton): init empty repository with .gitignore and root README` | 创建空仓库基础文件 | 项目从空目录进入可维护仓库状态 | 还没有构建系统，下一步建立聚合工程 |
| 2 | `build(origin/project-skeleton): create root pom as aggregator only` | 创建根聚合 `pom.xml` | 后续模块有统一挂载点 | 模块目录还不存在，下一步补模块目录 |
| 3 | `chore(origin/project-skeleton): create framework server system infra bpm directories` | 创建五个核心模块目录 | 架构边界可视化 | 模块还没有各自 pom，下一步增加模块 pom |
| 4 | `build(origin/project-skeleton): add placeholder poms for core modules` | 为五个模块增加最小 pom | 聚合工程第一次可识别所有模块 | 包名和目录规范未文档化，下一步写模块职责规范 |
| 5 | `docs(origin/project-skeleton): document module responsibilities and dependency direction` | 记录模块职责与依赖方向 | 避免后续跨模块乱引用 | 依赖版本仍未统一，下一步进入 BOM 分支 |

### 功能分支：`origin/dependency-bom`
作用：把依赖和构建行为收口。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `build(origin/dependency-bom): create dependencies module` | 创建 `dependencies` 模块 | 依赖版本管理开始有独立承载点 | 还没真正导入 Boot 依赖 |
| 2 | `build(origin/dependency-bom): import spring boot dependency management` | 导入 Spring Boot BOM | 统一绝大多数基础依赖版本 | 编译参数还没有统一 |
| 3 | `build(origin/dependency-bom): align java version compiler source and target` | 锁定 Java 与编译参数 | 避免各模块 Java 版本漂移 | 还没有统一构建插件 |
| 4 | `build(origin/dependency-bom): configure surefire compiler and flatten plugins` | 配置编译、测试、flatten 插件 | 构建行为开始稳定 | 注解处理器还没统一 |
| 5 | `build(origin/dependency-bom): add lombok and mapstruct annotation processors` | 加入 Lombok / MapStruct 处理器 | 后续 DO / VO / Convert 编译链打底 | 依赖下载源和仓库策略仍需完善 |
| 6 | `build(origin/dependency-bom): register maven repositories mirrors and milestones` | 配置 Maven 仓库源 | 依赖下载更稳定 | 下一步进入启动容器模块 |

### 功能分支：`origin/server-shell`
作用：建立真正的应用入口。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(origin/server-shell): create server module and application main class` | 创建 `server` 模块和启动类 | 工程第一次拥有启动入口 | 扫描策略还没定 |
| 2 | `feat(origin/server-shell): configure base package scanning strategy` | 定义基础包扫描规则 | 为 module 自动装配打底 | 基础配置文件还没有 |
| 3 | `feat(origin/server-shell): add base application yaml` | 增加基础 `application.yaml` | 应用有最小配置入口 | 本地 profile 还没建立 |
| 4 | `feat(origin/server-shell): add local profile yaml` | 增加 `application-local.yaml` | 本地开发环境具备挂载点 | 日志体系还没建立 |
| 5 | `feat(origin/server-shell): add logback baseline configuration` | 增加日志配置基线 | 本地调试与后续排错有共同出口 | 目前只能起壳，还没有 Web 能力 |
| 6 | `test(origin/server-shell): verify spring boot app can start with empty modules` | 增加最小启动验证 | 确认骨架不是假成功 | 下一步进入公共协议阶段 |

---

## 阶段二 · 立规：公共协议与 Web 规范

### 阶段目标
把接口层的规则先统一起来，避免 controller 一路野生生长。

### 功能分支：`protocol/common-contract`
作用：建立系统统一的返回、异常、分页协议。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(protocol/common-contract): add common result object` | 实现 `CommonResult` | 所有接口终于可以统一响应结构 | 分页协议还未建立 |
| 2 | `feat(protocol/common-contract): add page param and page result objects` | 实现分页请求与分页返回对象 | 后续列表接口有统一分页契约 | 排序语义还缺失 |
| 3 | `feat(protocol/common-contract): add sortable page abstractions` | 实现排序字段与可排序分页对象 | 列表查询契约进一步完整 | 错误码体系还未接入 |
| 4 | `feat(protocol/common-contract): add error code base model` | 建立错误码模型 | 业务错误不再只靠字符串表达 | 业务异常层次还未建立 |
| 5 | `feat(protocol/common-contract): add service exception hierarchy` | 建立 `ServiceException` 等异常体系 | 业务错误有统一抛出方式 | 基础枚举与校验工具仍缺失 |
| 6 | `feat(protocol/common-contract): add common status and user type enums` | 补状态枚举、用户类型等 | 后续权限、认证、租户有统一语义对象 | 参数校验辅助仍缺失 |
| 7 | `feat(protocol/common-contract): add validation annotations and validators` | 增加通用校验注解与验证器 | 后续请求对象可直接复用校验能力 | 还没和 Web 层真正打通 |
| 8 | `test(protocol/common-contract): add tests for common result and exception helpers` | 补基础对象单测 | 公共协议可验证 | 下一步进入 Web 规范 |

### 功能分支：`protocol/web-convention`
作用：把 Web 请求入口统一起来。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(protocol/web-convention): add web properties for admin-api and app-api` | 建立 Web 前缀配置对象 | 管理端 / 应用端开始分流 | 路由映射还未生效 |
| 2 | `feat(protocol/web-convention): implement path prefix registration` | 实现路径前缀注册逻辑 | controller 包结构可以映射到真实前缀 | 异常输出还不统一 |
| 3 | `feat(protocol/web-convention): add global exception handler skeleton` | 建立全局异常处理器骨架 | controller 不再需要手工 try/catch | 参数校验异常还没细分 |
| 4 | `feat(protocol/web-convention): map validation exceptions to common result` | 接参数校验异常映射 | 请求错误开始有统一输出格式 | 业务异常和兜底异常还没补齐 |
| 5 | `feat(protocol/web-convention): map service exception and fallback exceptions` | 接业务异常和未知异常映射 | Web 层错误闭环形成 | 成功响应仍未统一包装 |
| 6 | `feat(protocol/web-convention): add global response body handler` | 统一响应包装 | 成功和失败开始共享输出规范 | 过滤器链还未搭建 |
| 7 | `feat(protocol/web-convention): add cors filter` | 增加跨域过滤器 | 前后端联调基础能力建立 | 请求体复读能力还没有 |
| 8 | `feat(protocol/web-convention): add request body cache filter` | 增加请求体缓存过滤器 | 后续日志、签名、异常记录有统一入口 | 还没有测试保证路由和异常行为 |
| 9 | `test(protocol/web-convention): verify prefixed routes and exception responses` | 增加路由和异常输出测试 | 确认 Web 基建真正生效 | 下一步进入接口文档 |

### 功能分支：`protocol/api-docs`
作用：把接口变成可看、可查、可分组的文档。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(protocol/api-docs): add springdoc dependency and base config` | 接入 OpenAPI 文档 | 接口不再只能读代码理解 | 还没有可视化 UI |
| 2 | `feat(protocol/api-docs): add knife4j integration` | 接入 Knife4j | 文档阅读体验提升 | 模块分组规则还不完整 |
| 3 | `feat(protocol/api-docs): add admin and app grouped docs rules` | 配置管理端 / 应用端分组 | 文档开始贴合真实架构边界 | 文档元信息还没统一 |
| 4 | `feat(protocol/api-docs): add swagger meta info and project info binding` | 补标题、描述、版本、联系信息 | 文档具备平台化展示能力 | 还没有校验文档入口 |
| 5 | `test(protocol/api-docs): verify doc exposure and grouping` | 验证文档入口和分组行为 | 确认文档功能不是配置假象 | 下一步进入数据阶段 |

---

## 阶段三 · 落地：数据与缓存底座

### 阶段目标
让系统具备真实的持久化、缓存与测试基础。

### 功能分支：`data/mybatis-base`
作用：建立统一的数据访问规范。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(data/mybatis-base): add datasource dependency and local db config` | 接入数据源依赖和本地 DB 配置 | 系统第一次具备落库前提 | MyBatis Plus 还未启用 |
| 2 | `feat(data/mybatis-base): enable mybatis plus and mapper scan` | 启用 MyBatis Plus 和 Mapper 扫描 | 数据访问框架开始可用 | 分页插件还没接入 |
| 3 | `feat(data/mybatis-base): add pagination interceptor` | 增加分页拦截器 | 列表查询具备统一分页行为 | 实体基类还没建立 |
| 4 | `feat(data/mybatis-base): add base do with audit fields` | 增加 `BaseDO` 与审计字段 | 后续实体不必重复实现审计逻辑 | 自动填充规则还未建立 |
| 5 | `feat(data/mybatis-base): add meta object handler for insert update fill` | 增加自动填充处理器 | 审计字段可自动赋值 | Mapper 抽象仍然太原始 |
| 6 | `feat(data/mybatis-base): add base mapper x abstraction` | 建立 `BaseMapperX` | 通用 CRUD 和分页风格开始统一 | 常用查询辅助还需补齐 |
| 7 | `feat(data/mybatis-base): add query wrapper helpers and batch helpers` | 增加常用查询和批量操作辅助 | service 层未来可以少写重复代码 | 仍需要测试兜底 |
| 8 | `test(data/mybatis-base): add mapper and base do smoke tests` | 增加最小数据层验证 | 确认 DB 基建真正可跑 | 下一步进入 Redis |

### 功能分支：`data/redis-cache`
作用：建立平台级缓存与 Redis 能力。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(data/redis-cache): add redis starter and connection config` | 接入 Redis 依赖与连接配置 | 缓存和 token 存储有基础依赖 | 还没有统一 RedisTemplate |
| 2 | `feat(data/redis-cache): add redis template with key serializer` | 建立 RedisTemplate 与 key 序列化规则 | Redis 访问开始有统一入口 | value 序列化仍未完善 |
| 3 | `feat(data/redis-cache): add json value serializer with java time support` | 增加 JSON 值序列化与时间类型支持 | DO / DTO 入 Redis 更稳定 | CacheManager 还没接上 |
| 4 | `feat(data/redis-cache): add spring cache integration` | 接入 Spring Cache | 权限、字典、角色缓存开始有统一承载 | TTL 规则还不明确 |
| 5 | `feat(data/redis-cache): add cache ttl conventions in profile config` | 明确缓存过期策略 | 缓存行为有统一口径 | Redisson 仍未接入 |
| 6 | `feat(data/redis-cache): add redisson baseline configuration` | 接入 Redisson 基线配置 | 后续锁、限流、协同任务具备前提 | 需要测试验证序列化与连通性 |
| 7 | `test(data/redis-cache): add redis serialization smoke tests` | 增加最小 Redis 验证 | 确认缓存基建真实可用 | 下一步进入测试基线分支 |

### 功能分支：`data/test-baseline`
作用：从早期就把测试基建加进来。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `test(data/test-baseline): add test starter and test profile` | 接入测试 starter 和测试 profile | 后续模块不必每次重造测试环境 | 基础测试父类还没建立 |
| 2 | `test(data/test-baseline): add base unit test class` | 增加基础单测父类 | service 测试有统一入口 | DB 相关测试父类还未建立 |
| 3 | `test(data/test-baseline): add base db unit test class` | 增加 DB 测试父类 | Mapper / Service 的落库测试更容易组织 | Redis 测试辅助还缺失 |
| 4 | `test(data/test-baseline): add base redis test support` | 增加 Redis 相关测试辅助 | 缓存相关测试开始可重复编写 | 还需要做最小烟雾验证 |
| 5 | `test(data/test-baseline): add persistence and cache smoke tests` | 增加数据层和缓存层烟雾测试 | 进入业务阶段前先确认底层稳定 | 下一步进入安全阶段 |

---

## 阶段四 · 守门：安全链与后台认证

### 阶段目标
建立“能识别用户、能保护接口、能完成登录”的安全主线。

### 功能分支：`security/security-chain`
作用：先搭安全框架，再接业务认证。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(security/security-chain): add security properties object` | 建立安全配置对象 | 安全参数有统一入口 | 密码编码器还未接入 |
| 2 | `feat(security/security-chain): add password encoder bean` | 增加密码编码器 | 登录业务可以使用统一密码策略 | 登录态模型还没有 |
| 3 | `feat(security/security-chain): add login user model` | 建立 `LoginUser` | 登录态终于有统一载体 | 工具类还缺失 |
| 4 | `feat(security/security-chain): add security framework utils` | 增加安全上下文工具类 | 登录用户读写逻辑统一 | Token 提取逻辑仍未建立 |
| 5 | `feat(security/security-chain): add token extraction logic` | 建立从 header / param 提取 token 的逻辑 | 过滤器可识别请求凭证 | 过滤器本身还没搭 |
| 6 | `feat(security/security-chain): add token authentication filter skeleton` | 增加 Token 过滤器骨架 | 安全链开始有入口 | 还未把用户放进上下文 |
| 7 | `feat(security/security-chain): attach login user into security context` | 把登录用户写入上下文 | 受保护接口开始有登录态 | 异常入口和无权限处理还没统一 |
| 8 | `feat(security/security-chain): add authentication entry point and access denied handler` | 增加认证失败和无权限处理器 | 认证错误输出开始统一 | SecurityFilterChain 仍未收口 |
| 9 | `feat(security/security-chain): add security filter chain` | 建立 SecurityFilterChain | 请求链真正受安全框架接管 | 放行规则还需自动化 |
| 10 | `feat(security/security-chain): add permit-all annotation scanning` | 自动扫描 `@PermitAll` | 登录接口、开放接口可显式放行 | 需要测试确认矩阵行为 |
| 11 | `test(security/security-chain): verify anonymous and authenticated access matrix` | 测试匿名、登录、无权限三类场景 | 确认安全链真实生效 | 下一步进入后台认证业务 |

### 功能分支：`security/admin-auth`
作用：完成后台管理端最小登录闭环。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(security/admin-auth): add admin user auth tables sql` | 补后台认证相关表结构 SQL | 认证链路第一次有真实数据结构 | DO 还未建立 |
| 2 | `feat(security/admin-auth): add admin user and token data objects` | 建立用户、访问令牌、刷新令牌等 DO | 认证链路开始有模型层 | Mapper 还缺失 |
| 3 | `feat(security/admin-auth): add user and token mappers` | 增加用户与 token Mapper | 数据访问链路接通 | 用户查询服务还未建立 |
| 4 | `feat(security/admin-auth): add admin user query service` | 增加后台用户查询服务 | 登录时可以查到用户 | 密码校验还未落地 |
| 5 | `feat(security/admin-auth): add password authentication method` | 增加用户名密码认证方法 | 系统能判断账号是否可登录 | token 发放还未完成 |
| 6 | `feat(security/admin-auth): add token creation service` | 增加访问令牌创建服务 | 登录成功后开始可以签发 token | refresh token 链路还没补 |
| 7 | `feat(security/admin-auth): add refresh token service` | 增加刷新逻辑 | 登录态开始可续期 | 登出逻辑还缺失 |
| 8 | `feat(security/admin-auth): add logout token removal service` | 增加登出移除 token | 认证链路具备完整进出闭环 | 对外接口还没暴露 |
| 9 | `feat(security/admin-auth): add auth login refresh logout controller` | 增加登录、刷新、登出接口 | 从外部视角后台认证首次可用 | 当前用户接口还缺失 |
| 10 | `feat(security/admin-auth): add current user profile endpoint` | 增加当前用户信息接口 | 登录后可以获取个人信息 | 登录日志还没接进来 |
| 11 | `feat(security/admin-auth): add login log integration` | 把登录成功 / 失败 / 登出写入日志 | 认证链具备审计能力 | 需要测试整体链路 |
| 12 | `test(security/admin-auth): add login refresh logout service tests` | 补后台认证主线测试 | 降低登录链回归风险 | 下一步接验证码增强 |

### 功能分支：`security/captcha-auth`
作用：为登录与注册补安全增强。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(security/captcha-auth): add captcha dependency and base config` | 接入验证码组件与基础配置 | 登录流程开始具备第二道门 | 还没有绑定到登录流程 |
| 2 | `feat(security/captcha-auth): add captcha verification service` | 增加验证码校验服务 | 登录和注册可复用统一校验逻辑 | 认证流程还没真正接入 |
| 3 | `feat(security/captcha-auth): validate captcha in login and register flow` | 在登录、注册流程中校验验证码 | 后台认证安全性增强 | 本地开关和测试还没补 |
| 4 | `test(security/captcha-auth): add auth flow tests with captcha on off modes` | 测验证码开关两种模式 | 兼顾本地便利性与正式安全性 | 下一步进入组织权限阶段 |

---

## 阶段五 · 定组织：用户组织与权限主线

### 阶段目标
建立后台系统真正的骨架：用户、部门、岗位、角色、菜单、授权、数据权限。

### 功能分支：`org/user-dept-post`
作用：把用户放进真实组织结构中。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(org/user-dept-post): add dept and post tables sql` | 增加部门和岗位表结构 | 组织结构开始有数据模型 | 用户和用户岗位关系还没进来 |
| 2 | `feat(org/user-dept-post): add admin user and user-post relation tables sql` | 增加后台用户及用户岗位关系表结构 | 用户开始和组织结构关联 | DO 还未建立 |
| 3 | `feat(org/user-dept-post): add dept post and admin user data objects` | 建立部门、岗位、用户 DO | 模型层开始完整 | Mapper 仍未建立 |
| 4 | `feat(org/user-dept-post): add dept post and admin user mappers` | 增加对应 Mapper | 数据访问链打通 | service 还未建立 |
| 5 | `feat(org/user-dept-post): add dept service with tree validation rules` | 增加部门树服务与校验 | 部门结构可维护 | 岗位服务还没补 |
| 6 | `feat(org/user-dept-post): add post service with uniqueness checks` | 增加岗位服务 | 岗位开始可管理 | 用户服务还没有 |
| 7 | `feat(org/user-dept-post): add admin user create flow` | 增加后台用户创建逻辑 | 用户生命周期开始建立 | 修改、禁用、关联岗位还没补 |
| 8 | `feat(org/user-dept-post): add admin user update and status change flow` | 增加用户更新与状态变化逻辑 | 用户管理更完整 | 用户岗位关系还没接入 |
| 9 | `feat(org/user-dept-post): add user-post relation management` | 接入用户岗位关系维护 | 用户真正落进组织结构 | 个人中心逻辑还没补 |
| 10 | `feat(org/user-dept-post): add user profile update and password change flow` | 增加个人信息与密码修改逻辑 | 用户具备自维护能力 | controller 还没对外暴露 |
| 11 | `feat(org/user-dept-post): add dept post user admin controllers` | 增加部门、岗位、用户控制器 | 管理端功能真正可用 | 测试还缺失 |
| 12 | `test(org/user-dept-post): add dept post and user service tests` | 补组织结构相关测试 | 降低后续权限和 BPM 链路被破坏的风险 | 下一步进入角色菜单授权 |

### 功能分支：`org/role-menu-auth`
作用：把“登录成功”升级为“能访问哪些资源”。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(org/role-menu-auth): add menu role relation tables sql` | 增加菜单、角色、关系表结构 | 权限模型有了数据基础 | DO 还未建立 |
| 2 | `feat(org/role-menu-auth): add menu role relation data objects` | 增加菜单、角色、关系 DO | 模型层完整 | Mapper 还未建立 |
| 3 | `feat(org/role-menu-auth): add menu role relation mappers` | 增加权限相关 Mapper | 数据访问链接通 | CRUD 服务还未建立 |
| 4 | `feat(org/role-menu-auth): add menu crud service` | 增加菜单管理服务 | 权限资源可维护 | 角色服务还缺失 |
| 5 | `feat(org/role-menu-auth): add role crud service` | 增加角色管理服务 | 角色定义可维护 | 授权关系还未真正打通 |
| 6 | `feat(org/role-menu-auth): add assign role-menu service` | 增加角色授权菜单逻辑 | 菜单开始真正绑定到角色 | 用户还不能继承角色 |
| 7 | `feat(org/role-menu-auth): add assign user-role service` | 增加用户授予角色逻辑 | 用户开始具备权限来源 | 权限命中计算还没建立 |
| 8 | `feat(org/role-menu-auth): add permission hit calculation service` | 增加角色 / 菜单 / 权限命中逻辑 | 方法鉴权有基础判断能力 | 缓存还未接入 |
| 9 | `feat(org/role-menu-auth): add menu permission cache` | 接权限缓存 | 权限查询性能提升 | `@PreAuthorize` 还没接上 |
| 10 | `feat(org/role-menu-auth): connect permission service to preauthorize checks` | 接入方法级鉴权 | 接口开始真正受权限保护 | 菜单加载还没和权限联动 |
| 11 | `feat(org/role-menu-auth): add dynamic menu loading api` | 按用户权限加载菜单 | 前端可以得到可见菜单树 | 数据权限仍未接入 |
| 12 | `feat(org/role-menu-auth): add dept data permission rules` | 增加部门 / 用户维度数据权限 | 权限从接口级扩展到数据级 | 还需要测试整体权限链 |
| 13 | `test(org/role-menu-auth): add role menu permission service tests` | 补权限主线测试 | 降低后续租户与 BPM 改造风险 | 下一步进入字典和日志公共业务 |

### 功能分支：`org/dict-log-notice`
作用：补 system 主线里最常用的公共业务。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(org/dict-log-notice): add dict type and dict data tables sql` | 增加字典相关表结构 | 业务配置项开始有统一数据模型 | DO 和 Mapper 还未建立 |
| 2 | `feat(org/dict-log-notice): add dict data objects and mappers` | 增加字典 DO 与 Mapper | 数据访问链打通 | 字典服务还未建立 |
| 3 | `feat(org/dict-log-notice): add dict type and dict data services` | 增加字典管理服务 | 字典开始可维护 | 缓存读取还没接入 |
| 4 | `feat(org/dict-log-notice): add dict cache and app query api` | 接入字典缓存与应用端查询接口 | 字典开始成为通用基础设施 | 日志查询侧还未建立 |
| 5 | `feat(org/dict-log-notice): add login log query service and controller` | 增加登录日志查询能力 | 认证行为可追踪 | 操作日志还没有 |
| 6 | `feat(org/dict-log-notice): add operate log query service and controller` | 增加操作日志查询能力 | 管理端审计更完整 | 公告和通知还未接入 |
| 7 | `feat(org/dict-log-notice): add notice management` | 增加公告模型、服务、接口 | 平台具备基础公告能力 | 站内通知模板和消息仍缺失 |
| 8 | `feat(org/dict-log-notice): add notify template and notify message baseline` | 增加通知模板和站内消息基础能力 | 后续短信、邮件、BPM 抄送有通用基础 | 需要补测试 |
| 9 | `test(org/dict-log-notice): add dict log and notice service tests` | 补公共业务测试 | 降低系统公共模块回归风险 | 下一步进入租户阶段 |

---

## 阶段六 · 进化：SaaS 租户化

### 阶段目标
让系统从“后台管理系统”升级为“多租户后台平台”。

### 功能分支：`saas/tenant-context`
作用：建立租户技术底座。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(saas/tenant-context): add tenant and tenant-package tables sql` | 增加租户与租户套餐表结构 | 租户体系开始有数据模型 | DO 还未建立 |
| 2 | `feat(saas/tenant-context): add tenant related data objects` | 建立租户相关 DO | 模型层打底 | 上下文能力还没有 |
| 3 | `feat(saas/tenant-context): add tenant context holder` | 增加租户上下文载体 | 系统第一次拥有“当前租户”语义 | 忽略机制还没有 |
| 4 | `feat(saas/tenant-context): add tenant ignore annotation and aspect` | 增加租户忽略注解 | 特殊接口和逻辑可以显式跳过租户约束 | Web 层还未接入 |
| 5 | `feat(saas/tenant-context): add tenant web filter` | 增加租户 WebFilter | 请求链开始传递租户上下文 | 访问校验还未接入 |
| 6 | `feat(saas/tenant-context): add tenant visit interceptor` | 增加租户访问校验拦截器 | 租户状态 / 过期开始影响访问行为 | DB 层还未隔离 |
| 7 | `feat(saas/tenant-context): add tenant database interceptor` | 增加租户数据库拦截器 | 查询开始默认带租户条件 | MyBatis Plus 还没挂载 |
| 8 | `feat(saas/tenant-context): register tenant interceptor into mybatis plus` | 把租户拦截器注册进 MyBatis Plus | DB 隔离真正生效 | 缓存层还没隔离 |
| 9 | `feat(saas/tenant-context): add tenant cache manager strategy` | 增加租户缓存隔离策略 | 缓存开始具备租户语义 | Security 层还未感知租户 |
| 10 | `feat(saas/tenant-context): add tenant security filter` | 增加租户安全过滤器 | 认证链与租户链开始汇合 | 需要测试四层隔离效果 |
| 11 | `test(saas/tenant-context): verify tenant isolation on web db and cache layers` | 增加租户隔离测试 | 确认多租户技术底座真正生效 | 下一步进入租户套餐和租户管理 |

### 功能分支：`saas/tenant-package`
作用：建立租户套餐与租户管理功能。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(saas/tenant-package): add tenant package data mapper and service baseline` | 增加租户套餐 Mapper 与服务基线 | 套餐业务有承载点 | CRUD 还未建立 |
| 2 | `feat(saas/tenant-package): add tenant package crud` | 增加套餐增删改查 | 功能边界可以配置 | 状态和使用校验还没补 |
| 3 | `feat(saas/tenant-package): add tenant package status and usage validation` | 增加套餐状态与使用校验 | 套餐管理更贴近真实 SaaS 场景 | 租户本身还未和套餐挂接 |
| 4 | `feat(saas/tenant-package): add tenant management crud` | 增加租户管理增删改查 | 租户生命周期可维护 | 名称和域名校验还没补 |
| 5 | `feat(saas/tenant-package): add tenant name website uniqueness validation` | 增加租户名称与站点校验 | 避免租户配置冲突 | 过期和状态校验还要增强 |
| 6 | `feat(saas/tenant-package): add tenant expire and status checks` | 增加租户状态 / 过期判断 | 租户访问约束更完整 | 创建租户后还没有自动初始化 |
| 7 | `feat(saas/tenant-package): add tenant bootstrap role creation` | 创建租户时自动生成默认角色 | 新租户开始具备最小权限骨架 | 管理员用户还未创建 |
| 8 | `feat(saas/tenant-package): add tenant bootstrap admin user creation` | 自动创建租户管理员 | 租户创建后可以直接登录 | 授权关系还没自动补齐 |
| 9 | `feat(saas/tenant-package): add tenant bootstrap role-menu and user-role grants` | 自动完成角色菜单、用户角色授权 | 租户创建闭环基本形成 | controller 还未完整暴露 |
| 10 | `feat(saas/tenant-package): add tenant and tenant-package admin controllers` | 暴露租户和套餐管理接口 | SaaS 管理侧可用 | 还需测试初始化链路 |
| 11 | `test(saas/tenant-package): add tenant bootstrap and validation tests` | 补租户和套餐测试 | 租户创建逻辑更可控 | 下一步进入业务全面租户适配 |

### 功能分支：`saas/tenant-adaptation`
作用：把原有主线能力全部租户化。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `refactor(saas/tenant-adaptation): make auth flow tenant aware` | 让认证链带租户语义 | 不同租户的登录态开始隔离 | 用户服务还未完全适配 |
| 2 | `refactor(saas/tenant-adaptation): make admin user dept post flows tenant aware` | 用户、部门、岗位逻辑租户化 | 组织结构开始按租户隔离 | 权限链还未完全适配 |
| 3 | `refactor(saas/tenant-adaptation): make role menu permission flows tenant aware` | 角色、菜单、授权关系租户化 | 权限开始真正按租户独立 | 字典、日志等公共业务还需评估 |
| 4 | `refactor(saas/tenant-adaptation): align dict log and notice modules with tenant rules` | 公共业务接租户语义 | system 主线更接近真实 SaaS 平台 | infra 模块仍需继续适配 |
| 5 | `refactor(saas/tenant-adaptation): review infra cross-module apis under tenant mode` | 检查配置、日志、文件等跨模块接口 | 降低租户化后跨模块调用不一致问题 | 需要回归测试核心场景 |
| 6 | `test(saas/tenant-adaptation): verify tenant isolation across system core flows` | 增加 system 主线租户隔离测试 | 确认业务层租户化真正完成 | 下一步进入平台能力阶段 |

---

## 阶段七 · 筑平台：基础设施能力

### 阶段目标
把系统从“能做管理”升级为“能支撑研发和运维的平台”。

### 功能分支：`platform/config-log`
作用：先补配置中心与接口日志。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(platform/config-log): add config table sql` | 增加参数配置表结构 | 配置中心有数据模型 | DO / Mapper 还未建立 |
| 2 | `feat(platform/config-log): add config data object and mapper` | 增加配置 DO 和 Mapper | 数据访问链打通 | service 还未建立 |
| 3 | `feat(platform/config-log): add config service and key uniqueness validation` | 增加配置服务和唯一性校验 | 参数配置可维护 | system 模块还未消费 |
| 4 | `feat(platform/config-log): add config admin controller` | 暴露配置管理接口 | 配置中心从后台可操作 | API 日志链还没接上 |
| 5 | `feat(platform/config-log): integrate system module with config api` | 让 system 读取配置中心 | 参数配置真正进入业务主线 | 访问日志和错误日志还未建立 |
| 6 | `feat(platform/config-log): add api access log and api error log tables sql` | 增加 API 日志相关表结构 | 可观测性有数据模型 | DO / Mapper 还未建立 |
| 7 | `feat(platform/config-log): add api access log and error log services` | 增加访问日志和错误日志服务 | API 请求和异常开始结构化记录 | controller 还未暴露 |
| 8 | `feat(platform/config-log): add api log admin controllers` | 暴露 API 日志管理接口 | 平台具备日志运维入口 | 需要测试日志流水 |
| 9 | `test(platform/config-log): add config and api log service tests` | 补配置与 API 日志测试 | 平台基础能力更稳 | 下一步进入任务调度 |

### 功能分支：`platform/job-scheduler`
作用：把 Quartz 做成平台任务中心。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(platform/job-scheduler): add quartz dependencies and local config` | 接入 Quartz 依赖和本地配置 | 任务调度开始具备引擎前提 | 平台抽象还没建立 |
| 2 | `feat(platform/job-scheduler): add job handler abstraction` | 增加 JobHandler 抽象 | 业务不必直接碰 Quartz 原生接口 | 调度管理器还缺失 |
| 3 | `feat(platform/job-scheduler): add scheduler manager wrapper` | 增加调度管理器 | 平台层开始有统一调度入口 | 任务表结构还没建立 |
| 4 | `feat(platform/job-scheduler): add infra job and job-log tables sql` | 增加任务和任务日志表结构 | 任务中心有数据模型 | DO / Mapper 还未建立 |
| 5 | `feat(platform/job-scheduler): add job and job-log data objects` | 增加任务和日志 DO | 模型层建立 | Mapper 还未建立 |
| 6 | `feat(platform/job-scheduler): add job and job-log mappers` | 增加任务和日志 Mapper | 数据访问链打通 | 任务创建流程还未建立 |
| 7 | `feat(platform/job-scheduler): add job create flow` | 增加任务创建逻辑 | 平台开始能新增任务 | 更新流程还未建立 |
| 8 | `feat(platform/job-scheduler): add job update flow` | 增加任务更新逻辑 | 任务定义可维护 | 启停逻辑还缺失 |
| 9 | `feat(platform/job-scheduler): add job status start pause flow` | 增加任务启停逻辑 | 任务调度开始可控 | 触发和同步还没补 |
| 10 | `feat(platform/job-scheduler): add job trigger and sync flow` | 增加手动触发和同步逻辑 | 平台开始具备运维能力 | 日志查询接口还未对外暴露 |
| 11 | `feat(platform/job-scheduler): add job log query api` | 增加任务日志查询接口 | 任务执行不再黑盒 | 管理 controller 还需收口 |
| 12 | `feat(platform/job-scheduler): add job admin controllers` | 增加任务管理控制器 | 定时任务平台基本可用 | 需要测试主要链路 |
| 13 | `test(platform/job-scheduler): add scheduler and job service tests` | 补任务中心测试 | 降低调度能力回归风险 | 下一步进入文件存储 |

### 功能分支：`platform/file-storage`
作用：建立统一文件抽象与存储管理。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(platform/file-storage): add file-config file and file-content tables sql` | 增加文件配置和文件记录表结构 | 文件平台有数据模型 | DO / Mapper 还未建立 |
| 2 | `feat(platform/file-storage): add file related data objects` | 增加文件相关 DO | 模型层建立 | Mapper 还未建立 |
| 3 | `feat(platform/file-storage): add file related mappers` | 增加文件相关 Mapper | 数据访问链打通 | 客户端抽象还没建立 |
| 4 | `feat(platform/file-storage): add file client abstraction` | 建立文件客户端抽象 | 文件存储开始脱离本地磁盘绑定 | 具体客户端还没有 |
| 5 | `feat(platform/file-storage): add local file client` | 增加本地文件客户端 | 本地开发可先跑通 | 云存储策略还未加入 |
| 6 | `feat(platform/file-storage): add s3 file client` | 增加 S3 客户端 | 云对象存储策略进入体系 | FTP / SFTP 还缺失 |
| 7 | `feat(platform/file-storage): add ftp and sftp file clients` | 增加 FTP / SFTP 客户端 | 文件存储策略更接近源码能力 | 业务服务还未建立 |
| 8 | `feat(platform/file-storage): add file config service` | 增加文件配置服务 | 平台可管理存储配置 | 上传服务还未建立 |
| 9 | `feat(platform/file-storage): add file upload service` | 增加上传主线 | 文件开始能进入平台 | 删除和读取能力还没补 |
| 10 | `feat(platform/file-storage): add file delete and content fetch service` | 增加删除和读取能力 | 文件开始可全生命周期管理 | 预签名能力还没补 |
| 11 | `feat(platform/file-storage): add presigned put and get url service` | 增加预签名上传和访问能力 | 支持前端直传等高级场景 | controller 还未对外开放 |
| 12 | `feat(platform/file-storage): add admin and app file controllers` | 增加管理端和应用端文件接口 | 文件平台真正可用 | 测试还需补齐 |
| 13 | `test(platform/file-storage): add file client and file service tests` | 补文件平台测试 | 存储抽象与业务链更稳 | 下一步进入数据源和代码生成 |

### 功能分支：`platform/datasource-codegen`
作用：实现研发效率工具链。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(platform/datasource-codegen): add datasource-config table sql` | 增加数据源配置表结构 | 代码生成器开始脱离主库硬编码 | codegen 表结构还没有 |
| 2 | `feat(platform/datasource-codegen): add codegen-table and codegen-column tables sql` | 增加代码生成元数据表结构 | 代码生成器有中间模型存储 | DO / Mapper 还没建立 |
| 3 | `feat(platform/datasource-codegen): add datasource and codegen data objects` | 增加数据源和 codegen DO | 模型层建立 | Mapper 还没建立 |
| 4 | `feat(platform/datasource-codegen): add datasource and codegen mappers` | 增加相关 Mapper | 数据访问链打通 | 数据源校验服务还没补 |
| 5 | `feat(platform/datasource-codegen): add datasource connection validation service` | 增加连接测试逻辑 | 非法数据源可提前拦截 | 表结构解析还没接入 |
| 6 | `feat(platform/datasource-codegen): add database table introspection service` | 增加库表结构解析服务 | 平台开始能理解数据库结构 | codegen builder 还没建立 |
| 7 | `feat(platform/datasource-codegen): add codegen builder for table metadata` | 增加 codegen 元数据构建器 | 数据库表开始转成平台模型 | 导入流程还没建立 |
| 8 | `feat(platform/datasource-codegen): add codegen import table flow` | 增加表导入逻辑 | codegen 开始有真实入口 | 字段导入还没补 |
| 9 | `feat(platform/datasource-codegen): add codegen import column flow` | 增加字段导入逻辑 | 元数据更完整 | 更新和同步还没补 |
| 10 | `feat(platform/datasource-codegen): add codegen update metadata flow` | 增加元数据修改逻辑 | 平台可调整生成配置 | 从库同步还没补 |
| 11 | `feat(platform/datasource-codegen): add codegen sync from db flow` | 增加从数据库同步逻辑 | 表结构变化可持续维护 | 删除流程还未建立 |
| 12 | `feat(platform/datasource-codegen): add codegen delete flow` | 增加删除逻辑 | codegen 元数据可清理 | 模板渲染还没接入 |
| 13 | `feat(platform/datasource-codegen): add template engine and render flow` | 接模板引擎与渲染流程 | 代码生成开始真正产出结果 | 预览和下载还没补 |
| 14 | `feat(platform/datasource-codegen): add preview and download apis` | 增加预览和下载接口 | 代码生成器主链完成 | 需要测试多条核心流程 |
| 15 | `test(platform/datasource-codegen): add datasource and codegen service tests` | 补数据源和 codegen 测试 | 研发工具链更稳 | 下一步进入 Redis 监控 |

### 功能分支：`platform/redis-observability`
作用：补上平台对 Redis 的运维可见性。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(platform/redis-observability): add redis monitor query service` | 增加 Redis 查询服务 | Redis 开始可被平台观察 | key 统计还没补 |
| 2 | `feat(platform/redis-observability): add key stats and usage analysis` | 增加 key 统计和使用情况分析 | 缓存不再是黑盒 | 管理接口还没对外暴露 |
| 3 | `feat(platform/redis-observability): add redis monitor admin controller` | 增加 Redis 监控接口 | 平台具备 Redis 运维入口 | 测试还缺失 |
| 4 | `test(platform/redis-observability): add redis monitor service tests` | 补 Redis 监控测试 | 平台底座更加完整 | 下一步进入 BPM 阶段 |

---

## 阶段八 · 流转：BPM 工作流主线

### 阶段目标
在已有用户、权限、租户、平台能力的基础上，把 Flowable 工作流真正接入业务系统。

### 功能分支：`workflow/engine-bootstrap`
作用：先让 Flowable 进入工程，再抽出 BPM 模块边界。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(workflow/engine-bootstrap): add bpm module and flowable dependencies` | 创建 BPM 模块并接入 Flowable 依赖 | 工作流开始有独立承载模块 | 配置和 profile 还没建立 |
| 2 | `feat(workflow/engine-bootstrap): add flowable local profile config` | 增加本地 Flowable 配置 | 引擎开始具备启动条件 | 表初始化策略还需完善 |
| 3 | `feat(workflow/engine-bootstrap): configure flowable schema and history behavior` | 配置表初始化和历史级别 | 工作流基础行为开始稳定 | BPM 与 system 依赖关系还需明确 |
| 4 | `feat(workflow/engine-bootstrap): wire bpm module package scan and starter loading` | 把 BPM 模块接入主容器扫描 | server 容器开始识别 BPM 模块 | 基础服务和 API 还未建立 |
| 5 | `feat(workflow/engine-bootstrap): add bpm base constants and shared dto package` | 增加 BPM 基础常量和共享 DTO 目录 | 后续定义 / 实例 / 任务模块有统一基础 | 还需要测试引擎启动 |
| 6 | `test(workflow/engine-bootstrap): verify bpm engine startup in local profile` | 验证 Flowable 引擎可正常启动 | 避免把引擎问题拖到业务阶段才发现 | 下一步进入分类 / 表单 / 模型 |

### 功能分支：`workflow/form-category-model`
作用：先搭流程资源准备区。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(workflow/form-category-model): add bpm category and bpm form tables sql` | 增加分类和表单表结构 | 流程资源开始有平台模型 | 模型表结构还没补 |
| 2 | `feat(workflow/form-category-model): add bpm model related tables sql` | 增加流程模型相关表结构 | 简单设计器 / BPMN 模型有承载点 | DO 还没建立 |
| 3 | `feat(workflow/form-category-model): add category form and model data objects` | 增加分类、表单、模型 DO | 模型层建立 | Mapper 还没建立 |
| 4 | `feat(workflow/form-category-model): add category form and model mappers` | 增加相关 Mapper | 数据访问链打通 | 服务层还没建立 |
| 5 | `feat(workflow/form-category-model): add process category service` | 增加流程分类服务 | 分类开始可维护 | 表单服务还缺失 |
| 6 | `feat(workflow/form-category-model): add process form service` | 增加流程表单服务 | 流程申请表单开始可配置 | 字段 DTO 还没补 |
| 7 | `feat(workflow/form-category-model): add form field dto and mapping rules` | 增加表单字段 DTO 和转换规则 | 表单结构表达更清晰 | 流程模型服务还没建立 |
| 8 | `feat(workflow/form-category-model): add process model service` | 增加流程模型服务 | 模型开始可维护 | 简单设计器 / BPMN 元信息仍未区分 |
| 9 | `feat(workflow/form-category-model): add simple model metadata handling` | 处理简单设计器元信息 | 简单设计器能力进入体系 | BPMN 元信息还未接入 |
| 10 | `feat(workflow/form-category-model): add bpmn metadata handling` | 处理 BPMN 元信息 | 双模型能力开始贴近源码 | controller 还未对外暴露 |
| 11 | `feat(workflow/form-category-model): add category form and model controllers` | 增加分类、表单、模型控制器 | BPM 准备区从后台可管理 | 需要测试主要服务 |
| 12 | `test(workflow/form-category-model): add category form and model service tests` | 补 BPM 资源准备区测试 | 为定义部署阶段打稳基础 | 下一步进入定义部署 |

### 功能分支：`workflow/definition-deploy`
作用：把模型转成真正可运行的流程定义。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(workflow/definition-deploy): add process definition query facade` | 增加流程定义查询服务 | 已部署定义可以被平台感知 | 部署动作还没建立 |
| 2 | `feat(workflow/definition-deploy): add model to definition deploy flow` | 增加模型部署为流程定义逻辑 | 流程开始具备运行资格 | 状态控制还未补 |
| 3 | `feat(workflow/definition-deploy): add definition suspend and activate flow` | 增加定义启停逻辑 | 已上线流程定义开始可控 | 版本与预览能力还不完整 |
| 4 | `feat(workflow/definition-deploy): add definition version and metadata query` | 增加版本与元数据查询 | 定义管理更贴近真实使用 | BPMN / 简单视图预览还没补 |
| 5 | `feat(workflow/definition-deploy): add bpmn xml and model preview api` | 增加 BPMN 预览能力 | 管理员可以看到流程结构 | 图片 / 简单设计器视图仍可继续补 |
| 6 | `feat(workflow/definition-deploy): add simple model preview api` | 增加简单设计器视图预览 | 双设计器视图能力基本完整 | controller 还需统一收口 |
| 7 | `feat(workflow/definition-deploy): add process definition admin controller` | 暴露流程定义管理接口 | 定义部署和管理真正可用 | 需要测试部署链路 |
| 8 | `test(workflow/definition-deploy): add definition deploy and state tests` | 补定义部署和状态测试 | 为实例和任务阶段打稳基础 | 下一步进入实例与任务 |

### 功能分支：`workflow/process-instance-task`
作用：建立审批中心主线。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(workflow/process-instance-task): add process instance query facade` | 增加流程实例查询能力 | 流程运行结果开始可查看 | 发起流程逻辑还没补 |
| 2 | `feat(workflow/process-instance-task): add process instance create command` | 增加流程发起逻辑 | 流程从可部署进入可运行 | 取消流程还未建立 |
| 3 | `feat(workflow/process-instance-task): add process instance cancel command` | 增加流程取消逻辑 | 流程运行开始具备控制能力 | 待办查询还没补 |
| 4 | `feat(workflow/process-instance-task): add todo task query` | 增加待办任务查询 | 审批人开始知道该做什么 | 已办视角还缺失 |
| 5 | `feat(workflow/process-instance-task): add done task query` | 增加已办任务查询 | 审批历史开始可追踪 | 详情查询还没补 |
| 6 | `feat(workflow/process-instance-task): add task detail and approval detail query` | 增加任务详情和审批详情查询 | 审批链开始可读 | 具体动作还没接入 |
| 7 | `feat(workflow/process-instance-task): add approve action` | 增加审批通过动作 | 流程开始真正可流转 | 驳回 / 退回还未补 |
| 8 | `feat(workflow/process-instance-task): add reject and return actions` | 增加驳回和退回动作 | 审批链更符合真实场景 | 转办和委派还缺失 |
| 9 | `feat(workflow/process-instance-task): add transfer and delegate actions` | 增加转办和委派 | 审批中心更接近生产形态 | 加签 / 减签还未接入 |
| 10 | `feat(workflow/process-instance-task): add sign create and sign delete actions` | 增加加签和减签动作 | 复杂审批行为开始可支持 | 流程轨迹和活动视图还没补 |
| 11 | `feat(workflow/process-instance-task): add process trace and activity view` | 增加流程轨迹和活动视图 | 审批链条开始可视化 | 需要整体流程测试 |
| 12 | `test(workflow/process-instance-task): add process instance and task flow tests` | 补实例与任务主线测试 | 核心 BPM 流转链更稳 | 下一步进入业务样例 |

### 功能分支：`workflow/oa-leave-demo`
作用：用一个最小业务样例把 BPM 和业务表真正绑定起来。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(workflow/oa-leave-demo): add oa leave table sql` | 增加请假单表结构 | BPM 有真实业务承载点 | DO / Mapper 还未建立 |
| 2 | `feat(workflow/oa-leave-demo): add oa leave data object and mapper` | 增加请假单 DO 和 Mapper | 数据访问链打通 | service 还没建立 |
| 3 | `feat(workflow/oa-leave-demo): add leave create query and update service` | 增加请假单服务 | 请假业务开始可维护 | 状态语义还不清晰 |
| 4 | `feat(workflow/oa-leave-demo): add leave status enum and mapping rules` | 增加请假单状态枚举和映射 | 业务状态更可读 | 流程发起还未绑定业务 |
| 5 | `feat(workflow/oa-leave-demo): bind leave creation to process instance start` | 创建请假单时自动发起流程 | BPM 与业务单真正连起来 | 业务主键关联还没补 |
| 6 | `feat(workflow/oa-leave-demo): add leave process business key association` | 增加业务主键与流程实例关联 | 后续状态回写有明确定位 | 审批结果回写还未接入 |
| 7 | `feat(workflow/oa-leave-demo): add leave status listener for approval result` | 用监听器回写审批结果 | 流程状态和业务状态开始一致 | 查询接口还需要补 |
| 8 | `feat(workflow/oa-leave-demo): add leave list and detail query api` | 增加请假单列表和详情接口 | 样例业务真正可操作 | controller 还需收口 |
| 9 | `feat(workflow/oa-leave-demo): add leave admin controller` | 暴露请假单后台接口 | BPM 样例可完整演示 | 需要测试业务流程联动 |
| 10 | `test(workflow/oa-leave-demo): add leave process linkage tests` | 补请假单与流程联动测试 | 样例业务更可靠 | 下一步进入表达式和监听器扩展 |

### 功能分支：`workflow/expression-listener-group`
作用：补 BPM 平台化所需的高级配置能力。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(workflow/expression-listener-group): add user group tables sql` | 增加用户组表结构 | 审批人分组开始有数据模型 | DO / Mapper 还未建立 |
| 2 | `feat(workflow/expression-listener-group): add user group data object mapper and service` | 增加用户组模型、Mapper、服务 | 用户组开始可维护 | 表达式能力还未进入体系 |
| 3 | `feat(workflow/expression-listener-group): add process expression tables and models` | 增加流程表达式数据模型 | 路由动态化有承载点 | 服务与 controller 还未建立 |
| 4 | `feat(workflow/expression-listener-group): add process expression service and controller` | 增加流程表达式管理能力 | 流程路由开始可配置 | 监听器能力还没接入 |
| 5 | `feat(workflow/expression-listener-group): add process listener tables and models` | 增加流程监听器模型 | 流程事件开始有平台配置基础 | 服务实现还没补 |
| 6 | `feat(workflow/expression-listener-group): add process listener service and controller` | 增加监听器管理能力 | BPM 开始具备事件编排能力 | 消息通知挂点还需补上 |
| 7 | `feat(workflow/expression-listener-group): add task created approved rejected timeout message hooks` | 增加任务创建、审批结果、超时等消息挂点 | BPM 开始能联动消息体系 | 需要测试高级配置行为 |
| 8 | `test(workflow/expression-listener-group): add expression listener and group tests` | 补高级 BPM 配置测试 | BPM 平台化能力更稳 | 下一步进入消息和开放身份阶段 |

---

## 阶段九 · 补强：消息、开放身份与异步化

### 阶段目标
把 system 的外围主干补齐，让平台更接近源码真实形态。

### 功能分支：`extension/sms-mail-notify`
作用：补短信、邮件与通知主线。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(extension/sms-mail-notify): add mail account and template tables sql` | 增加邮件账号和模板表结构 | 邮件链开始有数据模型 | DO / Mapper 还未建立 |
| 2 | `feat(extension/sms-mail-notify): add mail data objects and mappers` | 增加邮件相关 DO 和 Mapper | 数据访问链打通 | 服务还未建立 |
| 3 | `feat(extension/sms-mail-notify): add mail account and template services` | 增加邮件账号和模板服务 | 邮件配置开始可维护 | 发送日志还没补 |
| 4 | `feat(extension/sms-mail-notify): add mail log and mail send service` | 增加邮件日志和发送服务 | 邮件主线开始完整 | controller 还未建立 |
| 5 | `feat(extension/sms-mail-notify): add sms channel and template tables sql` | 增加短信渠道和模板表结构 | 短信链开始有数据模型 | DO / Mapper 还未建立 |
| 6 | `feat(extension/sms-mail-notify): add sms data objects and mappers` | 增加短信相关 DO 和 Mapper | 数据访问链打通 | 服务还未建立 |
| 7 | `feat(extension/sms-mail-notify): add sms channel template and log services` | 增加短信服务 | 短信模板和发送日志开始可用 | 验证码服务还未补 |
| 8 | `feat(extension/sms-mail-notify): add sms code service and auth integration hooks` | 增加短信验证码服务并预留认证挂点 | 短信开始服务认证场景 | 通知模板与消息通道还需协同 |
| 9 | `feat(extension/sms-mail-notify): connect notify template with mail and sms dispatch` | 把通知模板和邮件短信发送串起来 | 消息能力不再孤立 | controller 与测试还需补全 |
| 10 | `feat(extension/sms-mail-notify): add sms mail and notify admin controllers` | 暴露短信、邮件、通知管理接口 | 消息主线真正可用 | 需要测试整条链路 |
| 11 | `test(extension/sms-mail-notify): add sms mail and notify service tests` | 补消息通道主线测试 | 降低后续 BPM 联动风险 | 下一步进入 OAuth2 与社交登录 |

### 功能分支：`extension/oauth2-social`
作用：补开放身份能力。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(extension/oauth2-social): add oauth2 client and approve tables sql` | 增加 OAuth2 client 与授权确认表结构 | 开放身份开始有数据模型 | token 表结构还未整理 |
| 2 | `feat(extension/oauth2-social): add oauth2 code access token and refresh token tables sql` | 增加 OAuth2 token 相关表结构 | 标准授权流程有承载点 | DO / Mapper 还未建立 |
| 3 | `feat(extension/oauth2-social): add oauth2 data objects and mappers` | 增加 OAuth2 DO 和 Mapper | 数据访问链打通 | 服务层还未建立 |
| 4 | `feat(extension/oauth2-social): add oauth2 client service` | 增加 client 管理服务 | client 开始可维护 | approve 逻辑还没补 |
| 5 | `feat(extension/oauth2-social): add oauth2 approve service` | 增加授权确认逻辑 | 授权码模式前置环节建立 | code 流程还没补 |
| 6 | `feat(extension/oauth2-social): add oauth2 code service` | 增加授权码逻辑 | 授权码链路开始可用 | token 签发和校验还没补 |
| 7 | `feat(extension/oauth2-social): add oauth2 token issue refresh and check service` | 增加 token 签发、刷新、校验 | OAuth2 主线基本完整 | open controller 还未建立 |
| 8 | `feat(extension/oauth2-social): add oauth2 open and admin controllers` | 暴露 OAuth2 管理和开放接口 | 平台开始具备标准授权接口 | 社交身份还未接入 |
| 9 | `feat(extension/oauth2-social): add social client and social user tables sql` | 增加社交客户端与社交用户表结构 | 第三方身份接入开始有模型 | DO / Mapper 还未建立 |
| 10 | `feat(extension/oauth2-social): add social data objects mappers and services` | 增加社交模型、Mapper、服务 | 社交绑定开始可维护 | 登录流程还没接入 |
| 11 | `feat(extension/oauth2-social): add social bind and social login flow` | 增加社交绑定和社交登录 | 登录方式扩展到第三方身份 | 需要 controller 与测试收口 |
| 12 | `feat(extension/oauth2-social): add social admin controllers` | 暴露社交管理接口 | 后台开始可维护社交能力 | 需要完整测试 |
| 13 | `test(extension/oauth2-social): add oauth2 and social service tests` | 补开放身份测试 | 降低认证链扩展回归风险 | 下一步进入异步集成 |

### 功能分支：`extension/mq-async-integration`
作用：把消息发送与部分平台动作改成异步。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `feat(extension/mq-async-integration): add redis mq baseline and common event models` | 建立 Redis MQ 基线与通用事件模型 | 异步化开始有基础设施 | 生产者还未建立 |
| 2 | `feat(extension/mq-async-integration): add notify sms and mail event producers` | 增加通知、短信、邮件事件生产者 | 发送链路开始脱离主线程 | 消费者还未建立 |
| 3 | `feat(extension/mq-async-integration): add notify sms and mail event consumers` | 增加事件消费者 | 消息发送真正异步化 | BPM 事件还没挂进来 |
| 4 | `feat(extension/mq-async-integration): add bpm event publishing hooks` | 把 BPM 的任务和审批事件接进 MQ | 工作流开始与消息平台联动 | 仍需要整体联调测试 |
| 5 | `test(extension/mq-async-integration): add async event flow tests` | 增加异步链路测试 | 平台异步化更可靠 | 下一步进入收官阶段 |

---

## 阶段十 · 收官：测试、文档、里程碑

### 阶段目标
把学习仓库从“能跑”整理成“能复盘、能演进、能维护”。

### 功能分支：`finish/refactor-tests`
作用：清理边界与补齐测试。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `refactor(finish/refactor-tests): align package names and module boundaries` | 统一命名和包边界 | 阶段式开发造成的结构漂移被收口 | 模块依赖方向还需校验 |
| 2 | `refactor(finish/refactor-tests): review inter-module dependencies and remove accidental coupling` | 梳理模块依赖并移除误耦合 | 架构边界更清晰 | 关键测试覆盖仍不足 |
| 3 | `test(finish/refactor-tests): backfill auth and permission integration tests` | 补认证和权限整合测试 | 核心登录链更稳 | 租户和 infra 测试还要补 |
| 4 | `test(finish/refactor-tests): backfill tenant and infra integration tests` | 补租户和平台能力测试 | SaaS 和 infra 主线更稳 | BPM 测试还需补齐 |
| 5 | `test(finish/refactor-tests): backfill bpm end-to-end smoke tests` | 补 BPM 端到端烟雾测试 | 工作流主线可验证 | 还需要测试收尾整理 |
| 6 | `chore(finish/refactor-tests): consolidate test fixtures and CI-like local verification script` | 整理测试夹具和本地验证脚本 | 测试执行更可重复 | 下一步进入文档里程碑阶段 |

### 功能分支：`finish/docs-milestones`
作用：把整个学习过程文档化。

| 序号 | commit | 当前功能 | 解决问题 | 下一步 / 新问题 |
| --- | --- | --- | --- | --- |
| 1 | `docs(finish/docs-milestones): write architecture map and module dependency guide` | 整理架构图和模块依赖图 | 仓库从代码集合变成学习档案 | 分支图和学习路径还需补 |
| 2 | `docs(finish/docs-milestones): write branch learning guide and commit conventions` | 补分支图、commit 规范、学习顺序 | 后续回看更容易复盘 | 与源码差异说明还未补 |
| 3 | `docs(finish/docs-milestones): record gaps between replica and source project` | 写清楚最小实现与源码差距 | 避免误把学习版当成完整源码复刻 | 阶段快照还没建立 |
| 4 | `chore(finish/docs-milestones): tag phase milestones and checkpoints` | 为各阶段打 tag | 学习成果可回看可回滚 | 还需要记录实际执行偏差 |
| 5 | `docs(finish/docs-milestones): add execution-log and deviation-log templates` | 增加执行记录与偏差记录模板 | 计划文档可演化成学习档案 | 主干 + BPM 学习路线至此闭环 |

---

## 7. 推荐的学习顺序结论

如果只看一句话版本，最适合你的顺序是：

1. 先起盘：骨架、BOM、启动容器
2. 再立规：统一返回、异常、API 路由、Swagger
3. 再落地：MyBatis、BaseDO、Redis、测试基建
4. 再守门：安全链、后台登录、验证码
5. 再定组织：用户、部门、岗位、角色、菜单、数据权限
6. 再进化：多租户上下文、套餐、租户管理员初始化、业务全面租户化
7. 再筑平台：配置、日志、任务、文件、数据源、代码生成、Redis 监控
8. 再流转：Flowable、流程表单、模型、定义、实例、任务、OA 请假、表达式、监听器
9. 再补强：短信、邮件、OAuth2、社交登录、MQ 异步
10. 最后收官：测试、文档、阶段 tag

这条顺序同时满足：
- 代码书写顺序
- 系统运行依赖顺序
- 你希望的“阶段 + 功能 + commit 系列”学习方式

---

## 8. 每个阶段的验收标准

每个阶段至少要满足：
- 有阶段名，而不是只有编号
- 至少包含 2 个以上功能分支
- 每个功能分支都有 commit 级清单
- 每个 commit 都尽量能说清楚“当前功能 / 解决问题 / 下一步”
- 阶段结束时仓库处于可运行、可验证、可讲解状态

### 尤其对 BPM 阶段的验收要求
BPM 阶段至少要达成：
- Flowable 能正常启动
- 有可管理的流程分类、表单、模型、定义
- 有可发起的流程实例
- 有可审批的任务中心
- 有一个真实业务样例，例如请假单
- 有业务状态与流程状态联动

---

## 9. 后续维护建议

这份文档现在是“计划版”。你真正开始复刻后，建议继续往下维护两块内容：
- `## 实际执行记录`
- `## 偏离计划说明`

每开始一个功能分支时，补三样东西：
- 实际分支名
- 实际 commit 列表
- 与当前计划不一致的地方

这样它最后会从“学习计划”，升级成“你的复刻学习档案”。
