package com.example.skelet_laba_db_web.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

// Настройка аккаунтов

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final UserDetailsService userDetailsService;

    public SecurityConfig(UserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // Ограничиваем страницы для людей с разными правами
        // .requestMatchers() в качестве аргумента принимает путь к странице
        // permitAll() разрешает всем
        // .hasAnyRole("USER", "ADMIN") разрешает только с определенными ролями
        http
                .authorizeHttpRequests(auth -> auth
                        // Разрешаем логин любому даже не авторизованному пользователю
                        .requestMatchers("/login", "/static/**").permitAll()
                        // Разрешаем домашнюю страницу пользователям и админу
                        .requestMatchers("/").hasAnyRole("USER", "ADMIN")
                        // Страницы администрирования только для админа
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                // Настройка авторизации
                .formLogin(form -> form
                        // Путь к странице авторизации
                        .loginPage("/login")
                        // Куда приходят данные со страницы авторизации
                        .loginProcessingUrl("/perform_login")
                        // Страница на которую перекидывает после авторизации
                        .defaultSuccessUrl("/", true)
                        // В случае ошибки куда перекидывает
                        .failureUrl("/login?error=true")
                        // Разрешаем всем людям
                        .permitAll()
                )
                // Настройка выхода из аккаунта
                .logout(logout -> logout
                        // url выхода
                        .logoutUrl("/logout")
                        // Куда перенаправить после выхода
                        .logoutSuccessUrl("/login")
                        .permitAll()
                )
                .csrf(csrf -> csrf.disable()) // Лучше включить. Это для тестов
        ;

        return http.build();
    }

    // Настройка авторизации и проверки аккаунтов в бд
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        // Передаем метод UserDetailsServiceImpl в провайдер входа
        // Чтобы проверять аккаунты в бд
        authProvider.setUserDetailsService(userDetailsService);
        // Нужно для сравнения паролей из бд
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;

        // Как это работает.
        // Мы указали наш кастомный метод и теперь
        // когда мы будем входить будет применяться
        // метод loadUserByUsername из userDetailsServiceImpl
        // поскольку мы указали, что этот сервис это интерфейс.
        // А так же устанавливаем энкодер паролей, чтобы
        // спринг секьюрити знал как шифровать пороли для проверки
    }

    // Ну тут просто возвращаем кодировщик
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}