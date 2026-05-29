package com.regagent.bootstrap.knowledge.ingestion.node;

import com.regagent.bootstrap.knowledge.ingestion.model.ParsedDocument;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class TextCleanNode implements IngestionNode<ParsedDocument, ParsedDocument> {

    @Override
    public ParsedDocument process(ParsedDocument input) {
        if (input == null) {
            throw new IllegalArgumentException("Parsed document is required.");
        }

        String text = input.getText() == null ? "" : input.getText();
        text = text.replace("\uFEFF", "").replace("\r\n", "\n").replace('\r', '\n');

        List<String> cleanedLines = new ArrayList<>();
        boolean previousBlank = false;
        for (String line : text.split("\\n")) {
            String cleaned = line.replace('\t', ' ').replaceAll("[ ]{2,}", " ").trim();
            boolean blank = cleaned.isEmpty();
            if (blank && previousBlank) {
                continue;
            }
            cleanedLines.add(cleaned);
            previousBlank = blank;
        }

        input.setText(String.join("\n", cleanedLines).trim());
        input.getMetadata().put("cleaned", "true");
        return input;
    }
}
