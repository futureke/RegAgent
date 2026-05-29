package com.regagent.bootstrap.knowledge.ingestion.service;

import com.regagent.bootstrap.knowledge.ingestion.model.IngestionTask;
import com.regagent.bootstrap.knowledge.ingestion.model.SourceType;
import java.nio.file.Path;
import java.util.Optional;

public interface KnowledgeIngestionService {

    IngestionTask ingest(Path filePath, SourceType sourceType);

    Optional<IngestionTask> findTask(String taskId);
}
