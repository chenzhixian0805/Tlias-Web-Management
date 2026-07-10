# Tlias-Web-Management 员工管理后端系统
## 技术栈
SpringBoot 3.x、MyBatis、MySQL、Maven、Knife4j接口文档
## 核心功能
1. 员工、部门的新增、删除、修改、多条件分页查询
2. JWT登录认证 + 全局拦截器校验Token
3. 全局统一异常处理、统一返回结果封装
4. 头像文件上传功能
## 项目运行步骤
1. 执行sql脚本创建数据库表
2. 修改application.yml内MySQL连接地址、账号密码
3. 启动TliasWebManagementApplication访问接口文档
## 项目说明
本项目基础业务骨架参考开源教程，本人独立完成代码梳理、工具类封装、边界异常逻辑优化，修复多处查询、分页边界bug。
