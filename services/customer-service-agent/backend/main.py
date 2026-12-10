"""小张电商客服 Agent 后端入口。"""

from __future__ import annotations

from pathlib import Path

from agent_runtime.telemetry import access_log_enabled, configure_logging

configure_logging(Path(__file__).resolve().parent)

import uvicorn

from api.routes import app


if __name__ == "__main__":
    uvicorn.run("main:app", host="0.0.0.0", port=8000, access_log=access_log_enabled(), log_config=None, reload=True)
