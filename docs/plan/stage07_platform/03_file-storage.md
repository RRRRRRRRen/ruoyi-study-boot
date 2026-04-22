## 阶段七 · 筑平台：基础设施能力

### 功能分支：`platform/file-storage`

作用：建立统一文件抽象与存储管理。

| 序号 | commit                                                                          | 当前功能              | 解决问题           | 下一步 / 新问题         |
|----|---------------------------------------------------------------------------------|-------------------|----------------|-------------------|
| 1  | `feat(platform/file-storage): add file-config file and file-content tables sql` | 增加文件配置和文件记录表结构    | 文件平台有数据模型      | DO / Mapper 还未建立  |
| 2  | `feat(platform/file-storage): add file related data objects`                    | 增加文件相关 DO         | 模型层建立          | Mapper 还未建立       |
| 3  | `feat(platform/file-storage): add file related mappers`                         | 增加文件相关 Mapper     | 数据访问链打通        | 客户端抽象还没建立         |
| 4  | `feat(platform/file-storage): add file client abstraction`                      | 建立文件客户端抽象         | 文件存储开始脱离本地磁盘绑定 | 具体客户端还没有          |
| 5  | `feat(platform/file-storage): add local file client`                            | 增加本地文件客户端         | 本地开发可先跑通       | 云存储策略还未加入         |
| 6  | `feat(platform/file-storage): add s3 file client`                               | 增加 S3 客户端         | 云对象存储策略进入体系    | FTP / SFTP 还缺失    |
| 7  | `feat(platform/file-storage): add ftp and sftp file clients`                    | 增加 FTP / SFTP 客户端 | 文件存储策略更接近源码能力  | 业务服务还未建立          |
| 8  | `feat(platform/file-storage): add file config service`                          | 增加文件配置服务          | 平台可管理存储配置      | 上传服务还未建立          |
| 9  | `feat(platform/file-storage): add file upload service`                          | 增加上传主线            | 文件开始能进入平台      | 删除和读取能力还没补        |
| 10 | `feat(platform/file-storage): add file delete and content fetch service`        | 增加删除和读取能力         | 文件开始可全生命周期管理   | 预签名能力还没补          |
| 11 | `feat(platform/file-storage): add presigned put and get url service`            | 增加预签名上传和访问能力      | 支持前端直传等高级场景    | controller 还未对外开放 |
| 12 | `feat(platform/file-storage): add admin and app file controllers`               | 增加管理端和应用端文件接口     | 文件平台真正可用       | 测试还需补齐            |
| 13 | `test(platform/file-storage): add file client and file service tests`           | 补文件平台测试           | 存储抽象与业务链更稳     | 下一步进入数据源和代码生成     |
