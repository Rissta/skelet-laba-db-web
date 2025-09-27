package com.example.skelet_laba_db_web.until;


//import com.github.javafaker.Faker;
import com.example.skelet_laba_db_web.entity.testbd.Role;
import com.example.skelet_laba_db_web.entity.testbd.User;
import com.example.skelet_laba_db_web.repository.testbd.userRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class dataInitializer {

    private final PasswordEncoder passwordEncoder;
    private final userRepository userRepository;


    public dataInitializer(PasswordEncoder passwordEncoder, userRepository userRepository) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    @PostConstruct
    public void init() {
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setRoles(Set.of(Role.ADMIN));
            userRepository.save(admin);
        }
    }
    
}
