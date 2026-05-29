package com.regagent.bootstrap.knowledge.ingestion.pipeline;

import com.regagent.bootstrap.knowledge.ingestion.model.DocumentParseRequest;
import com.regagent.bootstrap.knowledge.ingestion.model.IngestionNodeLog;
import com.regagent.bootstrap.knowledge.ingestion.model.IngestionStatus;
import com.regagent.bootstrap.knowledge.ingestion.model.IngestionTask;
import com.regagent.bootstrap.knowledge.ingestion.model.KnowledgeChunk;
import com.regagent.bootstrap.knowledge.ingestion.model.KnowledgeDocument;
import com.regagent.bootstrap.knowledge.ingestion.model.MetadataExtractionInput;
import com.regagent.bootstrap.knowledge.ingestion.model.ParsedDocument;
import com.regagent.bootstrap.knowledge.ingestion.model.SourceType;
import com.regagent.bootstrap.knowledge.ingestion.node.ArticleSplitNode;
import com.regagent.bootstrap.knowledge.ingestion.node.DocumentParseNode;
import com.regagent.bootstrap.knowledge.ingestion.node.MetadataExtractNode;
import com.regagent.bootstrap.knowledge.ingestion.node.TextCleanNode;
import java.nio.file.Path;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import org.springframework.stereotype.Component;

@Component
public class KnowledgeIngestionPipeline {

    private final DocumentParseNode documentParseNode;
    private final TextCleanNode textCleanNode;
    private final ArticleSplitNode articleSplitNode;
    private final MetadataExtractNode metadataExtractNode;

    public KnowledgeIngestionPipeline(
            DocumentParseNode documentParseNode,
            TextCleanNode textCleanNode,
            ArticleSplitNode articleSplitNode,
            MetadataExtractNode metadataExtractNode) {
        this.documentParseNode = documentParseNode;
        this.textCleanNode = textCleanNode;
        this.articleSplitNode = articleSplitNode;
        this.metadataExtractNode = metadataExtractNode;
    }

    public IngestionTask execute(Path filePath, SourceType sourceType) {
        IngestionTask task = new IngestionTask();
        task.setTaskId("task_" + UUID.randomUUID());
        task.setStatus(IngestionStatus.RUNNING);
        task.setCreatedAt(Instant.now());
        task.setUpdatedAt(task.getCreatedAt());

        try {
            ParsedDocument parsedDocument = runNode(
                    task,
                    "DocumentParseNode",
                    "file=" + filePath,
                    request -> documentParseNode.process(request),
                    new DocumentParseRequest(filePath, sourceType));

            ParsedDocument cleanedDocument = runNode(
                    task,
                    "TextCleanNode",
                    "docId=" + parsedDocument.getDocId(),
                    textCleanNode::process,
                    parsedDocument);

            KnowledgeDocument knowledgeDocument = toKnowledgeDocument(cleanedDocument);
            task.setDocument(knowledgeDocument);

            List<KnowledgeChunk> chunks = runNode(
                    task,
                    "ArticleSplitNode",
                    "docId=" + cleanedDocument.getDocId(),
                    articleSplitNode::process,
                    cleanedDocument);

            List<KnowledgeChunk> enrichedChunks = runNode(
                    task,
                    "MetadataExtractNode",
                    "chunks=" + chunks.size(),
                    metadataExtractNode::process,
                    new MetadataExtractionInput(cleanedDocument, chunks));

            task.setChunks(enrichedChunks);
            task.setStatus(IngestionStatus.SUCCESS);
            task.setCurrentNode(null);
            knowledgeDocument.setStatus(IngestionStatus.SUCCESS);
        } catch (RuntimeException ex) {
            task.setStatus(IngestionStatus.FAILED);
            task.setErrorMessage(ex.getMessage());
            if (task.getDocument() != null) {
                task.getDocument().setStatus(IngestionStatus.FAILED);
            }
        } finally {
            task.setUpdatedAt(Instant.now());
            if (task.getDocument() != null) {
                task.getDocument().setUpdatedAt(task.getUpdatedAt());
            }
        }
        return task;
    }

    private <I, O> O runNode(
            IngestionTask task,
            String nodeName,
            String inputSummary,
            Function<I, O> processor,
            I input) {
        task.setCurrentNode(nodeName);
        long start = System.currentTimeMillis();
        IngestionNodeLog log = new IngestionNodeLog();
        log.setLogId("log_" + UUID.randomUUID());
        log.setTaskId(task.getTaskId());
        log.setNodeName(nodeName);
        log.setInputSummary(inputSummary);
        log.setCreatedAt(Instant.now());
        try {
            O output = processor.apply(input);
            log.setStatus(IngestionStatus.SUCCESS);
            log.setOutputSummary(summarize(output));
            log.setLatencyMs(System.currentTimeMillis() - start);
            task.getNodeLogs().add(log);
            return output;
        } catch (RuntimeException ex) {
            log.setStatus(IngestionStatus.FAILED);
            log.setErrorMessage(ex.getMessage());
            log.setLatencyMs(System.currentTimeMillis() - start);
            task.getNodeLogs().add(log);
            throw ex;
        }
    }

    private KnowledgeDocument toKnowledgeDocument(ParsedDocument parsedDocument) {
        KnowledgeDocument document = new KnowledgeDocument();
        Instant now = Instant.now();
        document.setDocId(parsedDocument.getDocId());
        document.setTitle(parsedDocument.getTitle());
        document.setSourceType(parsedDocument.getSourceType());
        document.setFilePath(parsedDocument.getFilePath().toString());
        document.setStatus(IngestionStatus.RUNNING);
        document.setMetadata(parsedDocument.getMetadata());
        document.setCreatedAt(now);
        document.setUpdatedAt(now);
        return document;
    }

    private String summarize(Object output) {
        if (output instanceof ParsedDocument document) {
            int length = document.getText() == null ? 0 : document.getText().length();
            return "docId=" + document.getDocId() + ", textLength=" + length;
        }
        if (output instanceof List<?> list) {
            return "items=" + list.size();
        }
        return output == null ? "null" : output.getClass().getSimpleName();
    }
}
