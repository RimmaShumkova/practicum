package ru.omstu.lab3.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
public class JsonDataExtractorService implements DataExtractorService {

    @Override
    public String extract(String content, String fieldPath) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(content); // парсинг JSON-строки в дерево JsonNode

        String[] parts = fieldPath.split("/");

        for (String part : parts) {
            if (part.isEmpty()) continue;

            if (part.matches("\\[\\d+]")) {
                int index = Integer.parseInt(part.replaceAll("[\\[\\]]", ""));
                node = node.get(index); // выбирается элемент массива
            } else {
                node = node.get(part); // выбирается поле объекта
            }

            if (node == null) return null;
        }

        return node.asText(); // получаем результат
    }

    @Override
    public String getType() {
        return "json";
    }
}
