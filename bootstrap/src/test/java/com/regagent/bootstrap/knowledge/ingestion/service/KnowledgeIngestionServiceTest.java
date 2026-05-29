package com.regagent.bootstrap.knowledge.ingestion.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.regagent.bootstrap.knowledge.ingestion.model.IngestionStatus;
import com.regagent.bootstrap.knowledge.ingestion.model.IngestionTask;
import com.regagent.bootstrap.knowledge.ingestion.model.SourceType;
import com.regagent.bootstrap.knowledge.ingestion.node.ArticleSplitNode;
import com.regagent.bootstrap.knowledge.ingestion.node.DocumentParseNode;
import com.regagent.bootstrap.knowledge.ingestion.node.MetadataExtractNode;
import com.regagent.bootstrap.knowledge.ingestion.node.TextCleanNode;
import com.regagent.bootstrap.knowledge.ingestion.pipeline.KnowledgeIngestionPipeline;
import com.regagent.bootstrap.knowledge.ingestion.repository.InMemoryKnowledgeRepository;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

class KnowledgeIngestionServiceTest {

    @Test
    void shouldIngestSampleRegulationDocumentWithNodeLogsAndMetadata() {
        KnowledgeIngestionPipeline pipeline = new KnowledgeIngestionPipeline(
                new DocumentParseNode(),
                new TextCleanNode(),
                new ArticleSplitNode(),
                new MetadataExtractNode());
        KnowledgeIngestionService service =
                new KnowledgeIngestionServiceImpl(pipeline, new InMemoryKnowledgeRepository());

        IngestionTask task = service.ingest(
                Path.of("data/knowledge/regulations/sample_financial_marketing_regulation.md"),
                SourceType.REGULATION);

        assertThat(task.getStatus()).isEqualTo(IngestionStatus.SUCCESS);
        assertThat(task.getDocument().getTitle()).isEqualTo("金融营销宣传合规规范样本");
        assertThat(task.getChunks()).isNotEmpty();
        assertThat(task.getChunks())
                .anySatisfy(chunk -> {
                    assertThat(chunk.getArticle()).isEqualTo("第三条");
                    assertThat(chunk.getContent()).contains("保本保息");
                    assertThat(chunk.getRiskType()).isEqualTo("GUARANTEED_RETURN");
                    assertThat(chunk.getMetadata()).containsEntry("sourceType", "REGULATION");
                });
        assertThat(task.getNodeLogs())
                .extracting(log -> log.getNodeName())
                .containsExactly("DocumentParseNode", "TextCleanNode", "ArticleSplitNode", "MetadataExtractNode");
    }
}
