package com.regagent.bootstrap.knowledge.ingestion.model;

import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class ParsedDocument {

    private String docId;
    private String title;
    private String text;
    private Path filePath;
    private SourceType sourceType = SourceType.UNKNOWN;
    private Map<String, String> metadata = new LinkedHashMap<>();

    public String getDocId() {
        return docId;
    }

    public void setDocId(String docId) {
        this.docId = docId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Path getFilePath() {
        return filePath;
    }

    public void setFilePath(Path filePath) {
        this.filePath = filePath;
    }

    public SourceType getSourceType() {
        return sourceType;
    }

    public void setSourceType(SourceType sourceType) {
        this.sourceType = sourceType == null ? SourceType.UNKNOWN : sourceType;
    }

    public Map<String, String> getMetadata() {
        return metadata;
    }

    public void setMetadata(Map<String, String> metadata) {
        this.metadata = metadata == null ? new LinkedHashMap<>() : metadata;
    }
}
