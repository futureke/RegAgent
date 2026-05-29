package com.regagent.bootstrap.knowledge.ingestion.node;

public interface IngestionNode<I, O> {

    O process(I input);
}
