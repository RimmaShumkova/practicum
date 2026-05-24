package ru.omstu.lab3.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import ru.omstu.lab3.db.CacheEntity;
import ru.omstu.lab3.db.CacheRepository;
import ru.omstu.lab3.util.HashUtil;

import java.time.LocalDateTime;

@Primary
@Service
public class DbCacheService implements CacheService {

    private final CacheRepository repository;

    public DbCacheService(CacheRepository repository) {
        this.repository = repository;
    }

    @Override
    public String get(String key) {

        System.out.println("DB cache get: " + key);

        String hash = HashUtil.hash(key);

        return repository.findByHashKey(hash)
                .map(CacheEntity::getCacheValue)
                .orElse(null);
    }

    @Override
    public void put(String key, String value) {

        System.out.println("DB cache put: " + key);

        String hash = HashUtil.hash(key);

        CacheEntity entity = new CacheEntity(
                key,
                hash,
                value,
                LocalDateTime.now()
        );

        repository.save(entity);
    }

    @Override
    public void clear() {
        repository.deleteAll();
    }
}
