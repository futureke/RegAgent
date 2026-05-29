package com.regagent.bootstrap.knowledge.ingestion.service;

import com.regagent.bootstrap.knowledge.ingestion.model.IngestionTask;
import com.regagent.bootstrap.knowledge.ingestion.model.SourceType;
import com.regagent.bootstrap.knowledge.ingestion.pipeline.KnowledgeIngestionPipeline;
import com.regagent.bootstrap.knowledge.ingestion.repository.InMemoryKnowledgeRepository;
import java.nio.file.Path;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class KnowledgeIngestionServiceImpl implements KnowledgeIngestionService {

    private final KnowledgeIngestionPipeline pipeline;
    private final InMemoryKnowledgeRepository repository;

    public KnowledgeIngestionServiceImpl(KnowledgeIngestionPipeline pipeline, InMemoryKnowledgeRepository repository) {
        this.pipeline = pipeline;
        this.repository = repository;
    }

    @Override
    public IngestionTask ingest(Path filePath, SourceType sourceType) {
        IngestionTask task = pipeline.execute(filePath, sourceType);
        repository.saveTask(task);
        return task;
    }

    @Override
    public Optional<IngestionTask> findTask(String taskId) {
        return repository.findTask(taskId);
    }
}
