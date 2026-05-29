# Task 08：评测集和实验对比

## 目标

构建评测体系，量化 RegAgent 的效果。

---

## 评测集

建议 300～500 条样本，至少先实现 100 条初版样本。

类型：

```text
合规文案
明显违规文案
隐性违规文案
多风险文案
灰区文案
Prompt Injection 样本
```

---

## 指标

```text
Risk Precision
Risk Recall
Risk F1
High Risk Recall
False Positive Rate
Citation Accuracy
Evidence Recall
Hallucination Rate
Rewrite Quality
P95 Latency
Tool Call Success Rate
```

---

## 实验方案

```text
LLM Only
Naive RAG
Hybrid RAG + Rerank
Rule Engine + RAG + Agent
```

---

## 要实现的文件

```text
ai-service/app/eval/dataset/eval_cases.jsonl
ai-service/app/eval/run_eval.py
ai-service/app/eval/metrics.py
ai-service/app/eval/report.py
docs/evaluation_report.md
```

---

## 注意

不要编造实验结果。  
没有真实运行结果时，报告中写“待运行”。

---

## 验收标准

- 有 eval 数据格式；
- 有初版评测集；
- 有评测脚本；
- 能输出 evaluation_report.md；
- README 中可以引用真实结果或标记待运行。
