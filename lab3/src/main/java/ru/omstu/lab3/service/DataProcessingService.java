package ru.omstu.lab3.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DataProcessingService {

    private final Map<String, DataExtractorService> serviceMap;
    private final CacheService cacheService; // внедрение кеша

    @Autowired
    public DataProcessingService(List<DataExtractorService> services,
                                 CacheService cacheService) {

        this.cacheService = cacheService;

        this.serviceMap = services.stream()
                .collect(Collectors.toMap(
                        s -> s.getType().toLowerCase(),
                        s -> s
                ));
    }

    public String process(String type, String data, String path) throws Exception {

        String key = type + "|" + data + "|" + path; // формирование ключа кеша

        // проверяем кеш
        String cached = cacheService.get(key);
        if (cached != null) {
            System.out.println("Взято из кеша");
            return cached;
        }

        DataExtractorService service = serviceMap.get(type.toLowerCase());

        if (service == null) {
            throw new IllegalArgumentException("Неподдерживаемый тип: " + type);
        }

        String result = service.extract(data, path);
        cacheService.put(key, result); // сохранение в кеш

        return result;
    }
}
