#!/bin/bash

# Blog系统初始化脚本

echo "=========================================="
echo "个人博客系统 - 初始化脚本"
echo "=========================================="

# 检查前端依赖
echo ""
echo "正在安装前端依赖..."
cd blog-frontend
npm install

if [ $? -eq 0 ]; then
    echo "✓ 前端依赖安装成功"
else
    echo "✗ 前端依赖安装失败"
    exit 1
fi

# 返回项目根目录
cd ..

# 编译后端
echo ""
echo "正在编译后端项目..."
cd blog-backend
mvn clean install

if [ $? -eq 0 ]; then
    echo "✓ 后端编译成功"
else
    echo "✗ 后端编译失败"
    exit 1
fi

cd ..

echo ""
echo "=========================================="
echo "✓ 初始化完成！"
echo "=========================================="
echo ""
echo "后续步骤："
echo "1. 创建MySQL数据库 blog"
echo "2. 执行SQL初始化脚本（参考README.md）"
echo "3. 修改 blog-backend/src/main/resources/application.yml 中的数据库配置"
echo "4. 运行后端: cd blog-backend && mvn spring-boot:run"
echo "5. 运行前端: cd blog-frontend && npm run dev"
echo ""
