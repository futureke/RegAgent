# Task 01：场景和样例数据

## 目标

完成 RegAgent 第一阶段的业务范围定义和基础样例数据准备。

第一版只做：

> 金融营销文案合规审查

不要扩展到合同审查、投顾问答、客服全流程、股票推荐或多 Agent 协作。

---

## 要实现的内容

### 1. 风险类型枚举

定义以下风险类型：

| Code | 含义 |
|---|---|
| `GUARANTEED_RETURN` | 保本保收益 |
| `WEAKEN_RISK_DISCLOSURE` | 弱化风险提示 |
| `SUITABILITY_GENERALIZATION` | 适当性泛化 |
| `EXAGGERATED_MARKETING` | 夸大宣传 |
| `INDUCEMENT` | 诱导性表达 |
| `INSIDER_HINT` | 内幕暗示 |
| `MISSING_RISK_DISCLOSURE` | 风险提示缺失 |

### 2. 初始规则样本

准备 30～50 条规则样本。

样例：

```json
{
  "ruleCode": "GUARANTEED_RETURN_001",
  "riskType": "GUARANTEED_RETURN",
  "severity": "HIGH",
  "patterns": ["稳赚不赔", "保本保息", "保证收益", "无风险"],
  "description": "禁止使用保证性收益表达",
  "suggestion": "不得承诺收益，应补充投资风险提示。"
}
```

### 3. 初始测试文案

准备 100 条测试文案，覆盖：

- 合规文案；
- 明显违规文案；
- 隐性违规文案；
- 多风险文案；
- 灰区文案；
- Prompt Injection 样本。

### 4. 知识库样本文档目录

准备目录：

```text
data/
├── rules/
├── eval/
└── knowledge/
    ├── regulations/
    ├── internal-policies/
    └── cases/
```

---

## 推荐文件

```text
data/rules/compliance_rules.json
data/eval/sample_review_cases.jsonl
data/knowledge/regulations/sample_regulation.md
data/knowledge/internal-policies/sample_policy.md
data/knowledge/cases/sample_cases.jsonl
```

---

## 不要做

- 不要实现规则引擎逻辑；
- 不要实现 RAG；
- 不要实现 Agent；
- 不要实现审计日志；
- 不要实现部署；
- 不要加入投资建议功能。

---

## 验收标准

- 风险类型清晰；
- 样例规则可以被后续规则引擎读取；
- 测试文案覆盖主要风险类型；
- 样本文档目录结构清晰；
- README 或 docs 中说明当前项目只聚焦金融营销文案合规审查。
