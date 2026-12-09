package com.webfuzzing.commons.faults;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FaultCategoryTest {

    @Test
    public void testUniqueCodes() {

        int total = DefinedFaultCategory.values().length;
        int unique = Arrays.stream(DefinedFaultCategory.values())
                .map(c -> c.getCode())
                .collect(Collectors.toSet())
                .size();

        assertEquals(total, unique, "Mismatch: " + total + " != " + unique);
    }

    @Test
    public void testHttp2InternalErrorCode() {
        int code = Arrays.stream(DefinedFaultCategory.values())
                .filter(category -> "HTTP_2_INTERNAL_ERROR".equals(category.getId()))
                .mapToInt(DefinedFaultCategory::getCode)
                .findFirst()
                .orElse(-1);

        assertEquals(900, code);
    }

    @Test
    public void testCustomCategoryIsIncludedInMarkdownSummary(@TempDir Path tempDir) throws IOException {
        DefinedFaultCategory category = Arrays.stream(DefinedFaultCategory.values())
                .filter(fault -> "HTTP_2_INTERNAL_ERROR".equals(fault.getId()))
                .findFirst()
                .get();
        Path markdownPath = tempDir.resolve("faults.md");

        MarkdownFaults.createMarkdown(markdownPath.toString(), Collections.singletonList(category));
        String markdown = new String(Files.readAllBytes(markdownPath), StandardCharsets.UTF_8);

        assertTrue(markdown.contains("Total: 1"));
        assertTrue(markdown.contains("_Custom Faults_ (9xx): 1"));
    }
}