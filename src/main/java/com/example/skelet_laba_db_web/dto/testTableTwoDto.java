package com.example.skelet_laba_db_web.dto;

import com.example.skelet_laba_db_web.entity.testbd.testTableOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;

// DTO нужно для безопасности и производительности,
// с помощию него типа происходит общением между фронтом и беком типа.
// но можно и напрямую в бд обращатся, и работать с объектами бд а не DTO
// так что на счет его хз, делать его для лабы или нет

@NoArgsConstructor // Хуйня чтобы писать меньше кода. Автомат создает конструктор без аргументов
@Getter // Автоматом пишет все геторы
@Setter // Автоматом пишет все сеторы
public class testTableTwoDto {
    private Long id;
    private String testParameterStrTwo;
    private List<testTableOne> managing;
    private Set<testTableOne> manyToManyEntities;
}
