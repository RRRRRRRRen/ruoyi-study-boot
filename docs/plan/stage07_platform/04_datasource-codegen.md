## 阶段七 · 筑平台：基础设施能力

### 功能分支：`platform/datasource-codegen`

作用：实现研发效率工具链。

| 序号 | commit                                                                               | 当前功能              | 解决问题            | 下一步 / 新问题            |
|----|--------------------------------------------------------------------------------------|-------------------|-----------------|----------------------|
| 1  | `feat(platform/datasource-codegen): add datasource-config table sql`                 | 增加数据源配置表结构        | 代码生成器开始脱离主库硬编码  | codegen 表结构还没有       |
| 2  | `feat(platform/datasource-codegen): add codegen-table and codegen-column tables sql` | 增加代码生成元数据表结构      | 代码生成器有中间模型存储    | DO / Mapper 还没建立     |
| 3  | `feat(platform/datasource-codegen): add datasource and codegen data objects`         | 增加数据源和 codegen DO | 模型层建立           | Mapper 还没建立          |
| 4  | `feat(platform/datasource-codegen): add datasource and codegen mappers`              | 增加相关 Mapper       | 数据访问链打通         | 数据源校验服务还没补           |
| 5  | `feat(platform/datasource-codegen): add datasource connection validation service`    | 增加连接测试逻辑          | 非法数据源可提前拦截      | 表结构解析还没接入            |
| 6  | `feat(platform/datasource-codegen): add database table introspection service`        | 增加库表结构解析服务        | 平台开始能理解数据库结构    | codegen builder 还没建立 |
| 7  | `feat(platform/datasource-codegen): add codegen builder for table metadata`          | 增加 codegen 元数据构建器 | 数据库表开始转成平台模型    | 导入流程还没建立             |
| 8  | `feat(platform/datasource-codegen): add codegen import table flow`                   | 增加表导入逻辑           | codegen 开始有真实入口 | 字段导入还没补              |
| 9  | `feat(platform/datasource-codegen): add codegen import column flow`                  | 增加字段导入逻辑          | 元数据更完整          | 更新和同步还没补             |
| 10 | `feat(platform/datasource-codegen): add codegen update metadata flow`                | 增加元数据修改逻辑         | 平台可调整生成配置       | 从库同步还没补              |
| 11 | `feat(platform/datasource-codegen): add codegen sync from db flow`                   | 增加从数据库同步逻辑        | 表结构变化可持续维护      | 删除流程还未建立             |
| 12 | `feat(platform/datasource-codegen): add codegen delete flow`                         | 增加删除逻辑            | codegen 元数据可清理  | 模板渲染还没接入             |
| 13 | `feat(platform/datasource-codegen): add template engine and render flow`             | 接模板引擎与渲染流程        | 代码生成开始真正产出结果    | 预览和下载还没补             |
| 14 | `feat(platform/datasource-codegen): add preview and download apis`                   | 增加预览和下载接口         | 代码生成器主链完成       | 需要测试多条核心流程           |
| 15 | `test(platform/datasource-codegen): add datasource and codegen service tests`        | 补数据源和 codegen 测试  | 研发工具链更稳         | 下一步进入 Redis 监控       |
