## 阶段六 · 进化：SaaS 租户化

### 阶段目标

让系统从"后台管理系统"升级为"多租户后台平台"。

### 功能分支：`saas/tenant-context`

作用：建立租户技术底座。

| 序号 | commit                                                                          | 当前功能                   | 解决问题              | 下一步 / 新问题         |
|----|---------------------------------------------------------------------------------|------------------------|-------------------|-------------------|
| 1  | `feat(saas/tenant-context): add tenant and tenant-package tables sql`           | 增加租户与租户套餐表结构           | 租户体系开始有数据模型       | DO 还未建立           |
| 2  | `feat(saas/tenant-context): add tenant related data objects`                    | 建立租户相关 DO              | 模型层打底             | 上下文能力还没有          |
| 3  | `feat(saas/tenant-context): add tenant context holder`                          | 增加租户上下文载体              | 系统第一次拥有"当前租户"语义   | 忽略机制还没有           |
| 4  | `feat(saas/tenant-context): add tenant ignore annotation and aspect`            | 增加租户忽略注解               | 特殊接口和逻辑可以显式跳过租户约束 | Web 层还未接入         |
| 5  | `feat(saas/tenant-context): add tenant web filter`                              | 增加租户 WebFilter         | 请求链开始传递租户上下文      | 访问校验还未接入          |
| 6  | `feat(saas/tenant-context): add tenant visit interceptor`                       | 增加租户访问校验拦截器            | 租户状态 / 过期开始影响访问行为 | DB 层还未隔离          |
| 7  | `feat(saas/tenant-context): add tenant database interceptor`                    | 增加租户数据库拦截器             | 查询开始默认带租户条件       | MyBatis Plus 还没挂载 |
| 8  | `feat(saas/tenant-context): register tenant interceptor into mybatis plus`      | 把租户拦截器注册进 MyBatis Plus | DB 隔离真正生效         | 缓存层还没隔离           |
| 9  | `feat(saas/tenant-context): add tenant cache manager strategy`                  | 增加租户缓存隔离策略             | 缓存开始具备租户语义        | Security 层还未感知租户  |
| 10 | `feat(saas/tenant-context): add tenant security filter`                         | 增加租户安全过滤器              | 认证链与租户链开始汇合       | 需要测试四层隔离效果        |
| 11 | `test(saas/tenant-context): verify tenant isolation on web db and cache layers` | 增加租户隔离测试               | 确认多租户技术底座真正生效     | 下一步进入租户套餐和租户管理    |
