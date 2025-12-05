# 个人博客系统开发执行计划

## 技术栈
- 后端：Java 8 + Spring Boot + MyBatis Plus
- 前端：Vue 3 + Vite + javaScript
- 数据库：MySQL
- 其他：Maven, Redis(可选), JWT

电脑已有环境：
- 操作系统：Windows 11
- java 1.8
- jdk路径:C:\Program Files\Java\jdk1.8.0_281
- maven 3.9.7
- maven路径:E:\Maven\apache-maven-3.9.7
- maven本地仓库:E:\Maven\repository
- node 18.19.0
- node路径:E:\node
- npm路径:E:\node\node_modules\npm\bin\npm.cmd
- MySQL 8.0.37
- MySQL路径:C:\Program Files\MySQL\MySQL Server 8.0\bin
- MySQL用户名:root
- MySQL密码:1234
- MySQL端口:3306
- Redis 3.2.100
- Redis路径:C:\Users\Administrator\Desktop\redis
- Redis端口:6379
- tomcat 8.5.100
- tomcat路径:D:\Soft\apache-tomcat-8.5.100

## 1. 技术栈和架构规划

### 1.1 架构设计
- 采用前后端分离架构
- 后端：RESTful API设计
- 前端：单页面应用(SPA)
- 安全认证：JWT Token认证
- 数据缓存：Redis(可选)

### 1.2 项目结构规划
- 后端模块化设计：common, core, api, service, model, config等
- 前端组件化设计：页面组件、业务组件、基础组件

## 2. 数据库设计

### 2.1 用户表(user)
- id: 主键
- username: 用户名
- password: 密码(加密存储)
- email: 邮箱
- avatar: 头像URL
- created_at: 创建时间
- updated_at: 更新时间
- status: 状态

```sql
CREATE TABLE `user` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(255) NOT NULL COMMENT '密码(加密存储)',
  `email` varchar(100) NOT NULL COMMENT '邮箱',
  `avatar` varchar(255) COMMENT '头像URL',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `status` int DEFAULT '1' COMMENT '状态(1:正常,0:禁用)',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  UNIQUE KEY `uk_email` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';
```

### 2.2 文章表(article)
- id: 主键
- title: 标题
- content: 内容
- summary: 摘要
- cover_image: 封面图片
- user_id: 作者ID(外键)
- view_count: 浏览次数
- comment_count: 评论数
- created_at: 创建时间
- updated_at: 更新时间
- status: 状态(草稿/发布)
- is_public: 是否公开

```sql
CREATE TABLE `article` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `title` varchar(255) NOT NULL COMMENT '标题',
  `content` longtext NOT NULL COMMENT '内容',
  `summary` varchar(500) COMMENT '摘要',
  `cover_image` varchar(255) COMMENT '封面图片',
  `user_id` bigint NOT NULL COMMENT '作者ID',
  `view_count` int DEFAULT '0' COMMENT '浏览次数',
  `comment_count` int DEFAULT '0' COMMENT '评论数',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `status` int DEFAULT '0' COMMENT '状态(0:草稿,1:发布)',
  `is_public` tinyint DEFAULT '1' COMMENT '是否公开(1:公开,0:私有)',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`),
  KEY `idx_created_at` (`created_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章表';
```

### 2.3 分类表(category)
- id: 主键
- name: 分类名称
- description: 描述
- created_at: 创建时间

```sql
CREATE TABLE `category` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '分类名称',
  `description` varchar(255) COMMENT '描述',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='分类表';
```

### 2.4 标签表(tag)
- id: 主键
- name: 标签名称
- created_at: 创建时间

```sql
CREATE TABLE `tag` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(50) NOT NULL COMMENT '标签名称',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='标签表';
```

### 2.5 文章分类关联表(article_category)
- article_id: 文章ID
- category_id: 分类ID

```sql
CREATE TABLE `article_category` (
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `category_id` bigint NOT NULL COMMENT '分类ID',
  PRIMARY KEY (`article_id`, `category_id`),
  KEY `idx_category_id` (`category_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章分类关联表';
```

### 2.6 文章标签关联表(article_tag)
- article_id: 文章ID
- tag_id: 标签ID

```sql
CREATE TABLE `article_tag` (
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `tag_id` bigint NOT NULL COMMENT '标签ID',
  PRIMARY KEY (`article_id`, `tag_id`),
  KEY `idx_tag_id` (`tag_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章标签关联表';
```

### 2.7 评论表(comment)
- id: 主键
- content: 评论内容
- article_id: 文章ID
- user_id: 用户ID
- parent_id: 父评论ID(用于回复)
- created_at: 创建时间
- status: 状态

```sql
CREATE TABLE `comment` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `content` varchar(1000) NOT NULL COMMENT '评论内容',
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `parent_id` bigint COMMENT '父评论ID(用于回复)',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `status` int DEFAULT '1' COMMENT '状态(0:待审核,1:已发布,-1:已删除)',
  PRIMARY KEY (`id`),
  KEY `idx_article_id` (`article_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_parent_id` (`parent_id`),
  KEY `idx_created_at` (`created_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='评论表';
```

## 3. 后端开发

### 3.1 SpringBoot项目搭建
- 创建Maven项目
  - 使用Spring Initializer创建项目
  - 选择Java 8版本
  - 选择必要的依赖项
- 配置依赖：
  - Spring Boot Starter Web
  - Spring Boot Starter Security
  - MyBatis Plus Boot Starter
  - MySQL Driver
  - JJWT (JWT实现)
  - Lombok (简化代码)
  - Spring Boot Starter Test
- 配置application.yml/properties
  - 数据库连接配置
  - MyBatis Plus配置
  - 服务器配置
  - 日志配置
- 创建项目基础结构
  - com.example.blog (主包)
    - common (公共组件)
    - config (配置类)
    - controller (控制器)
    - service (服务层)
    - mapper (数据访问层)
    - model (实体类)
    - dto (数据传输对象)
    - exception (异常处理)
    - utils (工具类)

### 3.2 基础组件开发
- 全局异常处理
- 统一响应格式
- 日志配置
- 跨域配置
- 分页插件配置

### 3.3 用户管理模块
- 用户实体类设计
  - User实体类(对应user表)
  - 使用Lombok简化代码
  - 添加MyBatis Plus注解
- 用户DTO设计
  - LoginDTO (登录请求)
  - RegisterDTO (注册请求)
  - UserInfoDTO (用户信息响应)
  - UpdateUserDTO (更新用户信息)
- 用户Mapper接口
  - 继承BaseMapper
  - 自定义查询方法(按用户名查询等)
- 用户Service实现
  - 用户注册逻辑(密码加密、用户名唯一性校验)
  - 用户登录逻辑(密码验证、JWT生成)
  - 用户信息查询与更新
  - 密码修改功能
- 用户Controller实现
  - 注册接口
  - 登录接口
  - 获取用户信息接口
  - 更新用户信息接口
  - 修改密码接口
- 安全认证配置
  - JWT Token生成与验证
  - 密码加密使用BCrypt
  - 拦截器配置验证Token
  - CORS跨域配置

### 3.4 文章管理模块
- 文章相关实体类设计
  - Article实体类(对应article表)
  - Category实体类(对应category表)
  - Tag实体类(对应tag表)
  - ArticleCategory关联实体
  - ArticleTag关联实体
  - 使用Lombok简化代码
  - 添加MyBatis Plus注解
- 文章DTO设计
  - ArticleDTO (文章信息)
  - CreateArticleDTO (创建文章)
  - UpdateArticleDTO (更新文章)
  - ArticleListDTO (文章列表项)
  - ArticleDetailDTO (文章详情)
- 文章Mapper接口
  - ArticleMapper (基本CRUD操作)
  - CategoryMapper (分类管理)
  - TagMapper (标签管理)
  - 自定义查询方法(分页查询、条件查询、搜索等)
- 文章Service实现
  - 文章CRUD操作
  - 文章发布/草稿保存逻辑
  - 文章搜索功能(按标题/内容/作者)
  - 文章分类和标签关联管理
  - 文章访问统计和更新
  - 文章列表分页查询
- 文章Controller实现
  - 创建文章接口
  - 获取文章列表接口
  - 获取文章详情接口
  - 更新文章接口
  - 删除文章接口
  - 文章搜索接口
  - 分类管理接口
  - 标签管理接口
- 关联关系处理
  - 文章与分类的多对多关系
  - 文章与标签的多对多关系
  - 事务管理确保数据一致性

### 3.5 文件上传模块
- 后端文件上传配置
  - Spring Boot文件上传配置(max-file-size, max-request-size)
  - 文件存储路径配置
  - 临时文件清理策略
- 文件上传Controller
  - 单文件上传接口
  - 多文件上传接口
  - 文件信息返回(URL, 文件名, 大小等)
- 文件服务实现
  - 文件存储逻辑(本地存储或云存储)
  - 文件重命名策略
  - 文件类型验证
  - 文件大小限制
- 文件访问控制
  - 权限验证过滤器
  - 文件URL安全处理
  - 防盗链配置(可选)
- 富文本编辑器后端支持
  - 编辑器图片上传接口
  - 视频上传接口
  - 资源管理接口

### 3.6 评论管理模块
- 评论实体类设计
  - Comment实体类(对应comment表)
  - CommentDTO设计
- 评论Mapper接口
  - 基础CRUD操作
  - 按文章ID查询评论
  - 按用户ID查询评论
- 评论Service实现
  - 评论CRUD操作
  - 评论回复功能实现
  - 评论审核机制
  - 评论层级结构构建
- 评论Controller实现
  - 获取评论列表接口
  - 添加评论接口
  - 删除评论接口
  - 审核评论接口

### 3.7 数据统计模块
- 访问量统计
  - 页面访问量记录
  - 文章阅读量统计
  - 热门文章排行
- 文章统计
  - 分类文章数量统计
  - 标签使用频率统计
  - 文章发布趋势
- 用户活跃度统计(可选)
  - 登录记录
  - 操作日志
  - 用户贡献度分析

### 3.8 访问控制模块
- Spring Security配置
  - 安全配置类
  - 认证管理器配置
  - 授权规则设置
- JWT拦截器实现
  - Token验证逻辑
  - 用户信息提取
  - 权限检查
- 资源访问控制
  - URL级别权限控制
  - 方法级别权限控制(@PreAuthorize注解)
  - 数据级别权限控制(用户只能访问自己的资源)

## 4. 前端开发

### 4.1 Vue3项目搭建
- 使用Vite创建Vue3项目
  - 命令：`npm create vite@latest blog-frontend -- --template`
  - 选择Vue + JavaScript模板
  - 创建项目目录结构
- 安装核心依赖
  - Vue Router (路由管理)
  - Pinia (状态管理)
  - Axios (HTTP请求)
  - Element Plus (UI组件库)
  - Marked/Prismjs (Markdown支持)
  - dayjs (日期处理)
  - @vueuse/core (Vue组合式API工具集)
- 配置项目
  - vite.config.ts配置
  - .eslintrc.js配置
  - 环境变量配置(.env.development, .env.production)
- 创建项目基础结构
  - src/
    - assets/ (静态资源)
    - components/ (公共组件)
    - views/ (页面组件)
    - layouts/ (布局组件)
    - router/ (路由配置)
    - store/ (Pinia状态管理)
    - api/ (API接口封装)
    - utils/ (工具函数)
    - hooks/ (自定义hooks)
    - styles/ (全局样式)
    - constants/ (常量定义)
- 配置路由
  - 公共路由(首页、文章列表、文章详情等)
  - 认证路由(登录、注册)
  - 管理后台路由(需要权限验证)

### 4.2 公共组件开发
- 导航栏组件
  - 响应式设计(移动端/桌面端)
  - 导航链接配置
  - 用户登录状态显示
  - 搜索功能集成
- 页脚组件
  - 网站信息展示
  - 社交媒体链接
  - 版权信息
- 侧边栏组件
  - 分类列表
  - 热门标签
  - 最新文章
  - 作者信息
- 分页组件
  - 页码导航
  - 每页条数选择
  - 跳转到指定页
- 消息提示组件
  - 成功/错误/警告提示
  - 可配置的显示时长
  - 关闭功能
- 加载状态组件
  - 骨架屏
  - 加载动画

### 4.3 用户界面
- 登录页面
  - 表单验证
  - 记住密码功能
  - 登录状态保存
  - JWT Token存储
- 注册页面
  - 表单验证
  - 密码强度检查
  - 验证码功能(可选)
- 用户中心
  - 个人信息展示
  - 文章管理入口
  - 评论管理入口
- 个人信息编辑页面
  - 头像上传
  - 基本信息修改
  - 密码修改

### 4.4 博客前台页面
- 首页文章列表
  - 文章卡片展示
  - 分页加载
  - 文章筛选(按时间/热度)
  - 响应式布局
- 文章详情页
  - 文章内容展示
  - 代码高亮
  - 目录导航
  - 点赞/分享功能
  - 作者信息展示
- 分类页面
  - 分类列表
  - 按分类筛选文章
  - 分类统计信息
- 标签页面
  - 标签云展示
  - 按标签筛选文章
  - 标签使用统计
- 关于页面
  - 作者介绍
  - 网站信息
  - 联系方式
- 搜索页面
  - 搜索结果展示
  - 搜索历史记录
  - 热门搜索推荐
- 评论组件
  - 评论列表
  - 评论发表功能
  - 评论回复功能
  - 评论点赞

### 4.5 管理后台页面
- 仪表盘
  - 数据统计图表
  - 最近文章/评论展示
  - 系统状态监控
- 文章管理页面
  - 文章列表展示
  - 文章搜索和筛选
  - 文章批量操作
  - 快速编辑功能
- 分类管理页面
  - 分类CRUD操作
  - 分类排序
  - 分类统计信息
- 标签管理页面
  - 标签CRUD操作
  - 标签使用统计
- 评论管理页面
  - 评论列表展示
  - 评论审核功能
  - 评论回复和删除
- 文件管理页面
  - 上传文件列表
  - 文件分类管理
  - 文件搜索和预览

### 4.6 富文本编辑器集成
- 选择并集成富文本编辑器
  - TinyMCE配置与集成
  - 或Quill编辑器配置
  - 或CKEditor配置
- 编辑器自定义配置
  - 工具栏配置
  - 主题设置
  - 快捷键配置
- 图片上传集成
  - 编辑器内图片上传组件
  - 拖拽上传支持
  - 图片预览和编辑
- 代码高亮支持
  - Prismjs集成
  - 支持多种编程语言
  - 代码行号显示
- 编辑器与表单集成
  - 数据绑定
  - 表单验证
  - 内容格式化处理

### 4.7 博客页面渲染优化
- 首屏加载优化
  - 组件懒加载
  - 资源预加载
  - 图片懒加载
- SEO优化
  - 页面标题和描述
  - 语义化HTML结构
  - 静态站点生成(可选)
- 响应式设计
  - 移动端适配
  - 不同屏幕尺寸优化
  - 触摸友好的交互
- 主题定制
  - 深色/浅色模式切换
  - 自定义主题色彩
  - 字体大小调整

## 5. 系统测试与部署

### 5.1 单元测试
- 后端Service测试
  - JUnit测试用例
  - Mockito模拟依赖
  - 测试覆盖率要求
- 前端组件测试
  - Vue Test Utils
  - Jest测试框架
  - 组件行为测试

### 5.2 集成测试
- API接口测试
  - 编写测试用例
  - 自动化API测试脚本
  - 接口性能和压力测试
- 前后端集成测试
  - 端到端测试方案
  - Cypress测试框架配置
  - 模拟用户操作流程测试

### 5.3 性能测试
- 页面加载性能
  - Lighthouse性能分析
  - 关键渲染路径优化
  - 资源加载瀑布图分析
- API响应时间
  - JMeter性能测试
  - 接口响应时间监控
  - 数据库查询优化
- 服务器负载测试
  - 并发用户测试
  - 系统稳定性测试
  - 资源占用监控

### 5.4 部署准备
- 配置文件分离
  - 开发/测试/生产环境配置分离
  - 敏感配置外部化
  - 配置文件版本管理
- 环境变量配置
  - 数据库连接信息
  - JWT密钥配置
  - 文件存储路径
- 数据库备份策略
  - 定期备份计划
  - 备份自动化脚本
  - 备份恢复测试
- 日志配置
  - 日志级别设置
  - 日志轮转策略
  - 日志分析工具集成

### 5.5 部署方案
- Docker容器化
  - Dockerfile编写
  - Docker Compose配置
  - 多容器编排
- Nginx配置
  - 静态资源托管
  - 反向代理设置
  - 负载均衡配置(可选)
- SSL证书配置
  - HTTPS启用
  - 证书自动续期
  - 安全头部配置
- CI/CD流程
  - GitLab CI/GitHub Actions配置
  - 自动化构建脚本
  - 自动部署流程

## 6. 优化与扩展

### 6.1 性能优化
- 数据库优化
  - 索引优化
  - 查询语句优化
  - 数据库连接池配置
- 缓存策略优化
  - Redis缓存配置
  - 热点数据缓存
  - 缓存失效策略
- 前端优化
  - 资源压缩和合并
  - 代码分割
  - CDN加速(可选)
- 后端优化
  - 接口响应优化
  - 异步处理
  - 连接池优化

### 6.2 安全加固
- XSS防护
  - 输入验证
  - 输出编码
  - Content Security Policy配置
- CSRF防护
  - CSRF Token实现
  - 同源策略配置
- SQL注入防护
  - 参数化查询
  - 权限控制
- 敏感信息保护
  - 密码加密存储
  - HTTPS传输
  - 敏感数据脱敏
- 接口安全
  - 接口限流
  - 接口幂等性设计
  - 请求频率限制

### 6.3 功能扩展
- 文章增强功能
  - 文章点赞功能
  - 文章分享功能
  - 文章打赏功能(可选)
- 用户互动功能
  - 订阅功能
  - 站内信功能
  - 用户关注功能(可选)
- 编辑器扩展
  - Markdown编辑器支持
  - 代码片段管理
  - 数学公式支持(可选)
- 管理功能增强
  - 数据统计报表
  - 用户行为分析
  - 定时任务管理

## 7. 注意事项

1. 确保代码规范和注释完整
2. 关注安全性，特别是用户认证和数据存储
3. 保持良好的代码结构，便于后续维护和扩展
4. 考虑系统的可扩展性，为未来功能预留接口
