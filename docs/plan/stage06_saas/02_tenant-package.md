## 阶段六 · 进化：SaaS 租户化

### 功能分支：`saas/tenant-package`

作用：建立租户套餐与租户管理功能。

| 序号 | commit                                                                           | 当前功能                | 解决问题              | 下一步 / 新问题         |
|----|----------------------------------------------------------------------------------|---------------------|-------------------|-------------------|
| 1  | `feat(saas/tenant-package): add tenant package data mapper and service baseline` | 增加租户套餐 Mapper 与服务基线 | 套餐业务有承载点          | CRUD 还未建立         |
| 2  | `feat(saas/tenant-package): add tenant package crud`                             | 增加套餐增删改查            | 功能边界可以配置          | 状态和使用校验还没补        |
| 3  | `feat(saas/tenant-package): add tenant package status and usage validation`      | 增加套餐状态与使用校验         | 套餐管理更贴近真实 SaaS 场景 | 租户本身还未和套餐挂接       |
| 4  | `feat(saas/tenant-package): add tenant management crud`                          | 增加租户管理增删改查          | 租户生命周期可维护         | 名称和域名校验还没补        |
| 5  | `feat(saas/tenant-package): add tenant name website uniqueness validation`       | 增加租户名称与站点校验         | 避免租户配置冲突          | 过期和状态校验还要增强       |
| 6  | `feat(saas/tenant-package): add tenant expire and status checks`                 | 增加租户状态 / 过期判断       | 租户访问约束更完整         | 创建租户后还没有自动初始化     |
| 7  | `feat(saas/tenant-package): add tenant bootstrap role creation`                  | 创建租户时自动生成默认角色       | 新租户开始具备最小权限骨架     | 管理员用户还未创建         |
| 8  | `feat(saas/tenant-package): add tenant bootstrap admin user creation`            | 自动创建租户管理员           | 租户创建后可以直接登录       | 授权关系还没自动补齐        |
| 9  | `feat(saas/tenant-package): add tenant bootstrap role-menu and user-role grants` | 自动完成角色菜单、用户角色授权     | 租户创建闭环基本形成        | controller 还未完整暴露 |
| 10 | `feat(saas/tenant-package): add tenant and tenant-package admin controllers`     | 暴露租户和套餐管理接口         | SaaS 管理侧可用        | 还需测试初始化链路         |
| 11 | `test(saas/tenant-package): add tenant bootstrap and validation tests`           | 补租户和套餐测试            | 租户创建逻辑更可控         | 下一步进入业务全面租户适配     |
