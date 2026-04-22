## 阶段八 · 流转：BPM 工作流主线

### 功能分支：`workflow/definition-deploy`

作用：把模型转成真正可运行的流程定义。

| 序号 | commit                                                                        | 当前功能          | 解决问题         | 下一步 / 新问题         |
|----|-------------------------------------------------------------------------------|---------------|--------------|-------------------|
| 1  | `feat(workflow/definition-deploy): add process definition query facade`       | 增加流程定义查询服务    | 已部署定义可以被平台感知 | 部署动作还没建立          |
| 2  | `feat(workflow/definition-deploy): add model to definition deploy flow`       | 增加模型部署为流程定义逻辑 | 流程开始具备运行资格   | 状态控制还未补           |
| 3  | `feat(workflow/definition-deploy): add definition suspend and activate flow`  | 增加定义启停逻辑      | 已上线流程定义开始可控  | 版本与预览能力还不完整       |
| 4  | `feat(workflow/definition-deploy): add definition version and metadata query` | 增加版本与元数据查询    | 定义管理更贴近真实使用  | BPMN / 简单视图预览还没补  |
| 5  | `feat(workflow/definition-deploy): add bpmn xml and model preview api`        | 增加 BPMN 预览能力  | 管理员可以看到流程结构  | 图片 / 简单设计器视图仍可继续补 |
| 6  | `feat(workflow/definition-deploy): add simple model preview api`              | 增加简单设计器视图预览   | 双设计器视图能力基本完整 | controller 还需统一收口 |
| 7  | `feat(workflow/definition-deploy): add process definition admin controller`   | 暴露流程定义管理接口    | 定义部署和管理真正可用  | 需要测试部署链路          |
| 8  | `test(workflow/definition-deploy): add definition deploy and state tests`     | 补定义部署和状态测试    | 为实例和任务阶段打稳基础 | 下一步进入实例与任务        |
