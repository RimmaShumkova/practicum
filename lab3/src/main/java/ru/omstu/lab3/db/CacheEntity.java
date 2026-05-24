package ru.omstu.lab3.db;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity // JPA-сущность
@Table(name = "cache")
public class CacheEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cacheKey; // исходный ключ

    @Column(nullable = false, unique = true)
    private String hashKey; // нормализованный ключ

    private String cacheValue;

    private LocalDateTime createdAt;

    public CacheEntity() {}

    public CacheEntity(String cacheKey, String hashKey, String cacheValue, LocalDateTime createdAt) {
        this.cacheKey = cacheKey;
        this.hashKey = hashKey;
        this.cacheValue = cacheValue;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getCacheKey() {
        return cacheKey;
    }

    public String getCacheValue() {
        return cacheValue;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCacheKey(String cacheKey) {
        this.cacheKey = cacheKey;
    }

    public void setCacheValue(String cacheValue) {
        this.cacheValue = cacheValue;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
