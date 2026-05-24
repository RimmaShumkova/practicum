package ru.omstu.lab3.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class MapCacheService implements CacheService {

    private final Map<String, String> cache = new HashMap<>();

    @Override
    public String get(String key) {
        System.out.println("Map cache get: " + key);
        return cache.get(key);
    }

    @Override
    public void put(String key, String value) {
        System.out.println("Map cache put: " + key);
        cache.put(key, value);
    }

    @Override
    public void clear() {
        cache.clear();
    }
}
