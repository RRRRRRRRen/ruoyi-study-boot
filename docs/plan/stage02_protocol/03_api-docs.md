## 阶段二 · 立规：公共协议与 Web 规范

### 功能分支：`protocol/api-docs`

作用：把接口变成可看、可查、可分组的文档。

| 序号 | commit                                                                    | 当前功能           | 解决问题         | 下一步 / 新问题  |
|----|---------------------------------------------------------------------------|----------------|--------------|------------|
| 1  | `feat(protocol/api-docs): add springdoc dependency and base config`       | 接入 OpenAPI 文档  | 接口不再只能读代码理解  | 还没有可视化 UI  |
| 2  | `feat(protocol/api-docs): add knife4j integration`                        | 接入 Knife4j     | 文档阅读体验提升     | 模块分组规则还不完整 |
| 3  | `feat(protocol/api-docs): add admin and app grouped docs rules`           | 配置管理端 / 应用端分组  | 文档开始贴合真实架构边界 | 文档元信息还没统一  |
| 4  | `feat(protocol/api-docs): add swagger meta info and project info binding` | 补标题、描述、版本、联系信息 | 文档具备平台化展示能力  | 还没有校验文档入口  |
| 5  | `test(protocol/api-docs): verify doc exposure and grouping`               | 验证文档入口和分组行为    | 确认文档功能不是配置假象 | 下一步进入数据阶段  |
