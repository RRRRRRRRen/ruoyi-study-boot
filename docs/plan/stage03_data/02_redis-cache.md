## 阶段三 · 落地：数据与缓存底座

### 功能分支：`data/redis-cache`

作用：建立平台级缓存与 Redis 能力。

| 序号 | commit                                                                     | 当前功能                         | 解决问题                 | 下一步 / 新问题           |
|----|----------------------------------------------------------------------------|------------------------------|----------------------|---------------------|
| 1  | `feat(data/redis-cache): add redis starter and connection config`          | 接入 Redis 依赖与连接配置             | 缓存和 token 存储有基础依赖    | 还没有统一 RedisTemplate |
| 2  | `feat(data/redis-cache): add redis template with key serializer`           | 建立 RedisTemplate 与 key 序列化规则 | Redis 访问开始有统一入口      | value 序列化仍未完善       |
| 3  | `feat(data/redis-cache): add json value serializer with java time support` | 增加 JSON 值序列化与时间类型支持          | DO / DTO 入 Redis 更稳定 | CacheManager 还没接上   |
| 4  | `feat(data/redis-cache): add spring cache integration`                     | 接入 Spring Cache              | 权限、字典、角色缓存开始有统一承载    | TTL 规则还不明确          |
| 5  | `feat(data/redis-cache): add cache ttl conventions in profile config`      | 明确缓存过期策略                     | 缓存行为有统一口径            | Redisson 仍未接入       |
| 6  | `feat(data/redis-cache): add redisson baseline configuration`              | 接入 Redisson 基线配置             | 后续锁、限流、协同任务具备前提      | 需要测试验证序列化与连通性       |
| 7  | `test(data/redis-cache): add redis serialization smoke tests`              | 增加最小 Redis 验证                | 确认缓存基建真实可用           | 下一步进入测试基线分支         |
