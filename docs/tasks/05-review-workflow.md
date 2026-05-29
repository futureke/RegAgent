# Task 05：审查主流程

## 目标

把规则引擎和 RAG 检索串起来，形成最小可用的合规审查链路。

---

## 流程

```text
用户提交文案
  → 输入预处理
  → 规则引擎匹配
  → Claim 抽取
  → RAG 检索法规依据
  → 风险评分
  → LLM 生成风险解释
  → LLM 生成合规改写
  → 生成审查结果
```

---

## 要实现的模块

```text
ReviewService
TextPreprocessor
ClaimExtractor
RiskScoringService
ReviewGenerationService
RewriteGenerationService
```

---

## API

```http
POST /api/review/submit
GET /api/review/{taskId}
```

---

## 不要做

- 不要实现 Agent 工具调用；
- 不要实现审计日志；
- 不要实现人工复核；
- 不要实现评测和部署。

---

## 验收标准

- 输入文案后可以输出风险点；
- 可以输出风险等级；
- 可以输出法规依据；
- 可以输出合规改写建议；
- 有端到端测试。
