## 阶段五 · 定组织：用户组织与权限主线

### 功能分支：`org/role-menu-auth`

作用：把"登录成功"升级为"能访问哪些资源"。

| 序号 | commit                                                                        | 当前功能               | 解决问题             | 下一步 / 新问题            |
|----|-------------------------------------------------------------------------------|--------------------|------------------|----------------------|
| 1  | `feat(org/role-menu-auth): add menu role relation tables sql`                 | 增加菜单、角色、关系表结构      | 权限模型有了数据基础       | DO 还未建立              |
| 2  | `feat(org/role-menu-auth): add menu role relation data objects`               | 增加菜单、角色、关系 DO      | 模型层完整            | Mapper 还未建立          |
| 3  | `feat(org/role-menu-auth): add menu role relation mappers`                    | 增加权限相关 Mapper      | 数据访问链接通          | CRUD 服务还未建立          |
| 4  | `feat(org/role-menu-auth): add menu crud service`                             | 增加菜单管理服务           | 权限资源可维护          | 角色服务还缺失              |
| 5  | `feat(org/role-menu-auth): add role crud service`                             | 增加角色管理服务           | 角色定义可维护          | 授权关系还未真正打通           |
| 6  | `feat(org/role-menu-auth): add assign role-menu service`                      | 增加角色授权菜单逻辑         | 菜单开始真正绑定到角色      | 用户还不能继承角色            |
| 7  | `feat(org/role-menu-auth): add assign user-role service`                      | 增加用户授予角色逻辑         | 用户开始具备权限来源       | 权限命中计算还没建立           |
| 8  | `feat(org/role-menu-auth): add permission hit calculation service`            | 增加角色 / 菜单 / 权限命中逻辑 | 方法鉴权有基础判断能力      | 缓存还未接入               |
| 9  | `feat(org/role-menu-auth): add menu permission cache`                         | 接权限缓存              | 权限查询性能提升         | `@PreAuthorize` 还没接上 |
| 10 | `feat(org/role-menu-auth): connect permission service to preauthorize checks` | 接入方法级鉴权            | 接口开始真正受权限保护      | 菜单加载还没和权限联动          |
| 11 | `feat(org/role-menu-auth): add dynamic menu loading api`                      | 按用户权限加载菜单          | 前端可以得到可见菜单树      | 数据权限仍未接入             |
| 12 | `feat(org/role-menu-auth): add dept data permission rules`                    | 增加部门 / 用户维度数据权限    | 权限从接口级扩展到数据级     | 还需要测试整体权限链           |
| 13 | `test(org/role-menu-auth): add role menu permission service tests`            | 补权限主线测试            | 降低后续租户与 BPM 改造风险 | 下一步进入字典和日志公共业务       |
