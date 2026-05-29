# RegAgent Scenario And Sample Data

RegAgent v1 only focuses on financial marketing copy compliance review.

In this stage, the repository contains scenario definitions and sample data only. It does not implement rule engine logic, RAG retrieval, Agent tool calling, audit logging, evaluation scripts, Docker deployment, investment advice, stock recommendations, or financial product recommendations.

## Risk Type Enum

| Code | Meaning |
|---|---|
| `GUARANTEED_RETURN` | Guaranteed principal, guaranteed interest, guaranteed return, or similar absolute return promise. |
| `WEAKEN_RISK_DISCLOSURE` | Wording that weakens or downplays investment risk. |
| `SUITABILITY_GENERALIZATION` | Generalized suitability claims such as saying a product is suitable for everyone. |
| `EXAGGERATED_MARKETING` | Exaggerated, absolute, or unverifiable promotional claims. |
| `INDUCEMENT` | Urgency, scarcity, gifts, fee waivers, or similar inducement-oriented wording. |
| `INSIDER_HINT` | Hints about inside information, private channels, or privileged certainty. |
| `MISSING_RISK_DISCLOSURE` | Marketing copy that discusses returns or benefits while omitting necessary risk disclosure. |

## Files

- `data/rules/compliance_rules.json`: initial compliance rule samples for later rule engine implementation.
- `data/eval/sample_review_cases.jsonl`: initial marketing copy review cases for later manual or automated checks.
- `data/knowledge/regulations/`: sample regulation-style source documents for later knowledge ingestion.
- `data/knowledge/internal-policies/`: sample internal policy source documents for later knowledge ingestion.
- `data/knowledge/cases/`: sample historical case source documents for later knowledge ingestion.

All sample documents are placeholders for development and testing. They are not legal opinions, investment advice, or final compliance approval material.
