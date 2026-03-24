package ru.omstu.lab2.reader;

public interface DataReader {
    String read(String content, String fieldPath) throws Exception;
}
