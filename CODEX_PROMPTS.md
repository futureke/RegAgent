# Codex 指令模板

这个文件用于复制给 Codex / coding agent 使用。  
建议每次只让 Codex 完成一个阶段，不要一次性要求完成整个项目。

---

## 通用启动指令

```text
请先阅读 AGENTS.md、README.md 和 docs/RegAgent_Project_Plan_Full.md。

当前项目是 RegAgent：金融营销文案合规审查 Agent。

请严格按照 AGENTS.md 中的开发顺序执行。
不要实现当前任务之外的未来阶段。
不要添加投资建议、股票推荐、合同审查或多 Agent 协作功能。

完成任务后请：
1. 总结修改了哪些文件；
2. 说明新增了哪些接口或类；
3. 说明运行了哪些测试；
4. 说明还有哪些 TODO。
```

---

## 第 1 步指令：场景和样例数据

```text
请阅读 AGENTS.md 和 docs/tasks/01-scenario-and-data.md。

现在只完成第 1 步：场景和样例数据。

要求：
1. 定义金融营销文案合规审查的风险类型枚举；
2. 准备初始规则样本；
3. 准备初始测试文案样本；
4. 准备知识库样本文档目录；
5. 不实现规则引擎逻辑；
6. 不实现 RAG、Agent、审计、评测和部署。

完成后请运行相关测试，并说明修改了哪些文件。
```

---

## 第 2 步指令：规则引擎

```text
请阅读 AGENTS.md 和 docs/tasks/02-rule-engine.md。

现在只完成第 2 步：规则引擎。

要求：
1. 实现 ComplianceRuleMatcher 接口；
2. 实现 KeywordRuleMatcher；
3. 实现 RegexRuleMatcher；
4. 实现 CompositeRuleMatcher；
5. 新增 ComplianceRule 和 RiskHit 模型；
6. 新增 /api/rule/match 接口；
7. 添加规则匹配单元测试；
8. 不实现知识库入库、RAG、Agent、审计、评测和部署。

完成后请运行测试，并说明修改了哪些文件。
```

---

## 第 3 步指令：知识库入库

```text
请阅读 AGENTS.md 和 docs/tasks/03-knowledge-ingestion.md。

现在只完成第 3 步：知识库入库。

要求：
1. 实现 IngestionNode 接口；
2. 实现 DocumentParseNode、TextCleanNode、ArticleSplitNode、MetadataExtractNode；
3. 预留 EmbeddingNode、VectorStoreNode、KeywordIndexNode 的接口；
4. 新增 KnowledgeDocument、KnowledgeChunk、IngestionTask、IngestionNodeLog 模型；
5. 新增文档入库服务和基础接口；
6. 添加条文级切分测试；
7. 不实现完整 RAG 检索；
8. 不实现 Agent、审计、评测和部署。

完成后请运行测试，并说明修改了哪些文件。
```

---

## 第 4 步指令：RAG 检索

```text
请阅读 AGENTS.md 和 docs/tasks/04-rag-retrieval.md。

现在只完成第 4 步：RAG 检索。

要求：
1. 实现 SearchChannel 接口；
2. 实现 VectorSearchChannel；
3. 实现 KeywordSearchChannel；
4. 实现 RuleSearchChannel；
5. 实现 CaseSearchChannel；
6. 实现 SearchResultPostProcessor 接口；
7. 实现 DeduplicateProcessor、ScoreFusionProcessor、RerankProcessor、CitationBuildProcessor；
8. 实现 HybridRetrievalService；
9. 新增 /api/rag/search 接口；
10. 添加 RAG 检索单元测试；
11. 不实现完整审查主流程；
12. 不实现 Agent、审计、评测和部署。

完成后请运行测试，并说明修改了哪些文件。
```

---

## 第 5 步指令：审查主流程

```text
请阅读 AGENTS.md 和 docs/tasks/05-review-workflow.md。

现在只完成第 5 步：审查主流程。

要求：
1. 串联规则引擎和 RAG 检索；
2. 实现 ReviewService；
3. 实现 ClaimExtractor 接口；
4. 实现 RiskScoringService；
5. 实现 ReviewGenerationService；
6. 实现 RewriteGenerationService；
7. 新增 /api/review/submit 和 /api/review/{taskId}；
8. 添加端到端测试；
9. 不实现 Agent 工具调用；
10. 不实现审计日志、人工复核、评测和部署。

完成后请运行测试，并说明修改了哪些文件。
```

---

## 第 6 步指令：Agent 工具调用

```text
请阅读 AGENTS.md 和 docs/tasks/06-agent-tool-calling.md。

现在只完成第 6 步：Agent 工具调用。

要求：
1. 实现 AgentTool 接口；
2. 实现 ToolRegistry；
3. 实现 AgentRuntime；
4. 将规则检测、法规检索、风险评分、合规改写封装成 tools；
5. 实现 ToolPermissionManager；
6. 实现 ToolCallTraceRecorder；
7. 新增 /api/agent/review；
8. 添加工具调用测试；
9. 不实现 MCP；
10. 不实现复杂多 Agent。

完成后请运行测试，并说明修改了哪些文件。
```

---

## 第 7 步指令：审计日志和人工复核

```text
请阅读 AGENTS.md 和 docs/tasks/07-audit-human-review.md。

现在只完成第 7 步：审计日志和人工复核。

要求：
1. 新增 audit_log、tool_call_trace、human_review 相关模型；
2. 在审查流程中写入审计日志；
3. 在 Agent 工具调用中记录 tool trace；
4. 高风险和 UNKNOWN 风险自动进入人工复核；
5. 新增人工复核接口；
6. 新增审计查询接口；
7. 添加测试；
8. 不实现评测和部署。

完成后请运行测试，并说明修改了哪些文件。
```

---

## 第 8 步指令：评测集和实验对比

```text
请阅读 AGENTS.md 和 docs/tasks/08-evaluation.md。

现在只完成第 8 步：评测集和实验对比。

要求：
1. 新增 eval 数据集格式；
2. 新增 100 条初版评测样本；
3. 实现 run_eval.py；
4. 实现 metrics.py；
5. 支持 LLM Only、Naive RAG、Hybrid RAG、Rule+RAG+Agent 四种方案的评测入口；
6. 生成 evaluation_report.md；
7. 不要编造实验结果；
8. 没有真实运行结果时，只写“待运行”。

完成后请运行可运行的测试，并说明修改了哪些文件。
```

---

## 第 9 步指令：部署和压测

```text
请阅读 AGENTS.md 和 docs/tasks/09-deployment-benchmark.md。

现在只完成第 9 步：部署和压测。

要求：
1. 新增 Dockerfile；
2. 新增 docker-compose.yml；
3. 新增数据库初始化脚本；
4. 新增压测脚本；
5. 新增 benchmark_report.md 模板；
6. README 补充启动说明；
7. 不要编造压测结果；
8. 没有真实运行结果时，只写“待运行”。

完成后请说明如何启动和如何压测。
```

---

## 第 10 步指令：亮点增强

```text
请阅读 AGENTS.md 和 docs/tasks/10-advanced-features.md。

现在只完成第 10 步中被明确指定的某一个增强功能。

不要一次性实现所有增强功能。

可选增强包括：
1. Prompt Injection 检测；
2. Bad Case 闭环；
3. 模型降级；
4. MCP 工具服务；
5. 流式输出；
6. 轻量知识图谱。

请先实现用户指定的增强功能。
没有被指定的增强功能不要实现。
```
