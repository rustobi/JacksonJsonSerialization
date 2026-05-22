import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestJacksonSerialization {

    static com.fasterxml.jackson.databind.JsonNode jsonNodeJackson2;
    static tools.jackson.databind.JsonNode jsonNodeJackson3;

    @BeforeAll
    static void init() throws Exception {
        var mapper2 = new com.fasterxml.jackson.databind.ObjectMapper();
        var mapper3 = new tools.jackson.databind.ObjectMapper();

        TestDeserializationClass value = new TestDeserializationClass(
                "one",
                "two",
                "three",
                "four"
        );

        jsonNodeJackson2 = mapper2.readTree(mapper2.writeValueAsString(value));
        jsonNodeJackson3 = mapper3.readTree(mapper3.writeValueAsString(value));
    }

    @Test
    public void testJackson2Serialization() {
        var actualKeys = jsonNodeJackson2.properties().stream()
                .map(Map.Entry::getKey)
                .toList();
        assertAll(
                () -> assertContains(actualKeys, "edeskStatus"),
                () -> assertContains(actualKeys, "testParameter1"),
                () -> assertContains(actualKeys, "testParameter2"),
                () -> assertContains(actualKeys, "testParameter3")
        );
    }

    @Test
    public void testJackson3Serialization() {
        List<String> actualKeys = jsonNodeJackson3.properties().stream()
                .map(Map.Entry::getKey)
                .toList();
        assertAll(
                () -> assertContains(actualKeys, "edeskStatus"),
                () -> assertContains(actualKeys, "testParameter1"),
                () -> assertContains(actualKeys, "testParameter2"),
                () -> assertContains(actualKeys, "testParameter3")
        );
    }

    private void assertContains(List<String> keys, String key) {
        assertTrue(keys.contains(key), key + " not found in " + keys);
    }
}