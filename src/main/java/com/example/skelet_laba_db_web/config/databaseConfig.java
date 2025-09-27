package com.example.skelet_laba_db_web.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

//Если надо несоклько бд то нужно подъзаебться немного

@Configuration
@EnableTransactionManagement
// Включаем управление транзакциями
// остальные параметры подключения в ресурсах в application.properties.
// Для работы с бд ее ток надо создать в постгре все остальное автоматически
public class databaseConfig {
}