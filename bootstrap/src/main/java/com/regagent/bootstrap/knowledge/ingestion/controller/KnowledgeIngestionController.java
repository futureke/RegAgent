package com.regagent.bootstrap.knowledge.ingestion.controller;

import com.regagent.bootstrap.knowledge.ingestion.api.IngestionRequest;
import com.regagent.bootstrap.knowledge.ingestion.model.IngestionTask;
import com.regagent.bootstrap.knowledge.ingestion.service.KnowledgeIngestionService;
import jakarta.validation.Valid;
import java.nio.file.Path;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/knowledge/ingestion")
public class KnowledgeIngestionController {

    private final KnowledgeIngestionService ingestionService;

    public KnowledgeIngestionController(KnowledgeIngestionService ingestionService) {
        this.ingestionService = ingestionService;
    }

    @PostMapping
    public IngestionTask ingest(@Valid @RequestBody IngestionRequest request) {
        return ingestionService.ingest(Path.of(request.getFilePath()), request.getSourceType());
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<IngestionTask> getTask(@PathVariable String taskId) {
        return ingestionService.findTask(taskId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
