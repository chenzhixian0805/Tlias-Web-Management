# Tlias-Web-Management 员工管理后端系统

基于 Spring Boot 3 构建的后端管理系统，提供员工、部门、班级、学生等模块的 CRUD 接口，并集成 JWT 登录认证、AOP 操作日志、统一异常处理等通用能力。

## 技术栈

| 分类       | 技术 / 组件                                  | 版本     |
| ---------- | -------------------------------------------- | -------- |
| 基础框架   | Spring Boot                                  | 3.5.14   |
| 语言版本   | Java                                         | 17       |
| Web        | Spring Web（spring-boot-starter-web）        | -        |
| ORM        | MyBatis Spring Boot Starter                  | 3.0.5    |
| 数据库     | MySQL（mysql-connector-j）                   | -        |
| 切面       | Spring AOP（spring-boot-starter-aop）        | -        |
| 认证       | JWT（jjwt-api / jjwt-impl / jjwt-jackson）   | 0.11.5   |
| JSON 工具  | Alibaba Fastjson                             | 1.2.83   |
| 简化样板   | Lombok                                       | -        |
| 构建工具   | Maven                                        | -        |

## 核心功能

1. **员工管理**：分页多条件查询、新增、修改、单条/批量删除、根据 ID 查询
2. **部门管理**：部门的增删改查
3. **班级管理**：班级的增删改查及班级人数统计
4. **学生管理**：学生的增删改查
5. **登录认证**：基于 JWT 生成 Token，配合全局拦截器校验
6. **操作日志**：AOP 切面记录接口调用信息（类名、方法名、参数、返回值、耗时）并入库
7. **统一返回结果**：通过 `Result` 封装统一响应结构（`code` / `msg` / `data`）
8. **数据报表**：员工职位统计、学历统计、班级人数统计等

## 项目结构

```
src/main/java/com/itcast
├── TliasWebManagementApplication.java   # 启动类
├── aspect/                              # 切面（操作日志）
│   └── LogAspect.java
├── config/                              # 配置类（拦截器注册等）
│   └── WebConfig.java
├── interceptor/                         # 拦截器（登录校验）
│   └── LoginInterceptor.java
├── controller/                          # 控制层（接口）
│   ├── LoginController.java
│   ├── EmpController.java
│   ├── DeptController.java
│   ├── ClazzController.java
│   ├── StudentController.java
│   ├── OperateLogController.java
│   └── ReportController.java
├── service/                             # 业务层
│   ├── impl/                            # 业务实现
│   └── *.java                           # 业务接口
├── mapper/                              # 数据访问层
│   └── *.java
├── pojo/                                # 实体类与通用结果
│   ├── Result.java
│   ├── PageResult.java
│   └── *.java
├── vo/                                  # 视图对象（请求/统计）
│   ├── LoginRequest.java
│   ├── LoginResponse.java
│   └── *StatVO.java
└── utils/                               # 工具类
    └── JwtUtils.java

src/main/resources
├── application.properties               # 配置文件
└── com/itcast/mapper/                   # MyBatis 映射 XML
    ├── EmpMapper.xml
    ├── ClazzMapper.xml
    └── StudentMapper.xml
```

## 关键接口示例

| 方法 | 路径           | 说明           |
| ---- | -------------- | -------------- |
| POST | `/login`       | 登录并获取 JWT |
| GET  | `/emps`        | 员工分页查询   |
| POST | `/emps`        | 新增员工       |
| PUT  | `/emps`        | 修改员工       |
| DELETE | `/emps/{id}` | 删除员工       |
| DELETE | `/emps`     | 批量删除员工   |
| GET  | `/emps/{id}`   | 根据 ID 查询   |

> 除 `/login` 外，所有接口均需在请求头携带 `token` 字段，否则返回 `401`。

## 项目运行步骤

1. 执行 SQL 脚本创建数据库 `tlias` 及对应表结构
2. 修改 [application.properties](file:///workspace/src/main/resources/application.properties) 中的 MySQL 连接地址、账号密码
   ```
   spring.datasource.url=jdbc:mysql://localhost:3306/tlias
   spring.datasource.username=root
   spring.datasource.password=123456
   ```
3. 运行 [TliasWebManagementApplication.java](file:///workspace/src/main/java/com/itcast/TliasWebManagementApplication.java) 启动项目
4. 通过接口调用工具访问各业务接口

## 项目说明

本项目业务骨架参考开源教程，独立完成代码梳理、工具类封装、边界异常逻辑优化，修复多处查询、分页边界 bug。

- AOP 日志切面增加超长参数/返回值截断处理，避免数据库字段溢出
- 日志入库使用 try-catch 保护，避免日志异常影响主业务流程
- 登录拦截器统一放行 `/login`，其余接口强制校验 Token
