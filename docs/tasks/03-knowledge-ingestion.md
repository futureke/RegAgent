# Task 03：知识库入库

## 目标

实现法规、制度、案例文档的入库 Pipeline。

入库后的数据需要支持后续 RAG 检索。

---

## 入库流程

```text
上传法规 / 制度 / 案例文档
  → DocumentParseNode
  → TextCleanNode
  → ArticleSplitNode
  → MetadataExtractNode
  → EmbeddingNode
  → VectorStoreNode
  → KeywordIndexNode
  → 生成入库日志
```

---

## 要实现的内容

### 1. IngestionNode 接口

```java
public interface IngestionNode<I, O> {
    O process(I input);
}
```

### 2. 节点实现

实现：

```text
DocumentParseNode
TextCleanNode
ArticleSplitNode
MetadataExtractNode
```

预留：

```text
EmbeddingNode
VectorStoreNode
KeywordIndexNode
```

### 3. Chunk 切分

优先按条文结构切分：

```text
法规名称
  → 章节
  → 条款
  → 款项
```

无法识别条文结构时，fallback 到固定长度切分。

### 4. 模型

实现：

```text
KnowledgeDocument
KnowledgeChunk
IngestionTask
IngestionNodeLog
```

### 5. 数据库表

需要支持：

```text
knowledge_document
knowledge_chunk
ingestion_task
ingestion_node_log
```

---

## 借鉴代码

主要借鉴 Ragent 的文档入库 Pipeline：

```text
IngestionNode
Pipeline
Node Log
```

---

## 不要做

- 不要实现完整 RAG 检索；
- 不要实现 Agent；
- 不要实现审计日志；
- 不要实现评测和部署。

---

## 验收标准

- 可以解析样本文档；
- 可以清洗文本；
- 可以按条文切分 chunk；
- chunk 包含 metadata；
- 入库任务有节点日志；
- 有条文切分单元测试。
