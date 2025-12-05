# 博客系统运行指南

## 完整的一步步启动指南

### 第一步：环境检查

确保你已安装以下环境：

```bash
# 检查Java版本
java -version

# 检查Maven版本
mvn -version

# 检查Node.js版本
node -v
npm -v

# 检查MySQL版本
mysql --version
```

### 第二步：数据库初始化

1. **启动MySQL服务**
   - Windows: 使用MySQL命令行或MySQL Workbench
   - Linux/Mac: `brew services start mysql` 或 `mysql.server start`

2. **创建数据库和初始化表**

   方式一：使用命令行
   ```bash
   # 进入MySQL
   mysql -u root -p
   
   # 执行初始化脚本
   source blog-backend/init.sql;
   ```

   方式二：使用MySQL Workbench
   - 打开 MySQL Workbench
   - 创建新连接
   - 执行 `blog-backend/init.sql` 脚本

3. **验证数据库创建**
   ```bash
   mysql -u root -p
   USE blog;
   SHOW TABLES;
   ```

### 第三步：配置后端

1. **修改数据库配置**

   编辑 `blog-backend/src/main/resources/application.yml`:
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/blog?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
       username: root  # 改为你的MySQL用户名
       password: "1234"  # 改为你的MySQL密码
   ```

2. **检查JWT配置**
   
   验证JWT密钥配置（已预设）：
   ```yaml
   jwt:
     secret: blog-system-secret-key-2025-must-be-long-enough
     expiration: 86400000  # 24小时
   ```

### 第四步：启动后端

1. **编译项目**
   ```bash
   cd blog-backend
   mvn clean install
   ```

2. **运行后端服务**
   ```bash
   mvn spring-boot:run
   ```

   或者构建jar并运行：
   ```bash
   mvn clean package
   java -jar target/blog-backend-1.0.0.jar
   ```

3. **验证后端启动**
   - 在浏览器访问 `http://localhost:8080/api/article/list`
   - 应该能看到JSON响应

### 第五步：启动前端

1. **安装依赖**
   ```bash
   cd blog-frontend
   npm install
   ```

   或使用yarn：
   ```bash
   yarn install
   ```

2. **运行开发服务器**
   ```bash
   npm run dev
   ```

3. **验证前端启动**
   - 打开浏览器访问 `http://localhost:5173`
   - 应该能看到博客首页

### 第六步：测试应用

1. **注册账号**
   - 点击"注册"按钮
   - 填写用户名、邮箱、密码
   - 完成注册

2. **使用演示账号登录**
   - 用户名: demo
   - 密码: demo123

3. **发布文章**
   - 登录后点击"发布文章"
   - 输入标题和内容
   - 点击"发布"

4. **浏览和评论**
   - 在首页查看文章列表
   - 点击文章查看详情
   - 发表评论

## 常见启动问题解决

### 问题1：Java版本错误
```
Error: Unsupported class version
```
**解决**: 确保使用Java 8+
```bash
java -version
```

### 问题2：Maven找不到依赖
```
Could not find artifact
```
**解决**: 
```bash
# 清空本地仓库
rm -rf ~/.m2/repository
mvn clean install
```

### 问题3：MySQL连接失败
```
Communications link failure
```
**解决**:
1. 确保MySQL服务运行: `mysql -u root -p`
2. 检查用户名密码是否正确
3. 检查application.yml中的数据库配置

### 问题4：前端无法连接后端
```
CORS error / Network error
```
**解决**:
1. 确保后端正在运行: http://localhost:8080
2. 检查Vite代理配置
3. 检查浏览器控制台错误信息

### 问题5：Port已被占用
```
Address already in use
```
**解决**:
- 后端(8080): `lsof -i :8080` 找到进程并杀死
- 前端(5173): `lsof -i :5173` 找到进程并杀死

## 生产部署

### 使用Docker部署

1. **构建Docker镜像**
   ```bash
   # 后端
   cd blog-backend
   docker build -t blog-backend .
   
   # 前端
   cd ../blog-frontend
   docker build -t blog-frontend .
   ```

2. **使用Docker Compose启动**
   ```bash
   docker-compose up -d
   ```

### 使用Nginx进行反向代理

创建 `nginx.conf`:
```nginx
server {
    listen 80;
    server_name your-domain.com;

    # 前端
    location / {
        proxy_pass http://localhost:5173;
        proxy_set_header Host $host;
    }

    # API
    location /api {
        proxy_pass http://localhost:8080/api;
        proxy_set_header Host $host;
    }
}
```

## 性能优化建议

### 后端优化
1. 增加数据库索引
2. 配置Redis缓存（可选）
3. 启用Gzip压缩
4. 设置连接池参数

### 前端优化
1. 启用代码分割
2. 压缩资源
3. 使用CDN
4. 启用浏览器缓存

## 监控和日志

### 查看后端日志
```bash
# 实时查看
tail -f logs/blog.log

# 查看特定错误
grep ERROR logs/blog.log
```

### 查看前端错误
- 浏览器开发者工具 (F12)
- Console标签查看JavaScript错误
- Network标签查看API调用

## 备份和恢复

### 备份数据库
```bash
mysqldump -u root -p blog > backup.sql
```

### 恢复数据库
```bash
mysql -u root -p blog < backup.sql
```

## 进阶配置

### 配置HTTPS
1. 申请SSL证书
2. 在application.yml中配置SSL
3. 在前端配置HTTPS代理

### 配置邮件提醒
1. 在application.yml添加邮件配置
2. 在注册时发送确认邮件
3. 在评论时发送通知邮件

### 配置搜索功能
1. 集成Elasticsearch
2. 索引文章内容
3. 实现全文搜索

## 联系支持

如遇到问题，请检查：
1. 环境是否正确安装
2. 数据库是否正常运行
3. 防火墙是否开放端口
4. 日志中是否有错误信息

---

**祝你使用愉快！🎉**
