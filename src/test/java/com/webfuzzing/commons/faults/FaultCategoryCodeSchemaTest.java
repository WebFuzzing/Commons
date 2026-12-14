package com.webfuzzing.commons.faults;

import tools.jackson.databind.JsonNode;
import tools.jackson.dataformat.yaml.YAMLMapper;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Checks that the codes in {@link DefinedFaultCategory} are consistent with the numeric
 * constraints defined for 'FaultCategoryId.code' in the report JSON Schema.
 */
public class FaultCategoryCodeSchemaTest {

    private static final String SCHEMA_PATH = "src/main/resources/wfc/schemas/report.yaml";

    /**
     * Range reserved for custom codes of the fuzzers. No defined category can use it.
     */
    private static final int CUSTOM_MIN = 900;
    private static final int CUSTOM_MAX = 999;

    private static class Range {
        final int min;
        final int max;

        Range(int min, int max) {
            this.min = min;
            this.max = max;
        }

        boolean contains(int code) {
            return code >= min && code <= max;
        }

        boolean isCustom() {
            return min == CUSTOM_MIN && max == CUSTOM_MAX;
        }

        @Override
        public String toString() {
            return "[" + min + "," + max + "]";
        }
    }

    private static List<Range> readCodeRanges() throws IOException {
        YAMLMapper mapper = new YAMLMapper();
        JsonNode schema = mapper.readTree(new File(SCHEMA_PATH));

        JsonNode anyOf = schema.path("$defs").path("FaultCategoryId")
                .path("properties").path("code").path("anyOf");
        assertTrue(anyOf.isArray() && anyOf.size() > 0,
                "No 'anyOf' constraints found for FaultCategoryId.code in " + SCHEMA_PATH);

        List<Range> ranges = new ArrayList<>();
        for (JsonNode node : anyOf) {
            assertEquals("integer", node.path("type").asString(), "Unexpected type in: " + node);
            assertTrue(node.has("minimum") && node.has("maximum"), "Missing minimum/maximum in: " + node);
            int min = node.get("minimum").asInt();
            int max = node.get("maximum").asInt();
            assertTrue(min <= max, "Invalid range in schema: " + node);
            ranges.add(new Range(min, max));
        }
        return ranges;
    }

    @Test
    public void testSchemaHasCustomRange() throws IOException {
        List<Range> ranges = readCodeRanges();
        assertTrue(ranges.stream().anyMatch(Range::isCustom),
                "Schema should define the custom range [" + CUSTOM_MIN + "," + CUSTOM_MAX + "]. Found: " + ranges);
    }

    @Test
    public void testSchemaRangesDoNotOverlap() throws IOException {
        List<Range> ranges = readCodeRanges();
        for (int i = 0; i < ranges.size(); i++) {
            for (int j = i + 1; j < ranges.size(); j++) {
                Range a = ranges.get(i);
                Range b = ranges.get(j);
                assertTrue(a.max < b.min || b.max < a.min, "Overlapping ranges in schema: " + a + " and " + b);
            }
        }
    }

    @Test
    public void testDefinedCodesAreValid() throws IOException {
        List<Range> ranges = readCodeRanges();

        List<String> errors = new ArrayList<>();
        for (DefinedFaultCategory category : DefinedFaultCategory.values()) {
            int code = category.getCode();
            Range range = ranges.stream().filter(r -> r.contains(code)).findFirst().orElse(null);
            if (range == null) {
                errors.add(category.name() + " has code " + code + " which is not valid in schema ranges " + ranges);
            } else if (range.isCustom()) {
                errors.add(category.name() + " has code " + code + " in the reserved custom range " + range);
            }
        }

        assertTrue(errors.isEmpty(), String.join("\n", errors));
    }

    @Test
    public void testSchemaRangesAreComplete() throws IOException {
        List<Range> ranges = readCodeRanges();

        Map<Integer, DefinedFaultCategory> byCode = Arrays.stream(DefinedFaultCategory.values())
                .collect(Collectors.toMap(DefinedFaultCategory::getCode, Function.identity()));

        List<String> errors = new ArrayList<>();
        for (Range range : ranges) {
            if (range.isCustom()) {
                continue;
            }
            for (int code = range.min; code <= range.max; code++) {
                if (!byCode.containsKey(code)) {
                    errors.add("Code " + code + " in schema range " + range + " has no entry in DefinedFaultCategory");
                }
            }
        }

        assertTrue(errors.isEmpty(), String.join("\n", errors));
    }
}
