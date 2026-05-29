package com.regagent.bootstrap.knowledge.ingestion.model;

import java.util.ArrayList;
import java.util.List;

public class MetadataExtractionInput {

    private ParsedDocument document;
    private List<KnowledgeChunk> chunks = new ArrayList<>();

    public MetadataExtractionInput(ParsedDocument document, List<KnowledgeChunk> chunks) {
        this.document = document;
        this.chunks = chunks == null ? new ArrayList<>() : chunks;
    }

    public ParsedDocument getDocument() {
        return document;
    }

    public void setDocument(ParsedDocument document) {
        this.document = document;
    }

    public List<KnowledgeChunk> getChunks() {
        return chunks;
    }

    public void setChunks(List<KnowledgeChunk> chunks) {
        this.chunks = chunks == null ? new ArrayList<>() : chunks;
    }
}
