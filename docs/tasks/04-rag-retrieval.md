# Task 04：RAG 检索

## 目标

实现 RegAgent 的基础 RAG 检索能力。

输入金融营销文案，返回相关法规、制度、案例和改写模板证据。

---

## 分阶段实现

### 1. 向量检索

```text
query → embedding → vector search → topK chunks
```

### 2. BM25 检索

用于精确匹配：

```text
保本保息
稳赚不赔
适合所有投资者
无风险
保证收益
```

### 3. Hybrid Retrieval

合并：

```text
Vector Search
BM25 Search
Rule Search
Case Search
```

### 4. Rerank

对候选证据重新排序，提高引用准确率。

---

## 要实现的接口

### SearchChannel

```java
public interface SearchChannel {
    List<SearchResult> search(SearchRequest request);
}
```

### SearchResultPostProcessor

```java
public interface SearchResultPostProcessor {
    List<SearchResult> process(SearchRequest request, List<SearchResult> results);
}
```

### HybridRetrievalService

```java
public interface HybridRetrievalService {
    List<Evidence> retrieve(SearchRequest request);
}
```

---

## 要实现的类

```text
VectorSearchChannel
KeywordSearchChannel
RuleSearchChannel
CaseSearchChannel

DeduplicateProcessor
ScoreFusionProcessor
RerankProcessor
CitationBuildProcessor
```

---

## API

```http
POST /api/rag/search
```

请求：

```json
{
  "query": "本产品稳赚不赔，适合所有投资者。",
  "topK": 5
}
```

响应：

```json
{
  "evidenceList": [
    {
      "evidenceId": "ev_001",
      "title": "金融营销宣传合规规范",
      "article": "第十条",
      "content": "不得使用保本保收益、无风险等误导性表述。",
      "riskType": "GUARANTEED_RETURN",
      "score": 0.91
    }
  ]
}
```

---

## 借鉴代码

主要借鉴 Ragent 的多路检索架构：

```text
SearchChannel
PostProcessor
Hybrid Retrieval
Rerank
```

---

## 不要做

- 不要实现完整审查主流程；
- 不要实现 Agent；
- 不要实现审计日志；
- 不要实现评测和部署。

---

## 验收标准

- 支持向量检索；
- 支持关键词检索；
- 支持多路检索结果合并；
- 支持去重；
- 支持分数融合；
- 支持 rerank 或预留 rerank 接口；
- 返回 Evidence 结构；
- 有 RAG 检索单元测试。
