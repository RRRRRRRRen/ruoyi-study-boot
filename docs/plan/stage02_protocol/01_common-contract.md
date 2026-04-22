## 阶段二 · 立规：公共协议与 Web 规范

### 阶段目标

把接口层的规则先统一起来，避免 controller 一路野生生长。

### 功能分支：`protocol/common-contract`

作用：建立系统统一的返回、异常、分页协议。

| 序号 | commit                                                                              | 当前功能                        | 解决问题              | 下一步 / 新问题     |
|----|-------------------------------------------------------------------------------------|-----------------------------|-------------------|---------------|
| 1  | `feat(protocol/common-contract): add common result object`                          | 实现 `CommonResult`           | 所有接口终于可以统一响应结构    | 分页协议还未建立      |
| 2  | `feat(protocol/common-contract): add page param and page result objects`            | 实现分页请求与分页返回对象               | 后续列表接口有统一分页契约     | 排序语义还缺失       |
| 3  | `feat(protocol/common-contract): add sortable page abstractions`                    | 实现排序字段与可排序分页对象              | 列表查询契约进一步完整       | 错误码体系还未接入     |
| 4  | `feat(protocol/common-contract): add error code base model`                         | 建立错误码模型                     | 业务错误不再只靠字符串表达     | 业务异常层次还未建立    |
| 5  | `feat(protocol/common-contract): add service exception hierarchy`                   | 建立 `ServiceException` 等异常体系 | 业务错误有统一抛出方式       | 基础枚举与校验工具仍缺失  |
| 6  | `feat(protocol/common-contract): add common status and user type enums`             | 补状态枚举、用户类型等                 | 后续权限、认证、租户有统一语义对象 | 参数校验辅助仍缺失     |
| 7  | `feat(protocol/common-contract): add validation annotations and validators`         | 增加通用校验注解与验证器                | 后续请求对象可直接复用校验能力   | 还没和 Web 层真正打通 |
| 8  | `test(protocol/common-contract): add tests for common result and exception helpers` | 补基础对象单测                     | 公共协议可验证           | 下一步进入 Web 规范  |
