package ru.omstu.lab3.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class YamlDataExtractorServiceTest {

    private final YamlDataExtractorService service = new YamlDataExtractorService();

    @Test
    void testSimpleField() throws Exception {
        String yaml =
                """
                user:
                  name: Alex
                """;

        String result = service.extract(yaml, "user/name");

        assertEquals("Alex", result);
    }
}
