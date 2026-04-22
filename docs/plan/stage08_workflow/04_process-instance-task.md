## 阶段八 · 流转：BPM 工作流主线

### 功能分支：`workflow/process-instance-task`

作用：建立审批中心主线。

| 序号 | commit                                                                            | 当前功能          | 解决问题         | 下一步 / 新问题  |
|----|-----------------------------------------------------------------------------------|---------------|--------------|------------|
| 1  | `feat(workflow/process-instance-task): add process instance query facade`         | 增加流程实例查询能力    | 流程运行结果开始可查看  | 发起流程逻辑还没补  |
| 2  | `feat(workflow/process-instance-task): add process instance create command`       | 增加流程发起逻辑      | 流程从可部署进入可运行  | 取消流程还未建立   |
| 3  | `feat(workflow/process-instance-task): add process instance cancel command`       | 增加流程取消逻辑      | 流程运行开始具备控制能力 | 待办查询还没补    |
| 4  | `feat(workflow/process-instance-task): add todo task query`                       | 增加待办任务查询      | 审批人开始知道该做什么  | 已办视角还缺失    |
| 5  | `feat(workflow/process-instance-task): add done task query`                       | 增加已办任务查询      | 审批历史开始可追踪    | 详情查询还没补    |
| 6  | `feat(workflow/process-instance-task): add task detail and approval detail query` | 增加任务详情和审批详情查询 | 审批链开始可读      | 具体动作还没接入   |
| 7  | `feat(workflow/process-instance-task): add approve action`                        | 增加审批通过动作      | 流程开始真正可流转    | 驳回 / 退回还未补 |
| 8  | `feat(workflow/process-instance-task): add reject and return actions`             | 增加驳回和退回动作     | 审批链更符合真实场景   | 转办和委派还缺失   |
