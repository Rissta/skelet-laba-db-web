package com.example.skelet_laba_db_web.entity.testbd;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity //Указываем спрингу что это сущность бд
@Table(name="test_table_two") //Автоматом создаем сущность с таким названием
@NoArgsConstructor // Хуйня чтобы писать меньше кода. Автомат создает конструктор без аргументов
@Getter // Автоматом пишет все геторы
@Setter // Автоматом пишет все сеторы
public class testTableTwo {
    @Id // Указываем что это переменнная это ключ
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Делаем генерацию ключа автоматической, по автоматическому алгоритму
    private Long id;

    @Column(name = "TestParameterStrTwo", nullable = true, unique = false)
    // Указываем что это параметр сущности, так же можно добавить доп параметры
    // Может ли быть пустым, или уникальный по умолчанию ставиться как я поставил тут
    // Можно писать название колонок на русском
    private String TestParameterStrTwo;


    // Сама анатация пишется подругому
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    // Указывает что это обратная сторона связи. Владеющая сторона находится в testTableOne в поле "owner"
    // параметр cascade в анатации осуществляет каскадную связь. То есть если эта сущность удалиться то связаннные записи в другой сущности тоже
    // Можно указать конкретную операцию каскадной связи например remove refresh merge и тд
    private List<testTableOne> managing = new ArrayList<>();

    //Создается таблица связи
    // Сторона владеющая связью ManyToMany
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}) // Пример нескольких каскадных связей
    @JoinTable(
            name = "one_two_many_to_many", // имя таблицы связи
            joinColumns = @JoinColumn(name = "test_table_two_id"), // имя стобца из этой сущености
            inverseJoinColumns = @JoinColumn(name = "test_table_one_id") // имя столбца из внешней
    )
    private Set<testTableOne> manyToManyEntities = new HashSet<>();
}