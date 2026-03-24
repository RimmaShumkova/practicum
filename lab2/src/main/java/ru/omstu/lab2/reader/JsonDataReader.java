package ru.omstu.lab2.reader;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonDataReader implements DataReader {

    @Override
    public String read(String content, String fieldPath) throws Exception {

        ObjectMapper mapper = new ObjectMapper(); // создание парсера
        JsonNode node = mapper.readTree(content);

        String[] parts = fieldPath.split("/");

        for (int i = 1; i < parts.length; i++) {

            String part = parts[i];

            if (part.startsWith("[") && part.endsWith("]")) {
                int index = Integer.parseInt(part.substring(1, part.length() - 1)); // получение индекса
                node = node.get(index); // переход к эл-ту массива
            } else {
                node = node.get(part); // переход к обычному полю
            }

            if (node == null) {
                return null;
            }
        }

        return node.asText();
    }
}
