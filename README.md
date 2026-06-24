# Harness Demo

基于 Spring Boot 3 的示例项目，演示如何将 Spring Boot 应用集成到 Harness CI/CD 流水线中。

## 技术栈

- **Java**: JDK 17
- **Spring Boot**: 3.3.1
- **MyBatis Plus**: 3.5.7
- **MySQL**: 8.0.23
- **Redis**: Spring Data Redis
- **Maven**: 构建工具
- **Docker**: 容器化部署

## 项目结构

```
harness-demo
├── src/main/java/org/xhhyzy
│   ├── config/          # 配置类
│   ├── controller/      # 控制器层
│   ├── entity/          # 实体类
│   ├── mapper/          # 数据访问层
│   ├── service/         # 服务层
│   └── vo/              # 视图对象
├── src/main/resources
│   └── application.yml  # 应用配置
├── Dockerfile           # Docker 构建文件
├── .dockerignore        # Docker 忽略文件
├── .gitignore          # Git 忽略文件
└── pom.xml             # Maven 配置文件
```

## 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- Redis 6.0+

## 本地启动方式

### 1. 克隆项目

```bash
git clone <repository-url>
cd harness-demo
```

### 2. 配置数据库

创建数据库并导入初始数据：

```sql
CREATE DATABASE harness_demo CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. 修改配置

根据本地环境修改 `src/main/resources/application.yml` 中的数据库和 Redis 配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/harness_demo?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
    username: root
    password: your_password
  redis:
    host: localhost
    port: 6379
    password: your_redis_password
```

### 4. 编译打包

```bash
mvn clean package -DskipTests
```

### 5. 运行应用

```bash
java -jar target/harness-demo-1.0-SNAPSHOT.jar
```

应用将在 `http://localhost:8080` 启动。

## Docker 启动方式

### 1. 构建镜像

```bash
docker build -t harness-demo:1.0-SNAPSHOT .
```

### 2. 运行容器

```bash
docker run -d \
  --name harness-demo \
  -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/harness_demo?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=your_password \
  -e SPRING_REDIS_HOST=host.docker.internal \
  -e SPRING_REDIS_PORT=6379 \
  harness-demo:1.0-SNAPSHOT
```

### 3. 使用 Docker Compose（可选）

创建 `docker-compose.yml` 文件：

```yaml
version: '3.8'

services:
  app:
    image: harness-demo:1.0-SNAPSHOT
    ports:
      - "8080:8080"
    environment:
      - SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/harness_demo?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
      - SPRING_DATASOURCE_USERNAME=root
      - SPRING_DATASOURCE_PASSWORD=root
      - SPRING_REDIS_HOST=redis
      - SPRING_REDIS_PORT=6379
    depends_on:
      - mysql
      - redis

  mysql:
    image: mysql:8.0
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: harness_demo
    ports:
      - "3306:3306"

  redis:
    image: redis:7-alpine
    ports:
      - "6379:6379"
```

启动：

```bash
docker-compose up -d
```

## 健康检查

应用启动后，可以访问以下端点进行健康检查：

- 健康检查：`http://localhost:8080/actuator/health`（需要添加 actuator 依赖）
- 应用信息：`http://localhost:8080/actuator/info`（需要添加 actuator 依赖）

## Harness CI/CD 集成

本项目已配置好 Dockerfile，可直接在 Harness 平台中配置 CI/CD 流水线：

1. **构建阶段**：使用 Maven 构建应用
2. **镜像构建**：使用 Dockerfile 构建镜像
3. **部署阶段**：将镜像部署到目标环境

## 许可证

MIT License