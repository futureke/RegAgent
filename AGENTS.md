# AGENTS.md

## Project

RegAgent is a financial marketing compliance review agent.

The first version focuses only on **financial marketing copy compliance review**.

Do not expand to contract review, investment advice, customer service workflow, stock analysis, portfolio recommendation, or complex multi-agent collaboration unless explicitly requested.

---

## Development Order

Implement the project in this order:

1. Scenario and sample data
2. Rule engine
3. Knowledge ingestion
4. RAG retrieval
5. Review workflow
6. Agent tool calling
7. Audit log and human review
8. Evaluation
9. Deployment and benchmark
10. Advanced features

Always complete the current step before starting the next step.

---

## Current Priority

The current priority is steps 1 to 4:

1. Define risk types and sample data
2. Implement rule engine
3. Implement knowledge ingestion pipeline
4. Implement RAG retrieval

Do not implement Agent tool calling, audit logs, MCP, deployment, or evaluation unless the current task explicitly asks for them.

---

## Repository Layout

This project is designed to follow the **Ragent-style root module layout**.

Prefer this structure:

```text
regagent/
├── framework/
├── infra-ai/
├── bootstrap/
├── mcp-server/
├── frontend/
├── docs/
│   └── tasks/
├── resources/
├── scripts/
├── pom.xml
├── README.md
└── AGENTS.md
```

If the repository already has an existing structure, inspect it first and follow the existing conventions.

Do **not** create a nested `backend/` directory if the repository is based on Ragent, because Ragent uses root-level Maven modules such as `bootstrap`, `framework`, `infra-ai`, and `mcp-server`.

---

## Module Responsibilities

```text
framework:
  Common utilities, exception handling, response wrapper, logging, trace id, id generator.

infra-ai:
  LLM client, embedding client, rerank client, model provider abstraction, model router.

bootstrap:
  Business modules such as rule engine, knowledge ingestion, RAG retrieval, review workflow, audit, evaluation.

mcp-server:
  MCP tools and external capability adapters. Only use this in later phases.

frontend:
  React management UI, if frontend implementation is requested.

resources:
  Sample rules, evaluation data, knowledge documents, SQL scripts, and static resources.

scripts:
  Import scripts, benchmark scripts, evaluation scripts.
```

---

## Recommended Business Packages

Follow the existing Java package style in the repository.

If starting from scratch, use package names similar to:

```text
com.regagent.bootstrap.compliance
com.regagent.bootstrap.knowledge
com.regagent.bootstrap.rag
com.regagent.bootstrap.review
com.regagent.bootstrap.agent
com.regagent.bootstrap.audit
com.regagent.bootstrap.evaluation
com.regagent.infra.ai
com.regagent.framework
```

Do not use hyphens in Java package names.

---

## Coding Rules

- Do not put all logic into one large service class.
- Prefer interfaces and pluggable implementations.
- Add unit tests for core logic.
- Keep APIs simple and testable.
- Do not implement future phases unless requested.
- Do not invent fake benchmark numbers.
- Do not add investment advice features.
- Do not output absolute statements such as "this material is definitely compliant".
- High-risk or unknown-risk content should require human review.
- Keep generated code consistent with the existing project style.
- Avoid large unrelated refactors.
- Update documentation when adding a major module.

---

## Safety and Compliance Rules

RegAgent is a compliance review assistant, not a legal advisor or investment advisor.

The system must not:

1. Provide personalized investment advice.
2. Recommend buying or selling any financial product.
3. Promise returns or imply guaranteed returns.
4. Approve financial marketing material without human review.
5. Skip audit logging for high-risk review tasks.
6. Fabricate regulation names, article numbers, or citations.
7. Delete audit logs or tool traces.

When evidence is insufficient, return `UNKNOWN` or require human review.

---

## Reference Docs

Read these files before implementation:

- `README.md`
- `docs/RegAgent_Project_Plan_Full.md`
- The specific task file under `docs/tasks/`

If a specific task file is provided, follow that task file first.

---

## Acceptance Criteria

For every task:

- Code compiles.
- Tests pass.
- API behavior matches the task description.
- No unrelated modules are changed.
- Future phases are not implemented accidentally.
- README or docs are updated when necessary.
- The final response summarizes changed files and test results.

---

## Task Execution Style

When implementing a task:

1. Read `AGENTS.md`.
2. Read the target task file.
3. Inspect the existing project structure.
4. Implement only the requested scope.
5. Add or update tests.
6. Run tests.
7. Summarize changes and remaining TODOs.

If the repository has no existing structure yet, create the minimal structure required by the current task only.
