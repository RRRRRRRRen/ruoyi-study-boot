## 阶段三 · 落地：数据与缓存底座

### 阶段目标

让系统具备真实的持久化、缓存与测试基础。

### 功能分支：`data/mybatis-base`

作用：建立统一的数据访问规范。

| 序号 | commit                                                                    | 当前功能                        | 解决问题                | 下一步 / 新问题         |
|----|---------------------------------------------------------------------------|-----------------------------|---------------------|-------------------|
| 1  | `feat(data/mybatis-base): add datasource dependency and local db config`  | 接入数据源依赖和本地 DB 配置            | 系统第一次具备落库前提         | MyBatis Plus 还未启用 |
| 2  | `feat(data/mybatis-base): enable mybatis plus and mapper scan`            | 启用 MyBatis Plus 和 Mapper 扫描 | 数据访问框架开始可用          | 分页插件还没接入          |
| 3  | `feat(data/mybatis-base): add pagination interceptor`                     | 增加分页拦截器                     | 列表查询具备统一分页行为        | 实体基类还没建立          |
| 4  | `feat(data/mybatis-base): add base do with audit fields`                  | 增加 `BaseDO` 与审计字段           | 后续实体不必重复实现审计逻辑      | 自动填充规则还未建立        |
| 5  | `feat(data/mybatis-base): add meta object handler for insert update fill` | 增加自动填充处理器                   | 审计字段可自动赋值           | Mapper 抽象仍然太原始    |
| 6  | `feat(data/mybatis-base): add base mapper x abstraction`                  | 建立 `BaseMapperX`            | 通用 CRUD 和分页风格开始统一   | 常用查询辅助还需补齐        |
| 7  | `feat(data/mybatis-base): add query wrapper helpers and batch helpers`    | 增加常用查询和批量操作辅助               | service 层未来可以少写重复代码 | 仍需要测试兜底           |
| 8  | `test(data/mybatis-base): add mapper and base do smoke tests`             | 增加最小数据层验证                   | 确认 DB 基建真正可跑        | 下一步进入 Redis       |
