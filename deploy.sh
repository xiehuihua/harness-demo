#!/bin/bash

# 部署脚本 - harness-demo 应用

# 配置变量
CONTAINER_NAME="harness-demo"
IMAGE_NAME="harness-demo:latest"
PORT=8080

echo "开始部署 ${CONTAINER_NAME}..."

# 1. 停止旧容器
echo "停止旧容器..."
docker stop ${CONTAINER_NAME} 2>/dev/null || true

# 2. 删除旧容器
echo "删除旧容器..."
docker rm ${CONTAINER_NAME} 2>/dev/null || true

# 3. 拉取最新镜像
echo "拉取最新镜像..."
docker pull ${IMAGE_NAME}

# 4. 启动新容器
echo "启动新容器..."
docker run -d \
  --name ${CONTAINER_NAME} \
  -p ${PORT}:${PORT} \
  --restart=always \
  ${IMAGE_NAME}

# 检查容器状态
if [ $? -eq 0 ]; then
    echo "部署成功！容器 ${CONTAINER_NAME} 已启动"
    echo "访问地址: http://localhost:${PORT}"
    docker ps | grep ${CONTAINER_NAME}
else
    echo "部署失败！"
    exit 1
fi