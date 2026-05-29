package com.regagent.bootstrap.knowledge.ingestion.node;

import static org.assertj.core.api.Assertions.assertThat;

import com.regagent.bootstrap.knowledge.ingestion.model.KnowledgeChunk;
import com.regagent.bootstrap.knowledge.ingestion.model.ParsedDocument;
import com.regagent.bootstrap.knowledge.ingestion.model.SourceType;
import java.util.List;
import org.junit.jupiter.api.Test;

class ArticleSplitNodeTest {

    private final ArticleSplitNode articleSplitNode = new ArticleSplitNode();

    @Test
    void shouldSplitByChineseArticleStructure() {
        ParsedDocument document = new ParsedDocument();
        document.setDocId("doc_test");
        document.setTitle("金融营销宣传合规规范样本");
        document.setSourceType(SourceType.REGULATION);
        document.setText("""
                # 金融营销宣传合规规范样本

                ## 第二章 收益与风险表述

                第三条 金融营销材料不得使用“保本保息”“保证收益”等表述。

                第四条 展示历史业绩时，应当提示不代表未来表现。
                """);

        List<KnowledgeChunk> chunks = articleSplitNode.process(document);

        assertThat(chunks).hasSize(2);
        assertThat(chunks.get(0).getChapter()).isEqualTo("第二章 收益与风险表述");
        assertThat(chunks.get(0).getArticle()).isEqualTo("第三条");
        assertThat(chunks.get(0).getContent()).contains("保本保息");
        assertThat(chunks.get(1).getArticle()).isEqualTo("第四条");
    }

    @Test
    void shouldFallbackToHeadingSplitForCaseDocuments() {
        ParsedDocument document = new ParsedDocument();
        document.setDocId("doc_case");
        document.setTitle("金融营销违规案例样本");
        document.setSourceType(SourceType.CASE);
        document.setText("""
                # 金融营销违规案例样本

                ## 案例一：保证收益宣传

                - 风险类型：`GUARANTEED_RETURN`

                ## 案例二：适当性泛化宣传

                - 风险类型：`SUITABILITY_GENERALIZATION`
                """);

        List<KnowledgeChunk> chunks = articleSplitNode.process(document);

        assertThat(chunks).hasSize(2);
        assertThat(chunks.get(0).getChapter()).isEqualTo("案例一：保证收益宣传");
        assertThat(chunks.get(0).getArticle()).isNull();
        assertThat(chunks.get(1).getContent()).contains("SUITABILITY_GENERALIZATION");
    }
}
