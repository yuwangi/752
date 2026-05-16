# ============================================
# 全栈 Dockerfile — Java 后端 + Node.js 前端
# docker build -t app . && docker run -p 80:80 app
# ============================================

# Stage 1: 构建前端
FROM node:20-alpine AS frontend-builder
WORKDIR /app
COPY frontend/package*.json ./
RUN npm config set registry https://registry.npmmirror.com && npm install
COPY frontend/ .
RUN npm run build

# Stage 2: 构建 Java 后端
FROM maven:3.9-eclipse-temurin-8 AS backend-builder
WORKDIR /app
COPY backend/pom.xml .
RUN mvn dependency:go-offline -B
COPY backend/src ./src
RUN mvn package -DskipTests

# Stage 3: 最终镜像（JRE + Nginx）
FROM tomcat:9.0-jdk8-openjdk-slim

# 安装 nginx
RUN apt-get update && apt-get install -y --no-install-recommends \
    nginx \
    && rm -rf /var/lib/apt/lists/*

# 部署 Java 后端
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=backend-builder /app/target/speech-backend.war /usr/local/tomcat/webapps/ROOT.war

# 拷贝前端构建产物
COPY --from=frontend-builder /app/dist /usr/share/nginx/html

COPY frontend/nginx.conf /etc/nginx/conf.d/default.conf

# 启动脚本：启动后端 + Nginx
RUN printf '#!/bin/bash\nset -e\ncatalina.sh start\nnginx -g "daemon off;"' > /start.sh \
    && chmod +x /start.sh

EXPOSE 80
CMD ["/start.sh"]
