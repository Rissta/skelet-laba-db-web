package com.example.skelet_laba_db_web.service;

import com.example.skelet_laba_db_web.entity.testbd.User;
import com.example.skelet_laba_db_web.repository.testbd.userRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

// Ну короче тут уже посложнее. Этот сервис переходник между бд и
// Spring Security


// UserDetailsService — это специальный интерфейс Spring Security,
// в котором объявлен всего 1 метод. Spring Security вызывает его
// когда пользователь пытается войти в систему.
// Поэтому пишем что наш класс это интерфейс UserDetailsService
// и переопределяем метод для проверки с данными из бд
@Service
public class userDetailsServiceImpl implements UserDetailsService {

    private final userRepository userRepository;

    public userDetailsServiceImpl(userRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Ищет конкретно в нашей бд такого пользователя если такого нет, то выбрасывает ошибку
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // Тут уже не наш пользователь из бд, а из Spring Security.
        // Если открыть метод там есть все эти поля в конструкторе
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                // Самая важная часть для авторизации (разграничения прав).
                // Мы берем все роли юзера и
                // записываем каждую роль в объект SimpleGrantedAuthority,
                // который понимает Spring Security. И в лист потом если несколько ролей
                // Это нужно чтобы можно было использовать аннотации вроде @PreAuthorize("hasRole('ADMIN')"),
                // к имени роли нужно добавить префикс ROLE_
                user.getRoles().stream()
                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role.name()))
                        .collect(Collectors.toList())
        );
    }
}