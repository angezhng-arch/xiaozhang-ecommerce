# 小张电商｜洁柔纸品商城与智能客服 Agent 系统

面向洁柔纸品电商业务场景打造的全栈系统，覆盖 **C 端纸品商城、运营管理后台、智能客服 Agent 引擎与 Agent 可观测性 / 回归评测调试台**，完整跑通商品事实查询、混合 RAG 规则答疑、售后工作流人工审批（HITL）与离线回归评测闭环。

> 说明：本项目为面向洁柔纸品电商业务形态的个人全栈工程实践，非品牌官方旗舰店。

---

## 核心架构

```text
┌──────────────────────┐        ┌──────────────────────────────────────────┐
│  C 端商城 & 管理后台   │        │  智能客服 Agent 调试与评测台 (React+Vite)  │
│  (Spring Boot+React) │        │  Trace / RAG 引用 / HITL 审批 / 成本 / Eval │
└──────────┬───────────┘        └────────────────────┬─────────────────────┘
           │ REST API                                │ HTTP / SSE
           ▼                                         ▼
┌──────────────────────┐        ┌──────────────────────────────────────────┐
│  电商业务后端 (MySQL)  │◀──────▶│  客服 Agent 服务 (Python / FastAPI)        │
│  商品 / 库存 / 订单 /  │ Tool   │  Router → Hybrid RAG → Tool Calling →    │
│  售后工单 / 用户画像   │ Call   │  LangGraph HITL 工作流 → Guardrails/Eval  │
└──────────────────────┘        └──────────────────────────────────────────┘
```

## 核心能力

- **事实与规则分层处理**：商品标价、活动价、实时库存与订单物流通过 Tool Calling 实时查询业务数据库，杜绝 RAG 幻觉；平台满减规则、退换货政策通过 Hybrid RAG（向量 + 关键词 + Reranker）检索并输出可追溯 Citation。
- **高风险售后 HITL 人工接管**：未发货退款、敏感售后等涉及交易权益的动作自动触发 `require_approval` 断点挂起（支持 `workflow_id` + `resume_token` 持久化恢复），由人工审核批准、拒绝或补充信息后继续执行。
- **安全边界与防注入策略**：针对越权查单、诱导提问与 Prompt 注入设置防护规则与禁用工具拦截，对低置信度场景自动降级或转人工。
- **内置自动化回归评测（Eval）**：支持 `POST /eval/run` 一键运行多维度回归用例集，按**工具路径、RAG 引用、Trace 信号、状态边界、安全禁用、回答信号** 6 个维度输出通过率与 Badcase 定位指引。

---

## 目录结构

- `ecommerce-backend/`：商城与管理后台业务后端（Java Spring Boot + MySQL），托管商城前端与后台静态资源
- `frontend/`：客服 Agent 调试与评测后台（TypeScript + React + Vite）
- `services/customer-service-agent/`：客服 Agent 引擎（Python + FastAPI + LangGraph + RAG + Eval Runner）
- `doc/runbook.md`：完整部署与联调手册
- `docker-compose.yml` / `docker-compose.infra.yml`：MySQL、商城服务与可选 Chroma 向量库编排

---

## 本地运行

详细步骤见 [`doc/runbook.md`](./doc/runbook.md)，快速启动如下（均在项目根目录执行）：

1. **启动基础设施与电商后端**（需先启动 Docker Desktop）：
```bash
docker compose up -d
```

2. **配置模型密钥**：复制 `services/customer-service-agent/app.env.example` 为 `services/customer-service-agent/app.env`，填入 `AGENT_OPENAI_API_KEY`（该文件已忽略，请勿提交）。

3. **启动智能客服 Agent 服务**：
```bash
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
cd services/customer-service-agent/backend
python main.py
```

4. **启动 Agent 调试与评测台**：
```bash
cd frontend
npm install
npm run dev -- --host 0.0.0.0 --port 5173
```

### 访问地址
- 商城前台：`http://127.0.0.1:8081/`（测试账号：`zhangsan` / `123456`）
- 管理后台：`http://127.0.0.1:8081/admin`（管理员：`admin` / `admin123456`）
- 调试与评测台：`http://127.0.0.1:5173/`
- 客服 Agent API：`http://127.0.0.1:8000/`（健康检查 `/health`，回归评测 `POST /eval/run`）
