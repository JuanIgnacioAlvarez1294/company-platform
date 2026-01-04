package com.companyplatform.auth_service.config;

import com.companyplatform.auth_service.model.User;
import com.companyplatform.auth_service.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(
            UserRepository repository,
            PasswordEncoder encoder
    ) {
        return args -> {
            if (repository.findByUsername("admin").isEmpty()) {
                User user = new User();
                user.setUsername("admin");
                user.setPassword(encoder.encode("admin"));
                user.setRole("ADMIN");
                repository.save(user);
            }
        };
    }
}