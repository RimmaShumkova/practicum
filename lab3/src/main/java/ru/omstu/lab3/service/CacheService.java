package ru.omstu.lab3.service;

public interface CacheService {

    String get(String key);

    void put(String key, String value);

    void clear();
}
