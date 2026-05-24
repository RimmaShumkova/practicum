package ru.omstu.lab3;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.omstu.lab3.service.DataProcessingService;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class DataProcessingServiceTest {

    @Autowired
    private DataProcessingService service;

    @Test // проверяется обработка данных через сервис, включая выбор нужного парсера
    public void testJsonProcessing() throws Exception {
        String json = "{ \"user\": { \"name\": \"Alex\" } }";
        String result = service.process("json", json, "user/name");
        assertEquals("Alex", result);
    }

    @Test
    public void testXmlProcessing() throws Exception {
        String xml = "<user><name>Alex</name></user>";
        String result = service.process("xml", xml, "user/name");
        assertEquals("Alex", result);
    }

    @Test
    public void testYamlProcessing() throws Exception {
        String yaml = "user:\n  name: Alex";
        String result = service.process("yaml", yaml, "user/name");
        assertEquals("Alex", result);
    }

    @Test
    public void testCache() throws Exception {

        String json = "{ \"user\": { \"name\": \"Alex\" } }";

        String first = service.process("json", json, "user/name");
        String second = service.process("json", json, "user/name");

        assertEquals(first, second);
    }
}
