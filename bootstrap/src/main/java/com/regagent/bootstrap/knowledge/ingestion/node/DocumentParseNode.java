package com.regagent.bootstrap.knowledge.ingestion.node;

import com.regagent.bootstrap.knowledge.ingestion.model.DocumentParseRequest;
import com.regagent.bootstrap.knowledge.ingestion.model.ParsedDocument;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class DocumentParseNode implements IngestionNode<DocumentParseRequest, ParsedDocument> {

    @Override
    public ParsedDocument process(DocumentParseRequest input) {
        if (input == null || input.getFilePath() == null) {
            throw new IllegalArgumentException("Document file path is required.");
        }

        Path filePath = resolveFilePath(input.getFilePath());
        if (!Files.isRegularFile(filePath)) {
            throw new IllegalArgumentException("Document file does not exist: " + filePath);
        }

        try {
            String text = Files.readString(filePath, StandardCharsets.UTF_8);
            ParsedDocument document = new ParsedDocument();
            document.setDocId(buildDocId(filePath));
            document.setFilePath(filePath.toAbsolutePath().normalize());
            document.setSourceType(input.getSourceType());
            document.setText(text);
            document.setTitle(resolveTitle(filePath, text));
            document.getMetadata().put("fileName", filePath.getFileName().toString());
            document.getMetadata().put("fileExtension", resolveExtension(filePath));
            document.getMetadata().put("fileSizeBytes", String.valueOf(Files.size(filePath)));
            return document;
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to parse document: " + filePath, ex);
        }
    }

    private Path resolveFilePath(Path filePath) {
        if (Files.isRegularFile(filePath)) {
            return filePath;
        }
        Path parentCandidate = Path.of("..").resolve(filePath).normalize();
        if (Files.isRegularFile(parentCandidate)) {
            return parentCandidate;
        }
        return filePath;
    }

    private String resolveTitle(Path filePath, String text) {
        if (StringUtils.hasText(text)) {
            for (String line : text.split("\\R")) {
                String trimmed = line.trim();
                if (trimmed.startsWith("# ")) {
                    return trimmed.substring(2).trim();
                }
            }
        }
        String fileName = filePath.getFileName().toString();
        int dotIndex = fileName.lastIndexOf('.');
        return dotIndex > 0 ? fileName.substring(0, dotIndex) : fileName;
    }

    private String resolveExtension(Path filePath) {
        String fileName = filePath.getFileName().toString();
        int dotIndex = fileName.lastIndexOf('.');
        return dotIndex >= 0 ? fileName.substring(dotIndex + 1).toLowerCase() : "";
    }

    private String buildDocId(Path filePath) {
        String normalized = filePath.toAbsolutePath().normalize().toString();
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(normalized.getBytes(StandardCharsets.UTF_8));
            return "doc_" + HexFormat.of().formatHex(hash).substring(0, 16);
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException("SHA-256 is not available.", ex);
        }
    }
}
