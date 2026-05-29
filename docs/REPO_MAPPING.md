# RegAgent 与参考仓库代码映射

本文件说明 RegAgent 的开发计划如何对应参考仓库的代码和架构思想。

---

## 1. Ragent 对应关系

Ragent 的核心价值是企业级 RAG 工程结构。RegAgent 主要借鉴它的后端工程分层、RAG 链路、Pipeline、检索通道、后处理、模型容错和 MCP 集成思想。

### 模块映射

| Ragent 思路 | RegAgent 对应设计 |
|---|---|
| `framework` 通用能力 | `framework`：统一响应、异常、日志、TraceId、ID 生成 |
| `infra-ai` AI 基础设施 | `infra-ai`：LLM、Embedding、Rerank、模型路由 |
| `bootstrap` 业务逻辑 | `bootstrap`：规则引擎、知识库、RAG、审查流程、审计、评测 |
| `mcp-server` 工具服务 | `mcp-server`：后期封装合规检测、法规检索、风险评分工具 |

### 功能映射

| Ragent 能力 | RegAgent 任务 |
|---|---|
| 文档入库 Pipeline | Task 03：知识库入库 |
| 多路检索 | Task 04：RAG 检索 |
| 后处理流水线 | Task 04：去重、分数融合、Rerank、Citation |
| 模型路由和降级 | Task 10：模型降级 |
| MCP 工具调用 | Task 10：MCP 工具服务 |
| 全链路 Trace | Task 07：审计日志和工具调用轨迹 |

---

## 2. learn-claude-code 对应关系

learn-claude-code 的核心价值是 Agent Harness 思想。RegAgent 不直接复制它的完整教程结构，而是借鉴 Agent Loop、Tool Use、Permission、Context、Trace、MCP 等机制。

| learn-claude-code 章节 | RegAgent 对应设计 |
|---|---|
| `s01_agent_loop` | Task 06：AgentRuntime |
| `s02_tool_use` | Task 06：ToolRegistry、AgentTool |
| `s03_permission` | Task 06：ToolPermissionManager |
| `s08_context_compact` | Task 06：AgentContextManager |
| `s11_error_recovery` | Task 06 / 10：工具失败处理、模型降级 |
| `s19_mcp_plugin` | Task 10：MCP 工具服务 |

---

## 3. 重要说明

RegAgent 不是直接复制 Ragent 或 learn-claude-code 的类名，而是复用它们的工程思想：

```text
Ragent:
  企业级 RAG 工程架构

learn-claude-code:
  Agent Harness 工具调用思想

RegAgent:
  金融营销合规审查业务场景
```

如果 Codex 在实现时发现仓库已有同类接口或命名，应优先复用已有结构，不要强行创建重复抽象。
