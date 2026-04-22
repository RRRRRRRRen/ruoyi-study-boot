## 阶段八 · 流转：BPM 工作流主线

### 功能分支：`workflow/form-category-model`

作用：先搭流程资源准备区。

| 序号 | commit                                                                          | 当前功能             | 解决问题                | 下一步 / 新问题            |
|----|---------------------------------------------------------------------------------|------------------|---------------------|----------------------|
| 1  | `feat(workflow/form-category-model): add bpm category and bpm form tables sql`  | 增加分类和表单表结构       | 流程资源开始有平台模型         | 模型表结构还没补             |
| 2  | `feat(workflow/form-category-model): add bpm model related tables sql`          | 增加流程模型相关表结构      | 简单设计器 / BPMN 模型有承载点 | DO 还没建立              |
| 3  | `feat(workflow/form-category-model): add category form and model data objects`  | 增加分类、表单、模型 DO    | 模型层建立               | Mapper 还没建立          |
| 4  | `feat(workflow/form-category-model): add category form and model mappers`       | 增加相关 Mapper      | 数据访问链打通             | 服务层还没建立              |
| 5  | `feat(workflow/form-category-model): add process category service`              | 增加流程分类服务         | 分类开始可维护             | 表单服务还缺失              |
| 6  | `feat(workflow/form-category-model): add process form service`                  | 增加流程表单服务         | 流程申请表单开始可配置         | 字段 DTO 还没补           |
| 7  | `feat(workflow/form-category-model): add form field dto and mapping rules`      | 增加表单字段 DTO 和转换规则 | 表单结构表达更清晰           | 流程模型服务还没建立           |
| 8  | `feat(workflow/form-category-model): add process model service`                 | 增加流程模型服务         | 模型开始可维护             | 简单设计器 / BPMN 元信息仍未区分 |
| 9  | `feat(workflow/form-category-model): add simple model metadata handling`        | 处理简单设计器元信息       | 简单设计器能力进入体系         | BPMN 元信息还未接入         |
| 10 | `feat(workflow/form-category-model): add bpmn metadata handling`                | 处理 BPMN 元信息      | 双模型能力开始贴近源码         | controller 还未对外暴露    |
| 11 | `feat(workflow/form-category-model): add category form and model controllers`   | 增加分类、表单、模型控制器    | BPM 准备区从后台可管理       | 需要测试主要服务             |
| 12 | `test(workflow/form-category-model): add category form and model service tests` | 补 BPM 资源准备区测试    | 为定义部署阶段打稳基础         | 下一步进入定义部署            |
