## 阶段四 · 守门：安全链与后台认证

### 功能分支：`security/captcha-auth`

作用：为登录与注册补安全增强。

| 序号 | commit                                                                       | 当前功能           | 解决问题           | 下一步 / 新问题   |
|----|------------------------------------------------------------------------------|----------------|----------------|-------------|
| 1  | `feat(security/captcha-auth): add captcha dependency and base config`        | 接入验证码组件与基础配置   | 登录流程开始具备第二道门   | 还没有绑定到登录流程  |
| 2  | `feat(security/captcha-auth): add captcha verification service`              | 增加验证码校验服务      | 登录和注册可复用统一校验逻辑 | 认证流程还没真正接入  |
| 3  | `feat(security/captcha-auth): validate captcha in login and register flow`   | 在登录、注册流程中校验验证码 | 后台认证安全性增强      | 本地开关和测试还没补  |
| 4  | `test(security/captcha-auth): add auth flow tests with captcha on off modes` | 测验证码开关两种模式     | 兼顾本地便利性与正式安全性  | 下一步进入组织权限阶段 |
