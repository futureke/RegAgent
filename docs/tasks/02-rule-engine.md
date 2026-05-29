# Task 02：规则引擎

## 目标

实现第一版规则引擎，用于识别金融营销文案中的高风险表达。

第一版采用：

```text
关键词匹配 + 正则匹配 + 风险类型映射
```

---

## 要实现的内容

### 1. 核心接口

```java
public interface ComplianceRuleMatcher {
    List<RiskHit> match(String text);
}
```

### 2. 模型

实现：

```text
ComplianceRule
RiskHit
```

`RiskHit` 至少包含：

```text
ruleCode
riskType
severity
matchedText
startOffset
endOffset
description
suggestion
```

### 3. Matcher 实现

实现：

```text
KeywordRuleMatcher
RegexRuleMatcher
CompositeRuleMatcher
```

设计原则：

- 不要写成一个大 if-else；
- 每种匹配策略独立实现；
- `CompositeRuleMatcher` 负责聚合多个 matcher 的结果；
- 后续可以扩展 `SemanticRuleMatcher`。

### 4. API

```http
POST /api/rule/match
```

请求：

```json
{
  "text": "本产品稳赚不赔，适合所有投资者。"
}
```

响应：

```json
{
  "hits": [
    {
      "ruleCode": "GUARANTEED_RETURN_001",
      "riskType": "GUARANTEED_RETURN",
      "severity": "HIGH",
      "matchedText": "稳赚不赔",
      "description": "禁止使用保证性收益表达",
      "suggestion": "不得承诺收益，应补充投资风险提示。"
    }
  ]
}
```

---

## 借鉴代码

主要借鉴 Ragent 的策略模式和可插拔组件思想。

对应到 RegAgent：

```text
RuleMatcher
├── KeywordRuleMatcher
├── RegexRuleMatcher
└── CompositeRuleMatcher
```

---

## 不要做

- 不要实现知识库入库；
- 不要实现 RAG；
- 不要实现 Agent；
- 不要实现审计日志；
- 不要实现评测和部署。

---

## 验收标准

- 规则命中结果正确；
- 支持多个规则同时命中；
- 支持关键词和正则两种规则；
- 有单元测试；
- `/api/rule/match` 可以返回结构化命中结果。
