# Knowledge Ingestion

This module implements Task 03: knowledge ingestion for RegAgent.

## Scope

The current implementation supports local sample document ingestion for:

- regulation documents;
- internal policy documents;
- case documents.

It parses text files, cleans text, splits content into chunks, extracts basic metadata, and records node-level ingestion logs.

This stage does not implement full RAG retrieval, embedding generation, vector database persistence, Agent tool calling, audit logs, evaluation scripts, or deployment.

## Pipeline

```text
DocumentParseNode
  -> TextCleanNode
  -> ArticleSplitNode
  -> MetadataExtractNode
```

The following nodes are reserved as no-op placeholders for later stages:

```text
EmbeddingNode
VectorStoreNode
KeywordIndexNode
```

## API

```http
POST /api/knowledge/ingestion
```

Example request:

```json
{
  "filePath": "data/knowledge/regulations/sample_financial_marketing_regulation.md",
  "sourceType": "REGULATION"
}
```

The response includes the ingestion task, document metadata, generated chunks, and node logs.

```http
GET /api/knowledge/ingestion/{taskId}
```

Returns a previously ingested task from the in-memory repository.

## Schema

The SQL table definitions for future persistence are in:

```text
bootstrap/src/main/resources/schema-knowledge-ingestion.sql
```

The current implementation uses an in-memory repository only, so running the application does not require a database.
