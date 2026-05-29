package com.regagent.bootstrap.knowledge.ingestion.api;

import com.regagent.bootstrap.knowledge.ingestion.model.SourceType;
import jakarta.validation.constraints.NotBlank;

public class IngestionRequest {

    @NotBlank
    private String filePath;

    private SourceType sourceType = SourceType.UNKNOWN;

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public SourceType getSourceType() {
        return sourceType;
    }

    public void setSourceType(SourceType sourceType) {
        this.sourceType = sourceType == null ? SourceType.UNKNOWN : sourceType;
    }
}
