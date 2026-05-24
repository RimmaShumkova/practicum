package ru.omstu.lab3.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JsonDataExtractorServiceTest {

    private final JsonDataExtractorService service = new JsonDataExtractorService();

    @Test
    void testSimpleField() throws Exception {
        String json = "{ \"user\": { \"name\": \"Alex\" } }";

        String result = service.extract(json, "user/name");

        assertEquals("Alex", result);
    }
}
