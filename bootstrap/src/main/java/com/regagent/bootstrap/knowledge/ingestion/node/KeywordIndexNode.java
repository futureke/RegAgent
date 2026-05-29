package com.regagent.bootstrap.knowledge.ingestion.node;

import com.regagent.bootstrap.knowledge.ingestion.model.KnowledgeChunk;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class KeywordIndexNode implements IngestionNode<List<KnowledgeChunk>, List<KnowledgeChunk>> {

    @Override
    public List<KnowledgeChunk> process(List<KnowledgeChunk> input) {
        return input;
    }
}
