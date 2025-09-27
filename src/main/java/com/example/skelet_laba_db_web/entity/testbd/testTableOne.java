package com.example.skelet_laba_db_web.entity.testbd;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity //Указываем спрингу что это сущность бд
@Table(name="test_table_one") //Автоматом создаем сущность с таким названием
@NoArgsConstructor // Хуйня чтобы писать меньше кода. Автомат создает конструктор без аргументов
@Getter // Автоматом пишет все геторы
@Setter // Автоматом пишет все сеторы
public class testTableOne {
    @Id // Указываем что это переменнная это ключ
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Делаем генерацию ключа автоматической, по автоматическому алгоритму
    private Long id;

    @Column(name = "TestParameterStrOne", nullable = true, unique = false)
    // Указываем что это параметр сущности, так же можно добавить доп параметры
    // Может ли быть пустым, или уникальный. по умолчанию ставиться как я поставил тут
    // Можно писать название колонок на русском
    private String TestParameterStrOne;

    // Владеющая сторона связи OneToMany/ManyToOne

    @ManyToOne
    @JoinColumn(name = "test_table_two_id") // Создаем foreign key в этой таблице
    // Это поле будет содержать ссылку на владельца (testTableTwo)
    // На это поле ссылается mappedBy в testTableTwo
    private testTableTwo owner;

    //Создается таблица связи
    @ManyToMany(mappedBy = "manyToManyEntities") // ссылается на поле в testTableTwo
    // Это обратная сторона связи. Владеющая сторона находится в testTableTwo в поле "manyToManyEntities"
    private Set<testTableTwo> manyToManyOwners = new HashSet<>();
}