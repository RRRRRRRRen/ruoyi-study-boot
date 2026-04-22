## 阶段四 · 守门：安全链与后台认证

### 功能分支：`security/admin-auth`

作用：完成后台管理端最小登录闭环。

| 序号 | commit                                                                | 当前功能                | 解决问题              | 下一步 / 新问题           |
|----|-----------------------------------------------------------------------|---------------------|-------------------|---------------------|
| 1  | `feat(security/admin-auth): add admin user auth tables sql`           | 补后台认证相关表结构 SQL      | 认证链路第一次有真实数据结构    | DO 还未建立             |
| 2  | `feat(security/admin-auth): add admin user and token data objects`    | 建立用户、访问令牌、刷新令牌等 DO  | 认证链路开始有模型层        | Mapper 还缺失          |
| 3  | `feat(security/admin-auth): add user and token mappers`               | 增加用户与 token Mapper  | 数据访问链路接通          | 用户查询服务还未建立          |
| 4  | `feat(security/admin-auth): add admin user query service`             | 增加后台用户查询服务          | 登录时可以查到用户         | 密码校验还未落地            |
| 5  | `feat(security/admin-auth): add password authentication method`       | 增加用户名密码认证方法         | 系统能判断账号是否可登录      | token 发放还未完成        |
| 6  | `feat(security/admin-auth): add token creation service`               | 增加访问令牌创建服务          | 登录成功后开始可以签发 token | refresh token 链路还没补 |
| 7  | `feat(security/admin-auth): add refresh token service`                | 增加刷新逻辑              | 登录态开始可续期          | 登出逻辑还缺失             |
| 8  | `feat(security/admin-auth): add logout token removal service`         | 增加登出移除 token        | 认证链路具备完整进出闭环      | 对外接口还没暴露            |
| 9  | `feat(security/admin-auth): add auth login refresh logout controller` | 增加登录、刷新、登出接口        | 从外部视角后台认证首次可用     | 当前用户接口还缺失           |
| 10 | `feat(security/admin-auth): add current user profile endpoint`        | 增加当前用户信息接口          | 登录后可以获取个人信息       | 登录日志还没接进来           |
| 11 | `feat(security/admin-auth): add login log integration`                | 把登录成功 / 失败 / 登出写入日志 | 认证链具备审计能力         | 需要测试整体链路            |
| 12 | `test(security/admin-auth): add login refresh logout service tests`   | 补后台认证主线测试           | 降低登录链回归风险         | 下一步接验证码增强           |
