package com.example.skelet_laba_db_web.dto;

import com.example.skelet_laba_db_web.entity.testbd.testTableOne;
import com.example.skelet_laba_db_web.entity.testbd.testTableTwo;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

// DTO (Data Transfer Object) - это объект для БЕЗОПАСНОЙ передачи данных
// между бекендом и фронтендом (или между слоями приложения)
// но можно и напрямую в бд обращатся, и работать с объектами бд а не DTO
// так что на счет его хз, делать его для лабы или нет

@NoArgsConstructor // Хуйня чтобы писать меньше кода. Автомат создает конструктор без аргументов
@Getter // Автоматом пишет все геторы
@Setter // Автоматом пишет все сеторы
public class testTableOneDto {
    private Long id;
    private String testParameterStrOne;
    private testTableTwo owner;
    private Set<testTableTwo> manyToManyOwners;
}
