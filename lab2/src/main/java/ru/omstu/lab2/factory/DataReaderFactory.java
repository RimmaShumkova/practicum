package ru.omstu.lab2.factory;

import ru.omstu.lab2.reader.*;

public class DataReaderFactory {

    public static DataReader getReader(String filePath) {
        if (filePath.endsWith(".json")) {
            return new JsonDataReader();
        } else if (filePath.endsWith(".xml")) {
            return new XmlDataReader();
        } else {
            throw new IllegalArgumentException("Неподдерживаемый формат файла");
        }
    }
}
