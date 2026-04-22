## 阶段七 · 筑平台：基础设施能力

### 阶段目标

把系统从"能做管理"升级为"能支撑研发和运维的平台"。

### 功能分支：`platform/config-log`

作用：先补配置中心与接口日志。

| 序号 | commit                                                                        | 当前功能             | 解决问题             | 下一步 / 新问题        |
|----|-------------------------------------------------------------------------------|------------------|------------------|------------------|
| 1  | `feat(platform/config-log): add config table sql`                             | 增加参数配置表结构        | 配置中心有数据模型        | DO / Mapper 还未建立 |
| 2  | `feat(platform/config-log): add config data object and mapper`                | 增加配置 DO 和 Mapper | 数据访问链打通          | service 还未建立     |
| 3  | `feat(platform/config-log): add config service and key uniqueness validation` | 增加配置服务和唯一性校验     | 参数配置可维护          | system 模块还未消费    |
| 4  | `feat(platform/config-log): add config admin controller`                      | 暴露配置管理接口         | 配置中心从后台可操作       | API 日志链还没接上      |
| 5  | `feat(platform/config-log): integrate system module with config api`          | 让 system 读取配置中心  | 参数配置真正进入业务主线     | 访问日志和错误日志还未建立    |
| 6  | `feat(platform/config-log): add api access log and api error log tables sql`  | 增加 API 日志相关表结构   | 可观测性有数据模型        | DO / Mapper 还未建立 |
| 7  | `feat(platform/config-log): add api access log and error log services`        | 增加访问日志和错误日志服务    | API 请求和异常开始结构化记录 | controller 还未暴露  |
| 8  | `feat(platform/config-log): add api log admin controllers`                    | 暴露 API 日志管理接口    | 平台具备日志运维入口       | 需要测试日志流水         |
| 9  | `test(platform/config-log): add config and api log service tests`             | 补配置与 API 日志测试    | 平台基础能力更稳         | 下一步进入任务调度        |
