# Spring Boot REST API — 学生信息管理系统

Java Spring Boot 3.2 + JPA + H2 内存数据库，完整的 CRUD REST API。

## 技术栈

- Java 17
- Spring Boot 3.2
- Spring Data JPA (ORM, 自动生成 SQL)
- H2 内存数据库 (零配置)
- JUnit 5 (7 个集成测试)

## API 文档

| 方法 | 端点 | 说明 |
|------|------|------|
| GET | `/api/students` | 查询全部学生 |
| GET | `/api/students/{id}` | 按 ID 查询 |
| POST | `/api/students` | 新增学生 |
| PUT | `/api/students/{id}` | 更新学生 |
| DELETE | `/api/students/{id}` | 删除学生 |
| GET | `/api/students/search?major=CS` | 按专业搜索 |
| GET | `/api/students/search?name=张` | 按姓名搜索 |
| GET | `/api/students/top?n=3` | 绩点 Top N |
| GET | `/api/students/stats` | 统计信息 |

## 怎么跑

### 方式 1: IntelliJ IDEA (推荐)

1. 打开 IntelliJ IDEA → Open → 选择本项目文件夹
2. IDEA 自动识别 Maven 项目，自动下载依赖
3. 右键 `Application.java` → Run 'Application'
4. 浏览器打开 `http://localhost:8080/api/students`

### 方式 2: Maven 命令行

```bash
mvn spring-boot:run
```

## 运行测试

```bash
mvn test
```

## 项目分层

```
Controller (REST API) → Service (业务逻辑) → Repository (数据访问) → H2 DB
```

## 面试亮点

- 构造器注入 (不用 @Autowired 字段注入)
- 部分更新 (PUT 只改传了的字段)
- JPA 方法命名自动生成 SQL (findByMajor, findByNameContaining)
- 集成测试覆盖 7 个 API 场景
