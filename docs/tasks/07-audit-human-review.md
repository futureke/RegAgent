# Task 07：审计日志和人工复核

## 目标

让每一次合规审查都可追溯，并支持高风险人工复核。

---

## 要记录的内容

```text
原始输入
命中规则
抽取 claim
检索证据
风险评分
模型名称
Prompt 版本
工具调用轨迹
最终结论
人工复核状态
```

---

## 数据模型

```text
audit_log
tool_call_trace
human_review
```

---

## 人工复核规则

```text
LOW       不强制复核
MEDIUM    建议复核
HIGH      必须复核
UNKNOWN   必须复核
```

---

## API

```http
GET /api/audit/{taskId}
GET /api/audit/{taskId}/tool-traces
GET /api/human-review/pending
POST /api/human-review/{taskId}
```

---

## 验收标准

- 审查任务有审计记录；
- Agent 工具调用有 trace；
- HIGH 和 UNKNOWN 自动进入人工复核；
- 可以查询待复核列表；
- 可以提交人工复核结果。
