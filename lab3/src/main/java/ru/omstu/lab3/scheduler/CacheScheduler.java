package ru.omstu.lab3.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.omstu.lab3.db.CacheRepository;

import java.time.LocalDateTime;

@Component
public class CacheScheduler {

    private final CacheRepository repository;

    public CacheScheduler(CacheRepository repository) {
        this.repository = repository;
    }

    @Scheduled(fixedRate = 30000)
    @Transactional
    public void removeOldRecords() {

        try {

            LocalDateTime time =
                    LocalDateTime.now().minusSeconds(60);

            repository.deleteByCreatedAtBefore(time); // удаляются записи старше 60 секунд

            System.out.println("Old cache removed");

        } catch (Exception e) {

            System.out.println("Scheduler error: " + e.getMessage());
        }
    }

    @Scheduled(cron = "0 0 0 * * SUN")
    @Transactional
    public void clearAll() {

        try {

            repository.deleteAll();

            System.out.println("Weekly cache clear");

        } catch (Exception e) {

            System.out.println("Weekly scheduler error");
        }
    }
}
