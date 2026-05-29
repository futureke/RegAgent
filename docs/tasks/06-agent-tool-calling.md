# Task 06：Agent 工具调用

## 目标

将稳定的模块封装成 tools，让 Agent 调用规则检测、法规检索、风险评分和合规改写能力。

---

## 工具列表

```text
match_risk_rules
extract_claims
retrieve_regulations
score_risk
rewrite_compliant_text
generate_review_report
submit_human_review
```

---

## 要实现的模块

```text
AgentRuntime
AgentTool
ToolRegistry
ToolPermissionManager
AgentContextManager
ToolCallTraceRecorder
```

---

## 借鉴代码

主要借鉴 learn-claude-code：

```text
s01_agent_loop
s02_tool_use
tool registry
permission governance
context management
```

---

## 不要做

- 不要实现复杂多 Agent；
- 不要实现 MCP；
- 不要让 Agent 直接审批通过高风险材料；
- 不要让 Agent 给投资建议。

---

## 验收标准

- 工具可以注册；
- Agent 可以调用工具；
- 工具调用结果可以进入上下文；
- 工具调用失败有处理；
- 有工具调用 trace；
- 有测试。
