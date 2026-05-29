package com.regagent.bootstrap.knowledge.ingestion.node;

import com.regagent.bootstrap.knowledge.ingestion.model.KnowledgeChunk;
import com.regagent.bootstrap.knowledge.ingestion.model.ParsedDocument;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class ArticleSplitNode implements IngestionNode<ParsedDocument, List<KnowledgeChunk>> {

    private static final int FALLBACK_CHUNK_SIZE = 500;
    private static final Pattern CHAPTER_PATTERN =
            Pattern.compile("^#{1,6}\\s*(第[一二三四五六七八九十百千万0-9]+章\\s*.*|案例[一二三四五六七八九十百千万0-9]+\\s*.*|\\d+\\.\\s*.+)$");
    private static final Pattern ARTICLE_PATTERN =
            Pattern.compile("^(第[一二三四五六七八九十百千万0-9]+条)\\s*(.*)$");

    @Override
    public List<KnowledgeChunk> process(ParsedDocument input) {
        if (input == null) {
            throw new IllegalArgumentException("Parsed document is required.");
        }
        if (!StringUtils.hasText(input.getText())) {
            return List.of();
        }

        List<KnowledgeChunk> articleChunks = splitByArticles(input);
        if (!articleChunks.isEmpty()) {
            return articleChunks;
        }

        List<KnowledgeChunk> headingChunks = splitByHeadings(input);
        if (!headingChunks.isEmpty()) {
            return headingChunks;
        }

        return splitByFixedLength(input);
    }

    private List<KnowledgeChunk> splitByArticles(ParsedDocument document) {
        List<KnowledgeChunk> chunks = new ArrayList<>();
        String chapter = null;
        String article = null;
        StringBuilder content = new StringBuilder();

        for (String line : document.getText().split("\\R")) {
            String trimmed = line.trim();
            if (!StringUtils.hasText(trimmed)) {
                continue;
            }
            String normalizedHeading = stripMarkdownHeading(trimmed);
            Matcher chapterMatcher = CHAPTER_PATTERN.matcher(trimmed);
            Matcher articleMatcher = ARTICLE_PATTERN.matcher(normalizedHeading);

            if (chapterMatcher.matches()) {
                chapter = normalizedHeading;
                continue;
            }
            if (articleMatcher.matches()) {
                if (StringUtils.hasText(article) && StringUtils.hasText(content.toString())) {
                    chunks.add(buildChunk(document, chunks.size(), chapter, article, content.toString()));
                }
                article = articleMatcher.group(1);
                content = new StringBuilder(normalizedHeading);
                continue;
            }

            if (StringUtils.hasText(article)) {
                if (!content.isEmpty()) {
                    content.append('\n');
                }
                content.append(trimmed);
            }
        }

        if (StringUtils.hasText(article) && StringUtils.hasText(content.toString())) {
            chunks.add(buildChunk(document, chunks.size(), chapter, article, content.toString()));
        }
        return chunks;
    }

    private List<KnowledgeChunk> splitByHeadings(ParsedDocument document) {
        List<KnowledgeChunk> chunks = new ArrayList<>();
        String chapter = null;
        StringBuilder content = new StringBuilder();

        for (String line : document.getText().split("\\R")) {
            String trimmed = line.trim();
            if (!StringUtils.hasText(trimmed)) {
                continue;
            }
            Matcher chapterMatcher = CHAPTER_PATTERN.matcher(trimmed);
            if (chapterMatcher.matches()) {
                if (StringUtils.hasText(chapter) && StringUtils.hasText(content.toString())) {
                    chunks.add(buildChunk(document, chunks.size(), chapter, null, content.toString()));
                }
                chapter = stripMarkdownHeading(trimmed);
                content = new StringBuilder(chapter);
                continue;
            }

            if (StringUtils.hasText(chapter)) {
                if (!content.isEmpty()) {
                    content.append('\n');
                }
                content.append(trimmed);
            }
        }

        if (StringUtils.hasText(chapter) && StringUtils.hasText(content.toString())) {
            chunks.add(buildChunk(document, chunks.size(), chapter, null, content.toString()));
        }
        return chunks;
    }

    private List<KnowledgeChunk> splitByFixedLength(ParsedDocument document) {
        List<KnowledgeChunk> chunks = new ArrayList<>();
        String text = document.getText();
        int chunkNo = 0;
        for (int start = 0; start < text.length(); start += FALLBACK_CHUNK_SIZE) {
            int end = Math.min(text.length(), start + FALLBACK_CHUNK_SIZE);
            String content = text.substring(start, end).trim();
            if (StringUtils.hasText(content)) {
                chunks.add(buildChunk(document, chunkNo++, null, null, content));
            }
        }
        return chunks;
    }

    private KnowledgeChunk buildChunk(
            ParsedDocument document,
            int chunkNo,
            String chapter,
            String article,
            String content) {
        KnowledgeChunk chunk = new KnowledgeChunk();
        chunk.setChunkId(document.getDocId() + "_chunk_" + String.format("%03d", chunkNo + 1));
        chunk.setDocId(document.getDocId());
        chunk.setChunkNo(chunkNo + 1);
        chunk.setDocTitle(document.getTitle());
        chunk.setChapter(chapter);
        chunk.setArticle(article);
        chunk.setContent(content.trim());
        chunk.setSourceType(document.getSourceType());
        chunk.setCreatedAt(Instant.now());
        chunk.setUpdatedAt(chunk.getCreatedAt());
        return chunk;
    }

    private String stripMarkdownHeading(String line) {
        return line.replaceFirst("^#{1,6}\\s*", "").trim();
    }
}
