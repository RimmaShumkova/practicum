package ru.omstu.lab2;

import ru.omstu.lab2.reader.*;
import ru.omstu.lab2.factory.*;

import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws Exception {

        String filePath1 = "src/main/resources/data.xml";
        String filePath2 = "src/main/resources/data.json";

        String fieldPath = "/relation/[1]/name";
        DataReader reader1 = DataReaderFactory.getReader(filePath1); // reader по расширению файла
        DataReader reader2 = DataReaderFactory.getReader(filePath2);

        String content1 = Files.readString(Path.of(filePath1)); // чтение файла в строку
        String content2 = Files.readString(Path.of(filePath2));

        String result1 = reader1.read(content1, fieldPath); // передаем прочитанный файл в reader
        String result2= reader2.read(content2, fieldPath);

        System.out.println("Результат .xml: " + result1);
        System.out.println("Результат .json: " + result2);
    }
}
