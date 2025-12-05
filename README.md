# 个人博客系统

一个基于 Vue 3 + Spring Boot 的全栈博客系统，具有现代化的UI设计和完整的功能。

## 📋 功能特性

### 前端功能
- ✨ 现代化的响应式UI设计
- 📄 文章列表展示和详情浏览
- 💬 评论系统（发表、删除、回复）
- 🔐 用户认证（登录/注册）
- 👤 个人资料管理
- ✏️ Rich Markdown编辑器
- 📊 仪表盘（统计信息展示）
- 🎨 深浅色主题切换（可选）

### 后端功能
- 🔐 JWT Token认证
- 👥 用户管理（注册、登录、个人资料）
- 📝 文章管理（CRUD、分页、搜索）
- 🏷️ 分类和标签管理
- 💬 评论管理（发表、删除、审核）
- 🔍 全文搜索
- 📊 浏览量统计
- ⚙️ RESTful API设计

## 🛠️ 技术栈

### 前端
- Vue 3（Composition API）
- Vite（构建工具）
- Vue Router（路由）
- Pinia（状态管理）
- Element Plus（UI组件库）
- Axios（HTTP客户端）
- Marked（Markdown解析）
- Highlight.js（代码高亮）
- Day.js（日期处理）

### 后端
- Spring Boot 2.7.15
- Java 8
- MyBatis Plus（ORM框架）
- MySQL 8.0
- JWT（身份验证）
- Spring Security（安全认证）
- Maven（项目管理）

## 📦 项目结构

```
blog-project/
├── blog-backend/                          # 后端项目
│   ├── src/main/java/com/example/blog/
│   │   ├── BlogApplication.java           # 启动类
│   │   ├── common/                        # 公共组件
│   │   │   ├── ApiResponse.java           # 统一响应格式
│   │   │   └── PageResult.java            # 分页响应
│   │   ├── config/                        # 配置类
│   │   │   ├── JwtInterceptor.java        # JWT拦截器
│   │   │   └── WebMvcConfig.java          # WebMvc配置
│   │   ├── controller/                    # 控制器
│   │   │   ├── AuthController.java        # 认证控制器
│   │   │   ├── ArticleController.java     # 文章控制器
│   │   │   └── CommentController.java     # 评论控制器
│   │   ├── model/                         # 实体类
│   │   │   ├── User.java
│   │   │   ├── Article.java
│   │   │   ├── Comment.java
│   │   │   ├── Category.java
│   │   │   └── Tag.java
│   │   ├── service/                       # 业务逻辑层
│   │   │   ├── UserService.java
│   │   │   ├── ArticleService.java
│   │   │   └── CommentService.java
│   │   ├── mapper/                        # 数据访问层
│   │   │   ├── UserMapper.java
│   │   │   ├── ArticleMapper.java
│   │   │   ├── CommentMapper.java
│   │   │   ├── CategoryMapper.java
│   │   │   └── TagMapper.java
│   │   ├── dto/                           # 数据传输对象
│   │   │   ├── LoginDTO.java
│   │   │   ├── RegisterDTO.java
│   │   │   ├── ArticleDTO.java
│   │   │   ├── CommentDTO.java
│   │   │   └── UserInfoDTO.java
│   │   └── utils/                         # 工具类
│   │       └── JwtUtils.java              # JWT工具
│   ├── src/main/resources/
│   │   └── application.yml                # 配置文件
│   └── pom.xml                            # Maven配置
│
├── blog-frontend/                         # 前端项目
│   ├── src/
│   │   ├── components/
│   │   │   └── common/                    # 公共组件
│   │   │       ├── Navbar.vue             # 导航栏
│   │   │       ├── Footer.vue             # 页脚
│   │   │       ├── ArticleDetailHeader.vue # 文章详情头部
│   │   │       ├── CommentForm.vue        # 评论表单
│   │   │       └── CommentList.vue        # 评论列表
│   │   ├── views/                         # 页面组件
│   │   │   ├── Home.vue                   # 首页
│   │   │   ├── Login.vue                  # 登录
│   │   │   ├── Register.vue               # 注册
│   │   │   ├── ArticleDetail.vue          # 文章详情
│   │   │   ├── ArticleEditor.vue          # 文章编辑
│   │   │   ├── Dashboard.vue              # 仪表盘
│   │   │   ├── Profile.vue                # 个人资料
│   │   │   └── NotFound.vue               # 404页面
│   │   ├── router/                        # 路由配置
│   │   │   └── index.js
│   │   ├── stores/                        # Pinia状态管理
│   │   │   └── user.js
│   │   ├── api/                           # API接口
│   │   │   ├── request.js                 # axios实例
│   │   │   └── index.js                   # API方法
│   │   ├── assets/
│   │   │   └── styles/
│   │   │       └── global.less            # 全局样式
│   │   ├── App.vue                        # 根组件
│   │   └── main.js                        # 入口文件
│   ├── index.html                         # HTML模板
│   ├── vite.config.js                     # Vite配置
│   ├── package.json                       # npm依赖
│   └── .env                               # 环境变量
│
└── work.md                                # 项目规划文档
```

## 🚀 快速开始

### 前提条件
- Node.js 18.19.0+
- Java 8+
- Maven 3.9.7+
- MySQL 8.0+

### 后端启动

1. **创建数据库**
```bash
# 连接MySQL
mysql -u root -p

# 创建数据库
CREATE DATABASE blog CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE blog;

# 执行SQL初始化脚本（参考work.md中的SQL语句）
```

2. **配置数据库连接**
修改 `blog-backend/src/main/resources/application.yml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/blog?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: your_password
```

3. **编译和运行**
```bash
cd blog-backend
mvn clean install
mvn spring-boot:run
```

后端将在 `http://localhost:8080` 启动

### 前端启动

1. **安装依赖**
```bash
cd blog-frontend
npm install
```

2. **开发模式运行**
```bash
npm run dev
```

前端将在 `http://localhost:5173` 启动

3. **生产环境构建**
```bash
npm run build
```

## 📡 API接口文档

### 用户认证接口

#### 注册
```
POST /api/auth/register
Content-Type: application/json

{
  "username": "user123",
  "email": "user@example.com",
  "password": "password123"
}
```

#### 登录
```
POST /api/auth/login
Content-Type: application/json

{
  "username": "user123",
  "password": "password123"
}

响应:
{
  "code": 200,
  "message": "success",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "user": {
      "id": 1,
      "username": "user123",
      "email": "user@example.com",
      "avatar": "https://..."
    }
  }
}
```

### 文章接口

#### 获取文章列表
```
GET /api/article/list?current=1&size=10&status=1
```

#### 获取文章详情
```
GET /api/article/detail/{id}
```

#### 创建文章（需要认证）
```
POST /api/article/create
Authorization: Bearer {token}
Content-Type: application/json

{
  "title": "文章标题",
  "content": "# Markdown内容",
  "summary": "文章摘要",
  "coverImage": "https://...",
  "status": 1,
  "isPublic": 1
}
```

#### 更新文章（需要认证）
```
PUT /api/article/update/{id}
Authorization: Bearer {token}
```

#### 删除文章（需要认证）
```
DELETE /api/article/delete/{id}
Authorization: Bearer {token}
```

### 评论接口

#### 获取评论列表
```
GET /api/comment/list/{articleId}
```

#### 添加评论（需要认证）
```
POST /api/comment/add
Authorization: Bearer {token}
Content-Type: application/json

{
  "articleId": 1,
  "content": "评论内容",
  "parentId": null
}
```

#### 删除评论（需要认证）
```
DELETE /api/comment/delete/{id}
Authorization: Bearer {token}
```

## 🔐 认证说明

系统使用 JWT Token进行认证，登录后将返回token，后续请求需要在请求头中添加：
```
Authorization: Bearer {token}
```

前端会自动在axios拦截器中处理token的添加。

## 💾 数据库初始化

参考 `work.md` 文件中的"2. 数据库设计"部分，执行所有的CREATE TABLE语句来初始化数据库。

## 🎨 界面特性

- **响应式设计**：适配桌面、平板和手机设备
- **Markdown支持**：文章编辑支持实时预览
- **代码高亮**：自动为代码块进行语法高亮
- **深色主题**：可扩展支持深浅色切换
- **流畅动画**：过渡和悬停效果增强用户体验

## 📝 使用说明

### 基本操作流程

1. **注册和登录**
   - 访问 `/register` 创建新账号
   - 使用账号密码在 `/login` 登录

2. **发布文章**
   - 登录后点击"发布文章"按钮
   - 使用Markdown编辑器编写内容
   - 选择发布或保存草稿

3. **浏览和评论**
   - 在首页浏览所有公开文章
   - 点击文章进入详情页
   - 在详情页发表评论或查看其他评论

4. **管理文章**
   - 访问仪表盘查看文章统计信息
   - 编辑或删除自己的文章
   - 查看文章的浏览量和评论数

## 🔧 配置调整

### 后端配置
修改 `application.yml` 调整：
- 数据库连接
- JWT密钥和过期时间
- 文件上传配置
- 日志级别

### 前端配置
修改 `vite.config.js` 调整：
- 后端API服务器地址
- 开发服务器端口
- 构建优化

## 📚 主要依赖

### 后端依赖
- spring-boot-starter-web
- spring-boot-starter-security
- mybatis-plus-boot-starter
- mysql-connector-java
- jjwt（JWT库）
- lombok

### 前端依赖
- vue@^3.3.4
- vue-router@^4.2.4
- pinia@^2.1.4
- element-plus@^2.4.4
- axios@^1.5.0
- marked@^9.0.0
- highlight.js@^11.8.0

## 🐛 常见问题

### 1. 连接超时
**问题**：前端无法连接后端
**解决**：检查后端是否正在运行，确保端口8080未被占用

### 2. 跨域错误
**问题**：浏览器报跨域错误
**解决**：后端已配置CORS，确保请求头正确

### 3. 数据库连接失败
**问题**：后端启动时数据库连接失败
**解决**：检查MySQL是否运行，用户名密码是否正确

## 📦 部署

### Docker部署（可选）

创建 `docker-compose.yml`：
```yaml
version: '3.8'
services:
  mysql:
    image: mysql:8.0
    environment:
      MYSQL_ROOT_PASSWORD: 1234
      MYSQL_DATABASE: blog
    ports:
      - "3306:3306"
    volumes:
      - mysql-data:/var/lib/mysql

  blog-backend:
    build: ./blog-backend
    ports:
      - "8080:8080"
    depends_on:
      - mysql
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/blog

  blog-frontend:
    build: ./blog-frontend
    ports:
      - "5173:5173"

volumes:
  mysql-data:
```

启动：
```bash
docker-compose up -d
```

## 🤝 贡献

欢迎提交Issue和Pull Request！

## 📄 许可证

MIT License

## 👨‍💻 作者

个人博客系统 - 一个完整的全栈博客解决方案

---

**最后更新**：2025年12月
**项目版本**：1.0.0
