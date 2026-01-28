package com.companyplatform.auth_service.config;

import com.companyplatform.auth_service.entity.User;
import com.companyplatform.auth_service.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(
            UserRepository userRepository,
            BCryptPasswordEncoder encoder
    ) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                User user = new User();
                user.setUsername("admin");
                user.setPassword(encoder.encode("admin"));
                user.setRole("ADMIN");
                userRepository.save(user);
            }
        };
    }
}
