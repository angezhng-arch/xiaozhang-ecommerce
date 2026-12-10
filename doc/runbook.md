# 运行手册

这份手册用于在本机启动小张电商演示：洁柔纸品商城、管理后台、客服 Agent 和调试台。页脚「本地演示商店，并非品牌官方旗舰店」为预期文案。

默认在项目根目录执行命令。项目根目录包含 `ecommerce-backend/`、`frontend/`、`services/customer-service-agent/` 和 `docker-compose.yml`。

## 1. 环境要求

- Docker Desktop
- Java 17+（如需重新打包商城 jar）
- Python 3.13+
- Node.js 20.19+ 或 22.12+（调试台使用 Vite）
- npm

安装 Docker Desktop 后，先启动 Docker Desktop，等待 Docker Engine 就绪。

```bash
docker --version
docker compose version
```

## 2. 配置模型 API Key

客服 Agent 通过 OpenAI 兼容接口调用模型。默认示例指向硅基流动，也可以换成其他兼容平台。

把 `services/customer-service-agent/app.env.example` 复制为 `services/customer-service-agent/app.env`，只在本机填写 `AGENT_OPENAI_API_KEY`。不要把该文件提交到 Git，也不要通过聊天或截图分享密钥。

```bash
cp services/customer-service-agent/app.env.example services/customer-service-agent/app.env
open -e services/customer-service-agent/app.env
```

## 3. 启动商城与数据库

```bash
docker compose up -d
```

请不要执行 `docker compose --build` 或 `docker compose down -v`，以免重建镜像或清空数据卷。商城和管理后台由 `ecommerce-service` 托管：

- 商城 http://127.0.0.1:8081/
- 管理后台 http://127.0.0.1:8081/admin

演示账号：商城 `zhangsan` / `123456`，后台 `admin` / `admin123456`。

健康检查：http://127.0.0.1:8081/actuator/health 应返回 `{"status":"UP"}`。

## 4. 启动客服 Agent

```bash
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
cd services/customer-service-agent/backend
python main.py
```

默认监听 http://127.0.0.1:8000/ ，健康检查：http://127.0.0.1:8000/health

## 5. 启动调试台

```bash
cd frontend
npm install
npm run dev -- --host 0.0.0.0 --port 5173
```

浏览器打开 http://127.0.0.1:5173/ 。调试台用于观察工具调用、RAG、推理、工作流、HITL 和评测，不是面向顾客的商城页面。
