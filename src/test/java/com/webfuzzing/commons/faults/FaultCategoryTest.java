package com.webfuzzing.commons.faults;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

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
    public void testAllFaultCategoriesMarkdownDoesNotContain9xx(@TempDir Path tempDir) throws IOException {
        Path markdownPath = tempDir.resolve("faults.md");

        MarkdownFaults.createMarkdown(markdownPath.toString(), Arrays.asList(DefinedFaultCategory.values()));
        String markdown = new String(Files.readAllBytes(markdownPath), StandardCharsets.UTF_8);

        assertFalse(markdown.contains("9xx"));
    }
}