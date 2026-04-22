## 阶段四 · 守门：安全链与后台认证

### 阶段目标

建立"能识别用户、能保护接口、能完成登录"的安全主线。

### 功能分支：`security/security-chain`

作用：先搭安全框架，再接业务认证。

| 序号 | commit                                                                                    | 当前功能                            | 解决问题           | 下一步 / 新问题                |
|----|-------------------------------------------------------------------------------------------|---------------------------------|----------------|--------------------------|
| 1  | `feat(security/security-chain): add security properties object`                           | 建立安全配置对象                        | 安全参数有统一入口      | 密码编码器还未接入                |
| 2  | `feat(security/security-chain): add password encoder bean`                                | 增加密码编码器                         | 登录业务可以使用统一密码策略 | 登录态模型还没有                 |
| 3  | `feat(security/security-chain): add login user model`                                     | 建立 `LoginUser`                  | 登录态终于有统一载体     | 工具类还缺失                   |
| 4  | `feat(security/security-chain): add security framework utils`                             | 增加安全上下文工具类                      | 登录用户读写逻辑统一     | Token 提取逻辑仍未建立           |
| 5  | `feat(security/security-chain): add token extraction logic`                               | 建立从 header / param 提取 token 的逻辑 | 过滤器可识别请求凭证     | 过滤器本身还没搭                 |
| 6  | `feat(security/security-chain): add token authentication filter skeleton`                 | 增加 Token 过滤器骨架                  | 安全链开始有入口       | 还未把用户放进上下文               |
| 7  | `feat(security/security-chain): attach login user into security context`                  | 把登录用户写入上下文                      | 受保护接口开始有登录态    | 异常入口和无权限处理还没统一           |
| 8  | `feat(security/security-chain): add authentication entry point and access denied handler` | 增加认证失败和无权限处理器                   | 认证错误输出开始统一     | SecurityFilterChain 仍未收口 |
| 9  | `feat(security/security-chain): add security filter chain`                                | 建立 SecurityFilterChain          | 请求链真正受安全框架接管   | 放行规则还需自动化                |
| 10 | `feat(security/security-chain): add permit-all annotation scanning`                       | 自动扫描 `@PermitAll`               | 登录接口、开放接口可显式放行 | 需要测试确认矩阵行为               |
| 11 | `test(security/security-chain): verify anonymous and authenticated access matrix`         | 测试匿名、登录、无权限三类场景                 | 确认安全链真实生效      | 下一步进入后台认证业务              |
