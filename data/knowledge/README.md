# Knowledge Data Sources

The original files under `data/knowledge/regulations/`, `data/knowledge/internal-policies/`, and `data/knowledge/cases/` are synthetic development samples created in Task 01.

Real public sources should be stored separately with explicit provenance:

- `data/knowledge/regulations/public-official/`: official public regulations and regulatory rules.
- `data/knowledge/self-regulatory/public-official/`: official public self-regulatory association rules.
- `data/knowledge/source-manifest/official_sources.json`: source metadata, collection date, official URL, and scope notes.

Each real-source document should include:

- issuing organization;
- document title;
- source URL;
- publication or effective date if available;
- collection date;
- whether the file is a full text or an excerpt;
- article-level text or structured notes for future RAG citation.

Do not mix synthetic internal policy samples with real regulatory materials. Synthetic samples are useful for local tests, while public official sources are intended for RAG knowledge grounding.
