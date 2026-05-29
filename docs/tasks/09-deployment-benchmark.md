# Task 09：部署和压测

## 目标

让 RegAgent 可以一键启动，并具备基础压测能力。

---

## 部署目标

```text
docker compose up -d
```

启动：

```text
backend
ai-service
frontend
postgres
redis
qdrant
elasticsearch 或 lightweight keyword index
```

---

## 要实现的文件

```text
deploy/docker-compose.yml
deploy/init.sql
Dockerfile
ai-service/Dockerfile
frontend/Dockerfile
scripts/benchmark.py 或 scripts/k6-review.js
docs/benchmark_report.md
```

---

## 压测接口

```text
POST /api/rule/match
POST /api/rag/search
POST /api/review/submit
POST /api/agent/review
```

---

## 统计指标

```text
Avg Latency
P95 Latency
Success Rate
Rule Engine Latency
RAG Latency
Rerank Latency
LLM Latency
Tool Call Failure Rate
```

---

## 注意

不要编造压测结果。  
没有真实运行结果时，报告中写“待运行”。

---

## 验收标准

- 可以用 Docker Compose 启动核心依赖；
- 有数据库初始化脚本；
- 有压测脚本；
- 有压测报告模板；
- README 有启动说明。
