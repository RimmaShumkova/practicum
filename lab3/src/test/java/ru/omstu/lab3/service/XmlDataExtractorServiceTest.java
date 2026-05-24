package ru.omstu.lab3.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class XmlDataExtractorServiceTest {

    private final XmlDataExtractorService service = new XmlDataExtractorService();

    @Test
    void testSimpleField() throws Exception {
        String xml = "<user><name>Alex</name></user>";

        String result = service.extract(xml, "user/name");

        assertEquals("Alex", result);
    }
}
