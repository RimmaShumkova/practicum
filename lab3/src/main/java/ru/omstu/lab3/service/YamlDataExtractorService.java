package ru.omstu.lab3.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import org.springframework.stereotype.Service;

@Service
public class YamlDataExtractorService implements DataExtractorService {

    @Override
    public String extract(String content, String fieldPath) throws Exception {

        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        JsonNode node = mapper.readTree(content); // парсинг YAML в дерево JsonNode

        String[] parts = fieldPath.split("/");

        for (String part : parts) {
            if (part.isEmpty()) continue;

            if (part.matches("\\[\\d+]")) {
                int index = Integer.parseInt(part.replaceAll("[\\[\\]]", ""));
                node = node.get(index);
            } else {
                node = node.get(part);
            }

            if (node == null) return null;
        }

        return node.asText();
    }

    @Override
    public String getType() {
        return "yaml";
    }
}
