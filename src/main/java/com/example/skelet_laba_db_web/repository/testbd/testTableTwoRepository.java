package com.example.skelet_laba_db_web.repository.testbd;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.skelet_laba_db_web.entity.testbd.testTableTwo;


public interface testTableTwoRepository extends JpaRepository<testTableTwo, Long> {
    // Все методы по типу findAll или deleteById уже подключены под каптом, но иногда нужно дописывать

    // Если чего то не хватет то можно написать самому с помощу sql запросов
    // Пример:
    //     @Query("SELECT a.active FROM ApiKey a WHERE a.key = :key")
    //    Boolean isActiveByKey(@Param("key") String key);
    // Если sql запрос меняет данные в бд то нужно писать анатацию @Modifying
    // Пример
    //     @Modifying
    //    @Query("UPDATE ApiKey a SET a.active = false WHERE a.expiresAt IS NOT NULL AND a.expiresAt < :now AND a.active = true")
    //    void deactivateExpiredKeys(LocalDateTime now);
    // Некоторые методы нужно писать самому, но только определение, остальное сгенерит сам jpa
    // boolean existsByKey(String key);
    // Optional<ApiKey> findByName(String name);
}
