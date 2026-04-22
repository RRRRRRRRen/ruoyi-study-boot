## 阶段一 · 起盘：骨架与容器

### 功能分支：`origin/dependency-bom`

作用：把依赖和构建行为收口。

| 序号 | commit                                                                             | 当前功能                      | 解决问题                       | 下一步 / 新问题      |
|----|------------------------------------------------------------------------------------|---------------------------|----------------------------|----------------|
| 1  | `build(origin/dependency-bom): create dependencies module`                         | 创建 `dependencies` 模块      | 依赖版本管理开始有独立承载点             | 还没真正导入 Boot 依赖 |
| 2  | `build(origin/dependency-bom): import spring boot dependency management`           | 导入 Spring Boot BOM        | 统一绝大多数基础依赖版本               | 编译参数还没有统一      |
| 3  | `build(origin/dependency-bom): align java version compiler source and target`      | 锁定 Java 与编译参数             | 避免各模块 Java 版本漂移            | 还没有统一构建插件      |
| 4  | `build(origin/dependency-bom): configure surefire compiler and flatten plugins`    | 配置编译、测试、flatten 插件        | 构建行为开始稳定                   | 注解处理器还没统一      |
| 5  | `build(origin/dependency-bom): add lombok and mapstruct annotation processors`     | 加入 Lombok / MapStruct 处理器 | 后续 DO / VO / Convert 编译链打底 | 依赖下载源和仓库策略仍需完善 |
| 6  | `build(origin/dependency-bom): register maven repositories mirrors and milestones` | 配置 Maven 仓库源              | 依赖下载更稳定                    | 下一步进入启动容器模块    |
