# 言说社交平台 (Speech Social Platform)

## � 项目简介 (Project Overview)
“言说”是一个现代化的社交阅读与创作平台，致力于为用户提供极其纯粹、优雅的图文排版与社交互动体验。平台从设计到架构均参考了业界领先的标准，采用了毛玻璃（Glassmorphism）设计语言，在视觉感官和用户交互上都能达到“WOW”的惊艳效果。

本项目不仅包含了完整的用户中心、文章创作、详情展示等核心基础功能，还在此基础上加入了点赞、评论等完整的社交属性。

## �🛠 技术栈 (Tech Stack)
### 前端 (Frontend)
- 框架：Vue 2 + ElementUI
- 构建工具：Vite
- 设计语言：Glassmorphism（现代毛玻璃风格）

### 后端 (Backend)
- 核心框架：传统 SSM 架构 (Spring + SpringMVC + MyBatis)
- 语言环境：Java 17
- 密码安全：MD5 摘要加密
- 容器服务器：Tomcat 10

### 数据库 (Database)
- MySQL 8.0 (表结构包含完整外键、注释及初始化数据)

## 🚀 启动指南 (How to Run)
项目支持通过 Docker 进行一键容器化部署，无需在本地配置 Java、Maven、Tomcat、MySQL 等环境。

1. **环境前置**：请确保系统已安装并启动 Docker Desktop。
2. **一键启动**：打开终端，进入项目根目录，执行以下命令：
   ```bash
   docker compose up --build -d
   ```
3. **等待服务就绪**：首次启动需要拉取基础镜像并进行 Maven 编译（已配置构建缓存优化），请耐心等待。服务启动后可通过以下地址访问。

## 🔗 服务地址 (Services)
- **Frontend (前端访问)**: [http://localhost:3752](http://localhost:3752)
- **Backend API (后端接口)**: [http://localhost:8752](http://localhost:8752)
- **Database (数据库内部地址)**: `localhost:3306`

## 🧪 测试账号 (Test Accounts)
为了方便体验产品功能，系统预置了以下测试账号（密码均已通过 MD5 加密存储于数据库中）：
- **管理员 (Admin)**: `admin` / `123456`
- **演示用户 (Demo)**: `demo` / `123456`
