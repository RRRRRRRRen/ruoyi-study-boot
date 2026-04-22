## 阶段五 · 定组织：用户组织与权限主线

### 阶段目标

建立后台系统真正的骨架：用户、部门、岗位、角色、菜单、授权、数据权限。

### 功能分支：`org/user-dept-post`

作用：把用户放进真实组织结构中。

| 序号 | commit                                                                       | 当前功能             | 解决问题                 | 下一步 / 新问题         |
|----|------------------------------------------------------------------------------|------------------|----------------------|-------------------|
| 1  | `feat(org/user-dept-post): add dept and post tables sql`                     | 增加部门和岗位表结构       | 组织结构开始有数据模型          | 用户和用户岗位关系还没进来     |
| 2  | `feat(org/user-dept-post): add admin user and user-post relation tables sql` | 增加后台用户及用户岗位关系表结构 | 用户开始和组织结构关联          | DO 还未建立           |
| 3  | `feat(org/user-dept-post): add dept post and admin user data objects`        | 建立部门、岗位、用户 DO    | 模型层开始完整              | Mapper 仍未建立       |
| 4  | `feat(org/user-dept-post): add dept post and admin user mappers`             | 增加对应 Mapper      | 数据访问链打通              | service 还未建立      |
| 5  | `feat(org/user-dept-post): add dept service with tree validation rules`      | 增加部门树服务与校验       | 部门结构可维护              | 岗位服务还没补           |
| 6  | `feat(org/user-dept-post): add post service with uniqueness checks`          | 增加岗位服务           | 岗位开始可管理              | 用户服务还没有           |
| 7  | `feat(org/user-dept-post): add admin user create flow`                       | 增加后台用户创建逻辑       | 用户生命周期开始建立           | 修改、禁用、关联岗位还没补     |
| 8  | `feat(org/user-dept-post): add admin user update and status change flow`     | 增加用户更新与状态变化逻辑    | 用户管理更完整              | 用户岗位关系还没接入        |
| 9  | `feat(org/user-dept-post): add user-post relation management`                | 接入用户岗位关系维护       | 用户真正落进组织结构           | 个人中心逻辑还没补         |
| 10 | `feat(org/user-dept-post): add user profile update and password change flow` | 增加个人信息与密码修改逻辑    | 用户具备自维护能力            | controller 还没对外暴露 |
| 11 | `feat(org/user-dept-post): add dept post user admin controllers`             | 增加部门、岗位、用户控制器    | 管理端功能真正可用            | 测试还缺失             |
| 12 | `test(org/user-dept-post): add dept post and user service tests`             | 补组织结构相关测试        | 降低后续权限和 BPM 链路被破坏的风险 | 下一步进入角色菜单授权       |
