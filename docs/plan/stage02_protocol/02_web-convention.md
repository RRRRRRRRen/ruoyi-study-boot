## 阶段二 · 立规：公共协议与 Web 规范

### 功能分支：`protocol/web-convention`

作用：把 Web 请求入口统一起来。

| 序号 | commit                                                                          | 当前功能          | 解决问题                        | 下一步 / 新问题      |
|----|---------------------------------------------------------------------------------|---------------|-----------------------------|----------------|
| 1  | `feat(protocol/web-convention): add web properties for admin-api and app-api`   | 建立 Web 前缀配置对象 | 管理端 / 应用端开始分流               | 路由映射还未生效       |
| 2  | `feat(protocol/web-convention): implement path prefix registration`             | 实现路径前缀注册逻辑    | controller 包结构可以映射到真实前缀     | 异常输出还不统一       |
| 3  | `feat(protocol/web-convention): add global exception handler skeleton`          | 建立全局异常处理器骨架   | controller 不再需要手工 try/catch | 参数校验异常还没细分     |
| 4  | `feat(protocol/web-convention): map validation exceptions to common result`     | 接参数校验异常映射     | 请求错误开始有统一输出格式               | 业务异常和兜底异常还没补齐  |
| 5  | `feat(protocol/web-convention): map service exception and fallback exceptions`  | 接业务异常和未知异常映射  | Web 层错误闭环形成                 | 成功响应仍未统一包装     |
| 6  | `feat(protocol/web-convention): add global response body handler`               | 统一响应包装        | 成功和失败开始共享输出规范               | 过滤器链还未搭建       |
| 7  | `feat(protocol/web-convention): add cors filter`                                | 增加跨域过滤器       | 前后端联调基础能力建立                 | 请求体复读能力还没有     |
| 8  | `feat(protocol/web-convention): add request body cache filter`                  | 增加请求体缓存过滤器    | 后续日志、签名、异常记录有统一入口           | 还没有测试保证路由和异常行为 |
| 9  | `test(protocol/web-convention): verify prefixed routes and exception responses` | 增加路由和异常输出测试   | 确认 Web 基建真正生效               | 下一步进入接口文档      |
