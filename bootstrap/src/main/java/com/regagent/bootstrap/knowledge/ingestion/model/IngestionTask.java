package com.regagent.bootstrap.knowledge.ingestion.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class IngestionTask {

    private String taskId;
    private KnowledgeDocument document;
    private IngestionStatus status;
    private String currentNode;
    private String errorMessage;
    private List<KnowledgeChunk> chunks = new ArrayList<>();
    private List<IngestionNodeLog> nodeLogs = new ArrayList<>();
    private Instant createdAt;
    private Instant updatedAt;

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public KnowledgeDocument getDocument() {
        return document;
    }

    public void setDocument(KnowledgeDocument document) {
        this.document = document;
    }

    public IngestionStatus getStatus() {
        return status;
    }

    public void setStatus(IngestionStatus status) {
        this.status = status;
    }

    public String getCurrentNode() {
        return currentNode;
    }

    public void setCurrentNode(String currentNode) {
        this.currentNode = currentNode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public List<KnowledgeChunk> getChunks() {
        return chunks;
    }

    public void setChunks(List<KnowledgeChunk> chunks) {
        this.chunks = chunks == null ? new ArrayList<>() : chunks;
    }

    public List<IngestionNodeLog> getNodeLogs() {
        return nodeLogs;
    }

    public void setNodeLogs(List<IngestionNodeLog> nodeLogs) {
        this.nodeLogs = nodeLogs == null ? new ArrayList<>() : nodeLogs;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
