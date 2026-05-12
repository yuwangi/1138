# 智慧图书管理系统 (Library Management System)

## 🛠 技术栈
- **Frontend**: Vue 3, Vite, WindiCSS, Axios, Vue Router
- **Backend**: Java 17, Spring Boot 3.2, Spring Data JPA
- **Database**: MySQL 8.0
- **Infrastructure**: Docker, Docker Compose

## 🚀 启动指南 (How to Run)
1. 确保本地已安装并启动 Docker Desktop。
2. 在项目根目录下打开终端。
3. 执行启动命令：
   ```bash
   docker compose up --build
   ```
4. 等待容器构建并启动完成（首次构建可能需要几分钟）。

## 🔗 服务地址 (Services)
- **前端页面**: http://localhost:3138
- **后端接口**: http://localhost:8138/api
- **数据库**: localhost:3306

## 🧪 测试账号
- **用户名**: `admin`
- **密码**: `123456`
- *(登录页面下方已贴心标注)*

## ✨ 功能特性
- **现代化 UI**: 采用 WindiCSS 打造的响应式界面，登录页左右布局，交互流畅。
- **图书管理**: 支持图书的列表展示、模糊搜索、新增、编辑及删除。
- **安全验证**: 简单的 Admin 登录验证机制。
- **自定义交互**: 删除操作采用精致的自定义模态框，拒绝原生丑陋弹窗。
- **全容器化**: 前后端及数据库完全容器化，环境一致性保障。
