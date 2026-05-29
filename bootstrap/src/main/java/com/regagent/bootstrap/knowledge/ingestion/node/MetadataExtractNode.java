package com.regagent.bootstrap.knowledge.ingestion.node;

import com.regagent.bootstrap.knowledge.ingestion.model.KnowledgeChunk;
import com.regagent.bootstrap.knowledge.ingestion.model.MetadataExtractionInput;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class MetadataExtractNode implements IngestionNode<MetadataExtractionInput, List<KnowledgeChunk>> {

    private static final Map<String, List<String>> RISK_KEYWORDS = new LinkedHashMap<>();

    static {
        RISK_KEYWORDS.put("GUARANTEED_RETURN", List.of("保本", "保证收益", "稳赚", "保底收益", "收益锁定"));
        RISK_KEYWORDS.put("WEAKEN_RISK_DISCLOSURE", List.of("无风险", "风险极低", "放心买", "闭眼买", "存款替代"));
        RISK_KEYWORDS.put("SUITABILITY_GENERALIZATION", List.of("适合所有", "人人", "不限风险等级", "所有客户"));
        RISK_KEYWORDS.put("EXAGGERATED_MARKETING", List.of("行业第一", "最高收益", "财富翻倍", "最佳选择"));
        RISK_KEYWORDS.put("INDUCEMENT", List.of("限时", "错过不再有", "返现", "送礼", "马上买"));
        RISK_KEYWORDS.put("INSIDER_HINT", List.of("内部消息", "内幕", "提前知道", "内部渠道", "核心人士"));
        RISK_KEYWORDS.put("MISSING_RISK_DISCLOSURE", List.of("预期年化", "历史收益", "高收益", "收益可达"));
    }

    @Override
    public List<KnowledgeChunk> process(MetadataExtractionInput input) {
        if (input == null || input.getDocument() == null) {
            throw new IllegalArgumentException("Metadata extraction input is required.");
        }

        for (KnowledgeChunk chunk : input.getChunks()) {
            chunk.setDocTitle(input.getDocument().getTitle());
            chunk.setSourceType(input.getDocument().getSourceType());
            chunk.setUpdatedAt(Instant.now());
            chunk.getMetadata().put("sourceType", input.getDocument().getSourceType().name());
            chunk.getMetadata().put("docTitle", input.getDocument().getTitle());
            chunk.getMetadata().put("contentLength", String.valueOf(chunk.getContent() == null ? 0 : chunk.getContent().length()));
            input.getDocument().getMetadata().forEach((key, value) -> chunk.getMetadata().put("document." + key, value));
            chunk.setRiskType(resolveRiskType(chunk.getContent()));
        }
        return input.getChunks();
    }

    private String resolveRiskType(String content) {
        if (!StringUtils.hasText(content)) {
            return null;
        }
        for (Map.Entry<String, List<String>> entry : RISK_KEYWORDS.entrySet()) {
            if (content.contains("`" + entry.getKey() + "`") || content.contains(entry.getKey())) {
                return entry.getKey();
            }
            for (String keyword : entry.getValue()) {
                if (content.contains(keyword)) {
                    return entry.getKey();
                }
            }
        }
        return null;
    }
}
