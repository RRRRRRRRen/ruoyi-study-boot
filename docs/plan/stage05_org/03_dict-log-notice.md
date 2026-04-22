## 阶段五 · 定组织：用户组织与权限主线

### 功能分支：`org/dict-log-notice`

作用：补 system 主线里最常用的公共业务。

| 序号 | commit                                                                       | 当前功能             | 解决问题                | 下一步 / 新问题        |
|----|------------------------------------------------------------------------------|------------------|---------------------|------------------|
| 1  | `feat(org/dict-log-notice): add dict type and dict data tables sql`          | 增加字典相关表结构        | 业务配置项开始有统一数据模型      | DO 和 Mapper 还未建立 |
| 2  | `feat(org/dict-log-notice): add dict data objects and mappers`               | 增加字典 DO 与 Mapper | 数据访问链打通             | 字典服务还未建立         |
| 3  | `feat(org/dict-log-notice): add dict type and dict data services`            | 增加字典管理服务         | 字典开始可维护             | 缓存读取还没接入         |
| 4  | `feat(org/dict-log-notice): add dict cache and app query api`                | 接入字典缓存与应用端查询接口   | 字典开始成为通用基础设施        | 日志查询侧还未建立        |
| 5  | `feat(org/dict-log-notice): add login log query service and controller`      | 增加登录日志查询能力       | 认证行为可追踪             | 操作日志还没有          |
| 6  | `feat(org/dict-log-notice): add operate log query service and controller`    | 增加操作日志查询能力       | 管理端审计更完整            | 公告和通知还未接入        |
| 7  | `feat(org/dict-log-notice): add notice management`                           | 增加公告模型、服务、接口     | 平台具备基础公告能力          | 站内通知模板和消息仍缺失     |
| 8  | `feat(org/dict-log-notice): add notify template and notify message baseline` | 增加通知模板和站内消息基础能力  | 后续短信、邮件、BPM 抄送有通用基础 | 需要补测试            |
| 9  | `test(org/dict-log-notice): add dict log and notice service tests`           | 补公共业务测试          | 降低系统公共模块回归风险        | 下一步进入租户阶段        |
