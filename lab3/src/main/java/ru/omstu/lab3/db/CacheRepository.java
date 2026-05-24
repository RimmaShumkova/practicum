package ru.omstu.lab3.db;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface CacheRepository extends JpaRepository<CacheEntity, Long> {

    Optional<CacheEntity> findByHashKey(String hashKey);

    void deleteByCreatedAtBefore(LocalDateTime time);
}
