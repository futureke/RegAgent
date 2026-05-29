package com.regagent.bootstrap.knowledge.ingestion.repository;

import com.regagent.bootstrap.knowledge.ingestion.model.IngestionTask;
import com.regagent.bootstrap.knowledge.ingestion.model.KnowledgeChunk;
import com.regagent.bootstrap.knowledge.ingestion.model.KnowledgeDocument;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.springframework.stereotype.Component;

@Component
public class InMemoryKnowledgeRepository {

    private final ConcurrentMap<String, KnowledgeDocument> documents = new ConcurrentHashMap<>();
    private final ConcurrentMap<String, KnowledgeChunk> chunks = new ConcurrentHashMap<>();
    private final ConcurrentMap<String, IngestionTask> tasks = new ConcurrentHashMap<>();

    public void saveTask(IngestionTask task) {
        tasks.put(task.getTaskId(), task);
        if (task.getDocument() != null) {
            documents.put(task.getDocument().getDocId(), task.getDocument());
        }
        for (KnowledgeChunk chunk : task.getChunks()) {
            chunks.put(chunk.getChunkId(), chunk);
        }
    }

    public Optional<IngestionTask> findTask(String taskId) {
        return Optional.ofNullable(tasks.get(taskId));
    }

    public List<KnowledgeDocument> listDocuments() {
        return new ArrayList<>(documents.values());
    }

    public List<KnowledgeChunk> listChunks() {
        return new ArrayList<>(chunks.values());
    }
}
