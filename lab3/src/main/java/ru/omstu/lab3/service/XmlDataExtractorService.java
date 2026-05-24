package ru.omstu.lab3.service;

import org.springframework.stereotype.Service;
import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class XmlDataExtractorService implements DataExtractorService {

    @Override
    public String extract(String content, String fieldPath) throws Exception {

        // создаем DOM-документ из XML-строки
        Document doc = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .parse(new ByteArrayInputStream(content.getBytes()));

        Node currentNode = doc.getDocumentElement();
        String[] parts = fieldPath.split("/");

        List<Node> currentNodes = new ArrayList<>();
        currentNodes.add(currentNode);

        for (int i = 1; i < parts.length; i++) {

            String part = parts[i];

            // обработка индекса [1]
            if (part.matches("\\[\\d+]")) {

                int index = Integer.parseInt(part.substring(1, part.length() - 1));

                if (index < 0 || index >= currentNodes.size()) {
                    throw new IllegalArgumentException("Index out of bounds");
                }

                Node selected = currentNodes.get(index);
                currentNodes.clear();
                currentNodes.add(selected);

            } else {

                List<Node> nextNodes = new ArrayList<>();

                for (Node node : currentNodes) {

                    NodeList children = node.getChildNodes();

                    for (int j = 0; j < children.getLength(); j++) {

                        Node child = children.item(j);

                        if (child.getNodeType() == Node.ELEMENT_NODE &&
                                child.getNodeName().equals(part)) {

                            nextNodes.add(child);
                        }
                    }
                }

                currentNodes = nextNodes;
            }

            if (currentNodes.isEmpty()) {
                throw new IllegalArgumentException("Элемент не найден: " + fieldPath);
            }
        }

        return currentNodes.get(0).getTextContent();
    }

    @Override
    public String getType() {
        return "xml";
    }
}
