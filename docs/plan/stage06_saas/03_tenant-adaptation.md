## 阶段六 · 进化：SaaS 租户化

### 功能分支：`saas/tenant-adaptation`

作用：把原有主线能力全部租户化。

| 序号 | commit                                                                                  | 当前功能               | 解决问题                   | 下一步 / 新问题      |
|----|-----------------------------------------------------------------------------------------|--------------------|------------------------|----------------|
| 1  | `refactor(saas/tenant-adaptation): make auth flow tenant aware`                         | 让认证链带租户语义          | 不同租户的登录态开始隔离           | 用户服务还未完全适配     |
| 2  | `refactor(saas/tenant-adaptation): make admin user dept post flows tenant aware`        | 用户、部门、岗位逻辑租户化      | 组织结构开始按租户隔离            | 权限链还未完全适配      |
| 3  | `refactor(saas/tenant-adaptation): make role menu permission flows tenant aware`        | 角色、菜单、授权关系租户化      | 权限开始真正按租户独立            | 字典、日志等公共业务还需评估 |
| 4  | `refactor(saas/tenant-adaptation): align dict log and notice modules with tenant rules` | 公共业务接租户语义          | system 主线更接近真实 SaaS 平台 | infra 模块仍需继续适配 |
| 5  | `refactor(saas/tenant-adaptation): review infra cross-module apis under tenant mode`    | 检查配置、日志、文件等跨模块接口   | 降低租户化后跨模块调用不一致问题       | 需要回归测试核心场景     |
| 6  | `test(saas/tenant-adaptation): verify tenant isolation across system core flows`        | 增加 system 主线租户隔离测试 | 确认业务层租户化真正完成           | 下一步进入平台能力阶段    |
