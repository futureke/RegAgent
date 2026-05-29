package com.regagent.bootstrap.knowledge.ingestion.model;

import java.nio.file.Path;

public class DocumentParseRequest {

    private Path filePath;
    private SourceType sourceType;

    public DocumentParseRequest(Path filePath, SourceType sourceType) {
        this.filePath = filePath;
        this.sourceType = sourceType == null ? SourceType.UNKNOWN : sourceType;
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
}
