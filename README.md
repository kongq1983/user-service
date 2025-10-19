# 用户服务后端

这是一个使用 Spring Boot 3 构建的后端用户服务应用程序。

## 项目概述

用户管理系统后端，具有以下功能：
- RESTful API 设计
- 用户增删改查操作
- 数据分页功能
- 数据库操作使用 MyBatis-Plus
- 国际化 (i18n) 支持
- 全局异常处理
- CORS 配置支持前端访问
- 统一响应格式

## 技术栈

- **Spring Boot 3.1.0** - Java Web 应用框架
- **Java 17+** - 编程语言
- **MyBatis-Plus 3.5.3.1** - 数据库操作框架
- **MySQL** - 关系型数据库
- **Lombok** - Java 代码简化工具
- **Spring Security** - 安全框架
- **Jakarta EE** - Java EE 规范

## 项目结构

```
src/main/java/com/kq/uc/
├── UserServiceApplication.java    # 主应用启动类
├── controller/                    # 控制器层
├── service/                       # 服务层
│   └── impl/                      # 服务实现
├── mapper/                        # 数据访问层
├── entity/                        # 实体类
├── dto/                           # 数据传输对象
├── config/                        # 配置类
├── handler/                       # 处理器
└── exception/                     # 自定义异常

src/main/resources/
├── application.yml               # 应用配置
├── i18n/                         # 国际化资源文件
└── db/                           # 数据库脚本
```

## 数据库设计

### 用户表 (user)

| 字段名 | 类型 | 描述 |
|-------|------|------|
| id | bigint | 用户ID (主键, 自增) |
| username | varchar(50) | 用户名 (唯一) |
| password | varchar(100) | 密码 |
| email | varchar(100) | 邮箱 |
| status | int | 状态 (1-激活, 0-禁用) |
| create_time | datetime | 创建时间 |
| update_time | datetime | 更新时间 |

## API 接口

所有 API 接口都在 `/api/users` 路径下：

- `GET /api/users` - 获取用户列表（支持分页）
- `GET /api/users/{id}` - 根据 ID 获取用户
- `POST /api/users` - 创建新用户
- `PUT /api/users/{id}` - 根据 ID 更新用户
- `DELETE /api/users/{id}` - 根据 ID 删除用户

### 请求示例

#### 获取用户列表
```bash
curl -X GET http://localhost:9091/api/users?page=1&limit=10
```

#### 获取单个用户
```bash
curl -X GET http://localhost:9091/api/users/1
```

#### 创建用户
```bash
curl -X POST http://localhost:9091/api/users \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"password123","email":"test@example.com","status":1}'
```

#### 更新用户
```bash
curl -X PUT http://localhost:9091/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{"username":"updateduser","email":"updated@example.com","status":1}'
```

#### 删除用户
```bash
curl -X DELETE http://localhost:9091/api/users/1
```

## 项目配置

### 数据库配置

在 `src/main/resources/application.yml` 中配置数据库连接：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/user_service?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=GMT%2B8
    username: root
    password: root
    driver-class-name: com.mysql.cj.jdbc.Driver
```

### 国际化配置

支持中英文国际化，资源文件位于 `src/main/resources/i18n/`：
- `messages.properties` - 默认语言
- `messages_zh.properties` - 中文
- `messages_en.properties` - 英文

### 日志配置

日志级别在 `application.yml` 中配置：
```yaml
logging:
  level:
    com.kq.uc: debug
```

## 项目设置

### 前置条件

- Java 17 或更高版本
- Maven 3.6+
- MySQL 5.7 或更高版本

### 数据库设置

1. 创建数据库：
```sql
CREATE DATABASE IF NOT EXISTS user_service DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 执行数据库脚本：
```bash
mysql -u root -p user_service < db/user.sql
```

### 安装和运行

```bash
# 克隆项目
cd user-service

# 编译项目
mvn clean compile

# 运行项目
mvn spring-boot:run

# 或者打包运行
mvn clean package
java -jar target/user-service-0.0.1-SNAPSHOT.jar
```

## 开发指南

### 添加新的 API 接口

1. 在 `controller/` 目录中创建或修改控制器
2. 在 `service/` 目录中实现业务逻辑
3. 在 `mapper/` 目录中添加数据访问方法
4. 如果需要，创建相应的 DTO 类

### 添加新的实体类

1. 在 `entity/` 目录中创建实体类
2. 使用 Lombok 注解简化代码
3. 添加 MyBatis-Plus 注解配置字段映射

### 国际化支持

1. 在 `i18n/messages*.properties` 文件中添加新的消息
2. 在代码中使用 `@Value` 注解或 `MessageSource` 获取消息

### 异常处理

1. 在 `exception/` 目录中创建自定义异常类
2. 在 `config/` 目录中配置全局异常处理器

## 测试

### 单元测试

```bash
# 运行所有测试
mvn test

# 运行特定测试类
mvn test -Dtest=UserServiceTest
```

### API 测试

可以使用 Postman 或 curl 命令测试 API 接口。

## 部署

### 生产环境配置

1. 修改 `application.yml` 中的数据库配置
2. 设置合适的日志级别
3. 配置 JVM 参数优化性能

### Docker 部署（可选）

```dockerfile
FROM openjdk:17-jdk-alpine
COPY target/user-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 9091
ENTRYPOINT ["java","-jar","/app.jar"]
```

## 故障排除

### 常见问题

1. **端口被占用**：修改 `application.yml` 中的 `server.port`
2. **数据库连接失败**：检查数据库配置和网络连接
3. **ClassNotFoundException**：检查依赖是否正确引入
4. **启动失败**：查看日志文件获取详细错误信息

### 日志查看

```bash
# 查看应用日志
tail -f logs/application.log

# 或者查看控制台输出
```

## 贡献

1. Fork 项目
2. 创建功能分支
3. 提交更改
4. 推送到分支
5. 创建 Pull Request

## 许可证

本项目仅供学习和参考使用。