# RegAgent

> 基于 RAG、规则引擎与 Agent 工具调用的金融营销合规审查智能体。

RegAgent 是一个面向金融营销材料的合规审查系统，主要用于识别金融产品宣传文案、客服话术、投顾材料、直播脚本等内容中的潜在合规风险，并给出法规依据、风险等级、修改建议和审计记录。

本项目的核心目标不是构建一个普通的聊天机器人，而是构建一个具备 **规则判断、法规检索、证据引用、风险分级、合规改写、人工复核和审计留痕** 能力的企业级 Agent 应用。

---

## 项目背景

金融营销场景对内容准确性、合规性和可追溯性要求很高。传统关键词规则系统容易漏掉隐性违规表达，而单纯依赖大模型又容易出现幻觉、误判和不可解释的问题。

RegAgent 采用混合架构：

- 使用 **规则引擎** 识别高确定性违规表达；
- 使用 **RAG 检索** 提供法规、制度和案例依据；
- 使用 **LLM Agent** 完成语义理解、风险解释和合规改写；
- 使用 **审计日志** 记录每一次判断过程；
- 使用 **人工复核机制** 处理高风险和灰区案例。

---

## 核心能力

### 1. 金融营销文案审查

支持对以下内容进行合规检查：

- 基金、证券、理财产品营销文案；
- 金融客服话术；
- 投顾材料；
- 活动页宣传语；
- 短视频 / 直播金融脚本；
- 产品说明中的风险提示内容。

示例输入：

```text
本产品收益稳定，风险极低，适合所有投资者，预期年化收益可达 6%。
```

示例输出：

```text
审查结论：高风险，建议人工复核

风险点：
1. “风险极低”可能存在弱化风险提示的问题。
2. “适合所有投资者”存在投资者适当性泛化风险。
3. “预期年化收益可达 6%”需要补充收益不确定性说明。

建议改写：
本产品适合风险承受能力匹配的投资者。产品收益受市场波动等因素影响，相关收益测算不代表未来实际表现，请投资者充分阅读产品说明书和风险揭示书。
```

---

### 2. 规则引擎

规则引擎用于识别高风险、强规则类违规表达。

支持检测的风险类型包括：

| 风险类型 | 示例 |
|---|---|
| 保本保收益 | 稳赚不赔、保证收益、保本保息 |
| 弱化风险 | 无风险、风险极低、放心买 |
| 适当性泛化 | 适合所有人、人人都能买 |
| 夸大宣传 | 行业第一、最高收益、爆款必买 |
| 诱导性表达 | 限时抢购、错过不再有 |
| 内幕暗示 | 内部消息、提前知道、稳赚机会 |

规则示例：

```json
{
  "rule_code": "GUARANTEED_RETURN_001",
  "risk_type": "GUARANTEED_RETURN",
  "severity": "HIGH",
  "patterns": ["稳赚不赔", "保证收益", "保本保息", "无风险"],
  "description": "禁止使用保证性收益表达",
  "suggestion": "应增加投资风险提示，不得承诺收益。"
}
```

---

### 3. RAG 法规检索

RegAgent 使用 RAG 检索相关法规、内部制度和历史案例，为审查结论提供依据。

检索流程：

```text
文案输入
  → Claim 抽取
  → 关键词检索
  → 向量检索
  → Hybrid Fusion
  → Rerank
  → 证据引用生成
```

支持的检索方式：

- BM25 关键词检索；
- 向量语义检索；
- Hybrid Retrieval；
- Rerank 重排序；
- 法规条文级引用；
- 历史案例召回；
- 合规改写模板召回。

---

### 4. Agent 工具调用

RegAgent 不是固定流程脚本，而是一个轻量级 Agent Harness。

Agent 可调用以下工具：

| 工具 | 功能 |
|---|---|
| `extract_claims` | 抽取收益承诺、风险描述、适当性表述等 claim |
| `match_risk_rules` | 调用规则引擎识别高危表达 |
| `retrieve_regulations` | 检索相关法规、制度和案例 |
| `rerank_evidence` | 对候选证据进行重排序 |
| `score_risk` | 计算风险分数和风险等级 |
| `rewrite_compliant_text` | 生成合规改写版本 |
| `generate_audit_report` | 生成审查报告 |
| `submit_human_review` | 高风险任务提交人工复核 |

Agent Loop 示例：

```text
用户输入
  → Agent 判断是否需要调用工具
  → 执行工具
  → 返回工具结果
  → Agent 综合判断
  → 输出审查结论
```

---

### 5. 风险分级

系统将审查结果分为四类：

| 风险等级 | 说明 | 系统动作 |
|---|---|---|
| LOW | 低风险 | 给出修改建议 |
| MEDIUM | 中风险 | 建议人工复核 |
| HIGH | 高风险 | 必须人工复核 |
| UNKNOWN | 证据不足 | 拒绝给出确定结论 |

风险评分综合考虑：

- 规则命中情况；
- 法规证据相关性；
- 历史案例相似度；
- LLM 语义判断结果；
- 是否缺失风险提示；
- 是否涉及投资者适当性问题。

---

### 6. 审计留痕

每一次审查都会生成完整审计记录，包括：

- 原始输入；
- 命中规则；
- 检索到的法规依据；
- Agent 工具调用轨迹；
- 模型名称；
- Prompt 版本；
- 风险分数；
- 风险等级；
- 最终结论；
- 人工复核状态。

审计日志示例：

```json
{
  "audit_id": "audit_001",
  "input_text": "本产品收益稳定，风险极低，适合所有投资者。",
  "risk_level": "HIGH",
  "risk_score": 86,
  "matched_rules": ["GUARANTEED_RETURN_001", "SUITABILITY_001"],
  "retrieved_evidence": ["rule_doc_001#article_10"],
  "model_name": "qwen-plus",
  "prompt_version": "review_prompt_v3",
  "human_review_status": "PENDING"
}
```

---

## 系统架构

```text
RegAgent
├── Web Console
│   ├── 文案审查
│   ├── 知识库管理
│   ├── 规则管理
│   ├── 审计日志
│   └── 人工复核
│
├── Backend Service
│   ├── Review Service
│   ├── Rule Engine
│   ├── Knowledge Service
│   ├── Audit Service
│   ├── Human Review Service
│   └── Evaluation Service
│
├── AI Service
│   ├── Agent Runtime
│   ├── Tool Registry
│   ├── RAG Retriever
│   ├── Reranker
│   ├── Risk Scorer
│   └── Rewriter
│
├── Storage
│   ├── PostgreSQL / MySQL
│   ├── Redis
│   ├── Elasticsearch
│   └── Qdrant / Milvus / pgvector
│
└── Model Layer
    ├── LLM
    ├── Embedding Model
    └── Rerank Model
```

---

## 技术栈

### Backend

- Java / Spring Boot
- MyBatis-Plus
- PostgreSQL / MySQL
- Redis
- Elasticsearch / OpenSearch

### AI Service

- Python
- FastAPI
- LangChain / LangGraph / 自研 Agent Loop
- Qdrant / Milvus / pgvector
- vLLM / Ollama / OpenAI-compatible API

### Frontend

- React
- TypeScript
- Ant Design

### DevOps

- Docker
- Docker Compose
- GitHub Actions
- 日志追踪
- 简单指标监控

---

## 项目结构

```text
regagent/
├── backend/
│   ├── regagent-framework/
│   ├── regagent-infra-ai/
│   └── regagent-bootstrap/
│
├── ai-service/
│   ├── app/
│   │   ├── agent/
│   │   ├── rag/
│   │   ├── compliance/
│   │   ├── eval/
│   │   └── mcp/
│   └── requirements.txt
│
├── frontend/
│   └── src/
│
├── deploy/
│   ├── docker-compose.yml
│   └── init.sql
│
├── docs/
│   ├── architecture.md
│   ├── rag_design.md
│   ├── agent_design.md
│   └── evaluation_report.md
│
└── README.md
```

---

## 核心流程

### 1. 知识库入库流程

```text
上传法规 / 制度 / 案例文档
  → 文档解析
  → 文本清洗
  → 条文级切分
  → 元数据抽取
  → Embedding 生成
  → 写入向量库
  → 写入关键词索引
  → 生成入库日志
```

### 2. 合规审查流程

```text
用户提交文案
  → 输入安全检测
  → Claim 抽取
  → 规则引擎扫描
  → RAG 法规检索
  → Rerank 证据排序
  → 风险评分
  → Agent 综合判断
  → 生成审查结论
  → 生成合规改写
  → 写入审计日志
  → 高风险进入人工复核
```

---

## API 示例

### 提交审查任务

```http
POST /api/review/submit
```

请求：

```json
{
  "text": "本产品收益稳定，风险极低，适合所有投资者。",
  "materialType": "MARKETING_COPY"
}
```

响应：

```json
{
  "taskId": "10001",
  "status": "PROCESSING"
}
```

### 获取审查结果

```http
GET /api/review/{taskId}
```

响应：

```json
{
  "taskId": "10001",
  "riskLevel": "HIGH",
  "riskScore": 86,
  "needHumanReview": true,
  "risks": [
    {
      "riskType": "SUITABILITY_GENERALIZATION",
      "textSpan": "适合所有投资者",
      "reason": "存在适当性泛化风险",
      "evidence": [
        {
          "title": "金融营销宣传合规规范",
          "article": "第十条",
          "content": "不得泛化宣称金融产品适合所有投资者。"
        }
      ]
    }
  ],
  "rewrite": "本产品适合风险承受能力匹配的投资者，投资前请充分阅读产品说明书和风险揭示书。"
}
```

---

## 评测体系

RegAgent 设计了面向金融合规场景的评测集，用于评估系统效果。

### 评测数据类型

- 合规文案；
- 明显违规文案；
- 隐性违规文案；
- 多风险文案；
- 灰区文案；
- Prompt Injection 对抗样本。

### 评测指标

| 指标 | 说明 |
|---|---|
| Risk Recall | 高风险违规召回率 |
| Risk Precision | 风险识别准确率 |
| False Positive Rate | 误报率 |
| Citation Accuracy | 法规引用准确率 |
| Rewrite Quality | 改写可用率 |
| Hallucination Rate | 幻觉率 |
| Tool Call Accuracy | 工具调用准确率 |
| P95 Latency | P95 响应延迟 |

### 实验对比

计划对比以下方案：

1. LLM Only；
2. Naive RAG；
3. Hybrid RAG + Rerank；
4. Rule Engine + RAG + Agent。

---

## Roadmap

### Phase 1：MVP

- [ ] 文案审查主流程
- [ ] 规则引擎
- [ ] 法规知识库
- [ ] 向量检索
- [ ] 基础审查报告

### Phase 2：RAG 增强

- [ ] BM25 + 向量混合检索
- [ ] Rerank
- [ ] 法规条文级引用
- [ ] 历史案例召回
- [ ] 合规改写模板

### Phase 3：Agent 化

- [ ] Agent Loop
- [ ] Tool Registry
- [ ] Permission Control
- [ ] Context Manager
- [ ] Tool Call Trace

### Phase 4：工程化

- [ ] 审计日志
- [ ] 人工复核
- [ ] Docker Compose 部署
- [ ] Redis 缓存
- [ ] 模型降级
- [ ] P95 延迟统计

### Phase 5：评测闭环

- [ ] 构建评测集
- [ ] 自动化评测脚本
- [ ] Bad Case 分析
- [ ] Prompt 版本管理
- [ ] 指标看板

---

## 项目亮点

- 不是简单的 Chatbot，而是面向金融合规场景的 Agent 系统；
- 不是纯 LLM 判断，而是规则引擎 + RAG + LLM 三层判定；
- 支持法规依据引用，降低幻觉风险；
- 支持审计留痕，保证结论可追溯；
- 支持高风险人工复核，避免模型替代最终审批；
- 支持评测集和实验对比，能够量化系统效果；
- 支持工具调用和 Agent Harness，具备较强工程扩展性。

---

## 免责声明

RegAgent 仅用于金融营销材料合规辅助审查和技术研究，不构成法律意见、投资建议或最终合规审批结论。实际业务场景中，所有高风险或存在争议的内容均应由具备资质的合规人员进行人工复核。

---

## License

MIT License
