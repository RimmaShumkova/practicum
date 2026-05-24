package ru.omstu.lab3.service;

public interface DataExtractorService {
    String extract(String data, String path) throws Exception;
    String getType();
}
