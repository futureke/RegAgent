CREATE TABLE knowledge_document (
    id BIGINT PRIMARY KEY,
    doc_id VARCHAR(128) NOT NULL UNIQUE,
    title VARCHAR(255) NOT NULL,
    source_type VARCHAR(64) NOT NULL,
    file_path VARCHAR(512),
    status VARCHAR(32) NOT NULL,
    metadata TEXT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE knowledge_chunk (
    id BIGINT PRIMARY KEY,
    chunk_id VARCHAR(128) NOT NULL UNIQUE,
    doc_id VARCHAR(128) NOT NULL,
    chunk_no INT NOT NULL,
    doc_title VARCHAR(255),
    chapter VARCHAR(255),
    article VARCHAR(255),
    content TEXT NOT NULL,
    risk_type VARCHAR(128),
    source_type VARCHAR(64),
    metadata TEXT,
    vector_id VARCHAR(128),
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE ingestion_task (
    id BIGINT PRIMARY KEY,
    task_id VARCHAR(128) NOT NULL UNIQUE,
    doc_id VARCHAR(128),
    status VARCHAR(32) NOT NULL,
    current_node VARCHAR(128),
    error_message TEXT,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

CREATE TABLE ingestion_node_log (
    id BIGINT PRIMARY KEY,
    log_id VARCHAR(128) NOT NULL UNIQUE,
    task_id VARCHAR(128) NOT NULL,
    node_name VARCHAR(128) NOT NULL,
    status VARCHAR(32) NOT NULL,
    input_summary TEXT,
    output_summary TEXT,
    error_message TEXT,
    latency_ms BIGINT,
    created_at TIMESTAMP
);
