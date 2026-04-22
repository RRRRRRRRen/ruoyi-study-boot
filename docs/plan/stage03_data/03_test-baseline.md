## 阶段三 · 落地：数据与缓存底座

### 功能分支：`data/test-baseline`

作用：从早期就把测试基建加进来。

| 序号 | commit                                                            | 当前功能                     | 解决问题                        | 下一步 / 新问题     |
|----|-------------------------------------------------------------------|--------------------------|-----------------------------|---------------|
| 1  | `test(data/test-baseline): add test starter and test profile`     | 接入测试 starter 和测试 profile | 后续模块不必每次重造测试环境              | 基础测试父类还没建立    |
| 2  | `test(data/test-baseline): add base unit test class`              | 增加基础单测父类                 | service 测试有统一入口             | DB 相关测试父类还未建立 |
| 3  | `test(data/test-baseline): add base db unit test class`           | 增加 DB 测试父类               | Mapper / Service 的落库测试更容易组织 | Redis 测试辅助还缺失 |
| 4  | `test(data/test-baseline): add base redis test support`           | 增加 Redis 相关测试辅助          | 缓存相关测试开始可重复编写               | 还需要做最小烟雾验证    |
| 5  | `test(data/test-baseline): add persistence and cache smoke tests` | 增加数据层和缓存层烟雾测试            | 进入业务阶段前先确认底层稳定              | 下一步进入安全阶段     |
