package com.companyplatform.user_service.service;

import com.companyplatform.user_service.entity.UserEntity;
import com.companyplatform.user_service.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserEntity getOrCreateUser(String username, String role) {
        return userRepository.findAll()
                .stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst()
                .orElseGet(() -> {
                    UserEntity user = new UserEntity();
                    user.setUsername(username);

                    // ✅ LIMPIEZA: Quitamos el "ROLE_" antes de convertir al Enum
                    String cleanRole = role.replace("ROLE_", "");
                    user.setRole(UserEntity.Role.valueOf(cleanRole));

                    user.setStatus(UserEntity.Status.ACTIVE);
                    return userRepository.save(user);
                });
    }

    public Map<String, Long> getStats() {
        return Map.of(
                "total", userRepository.count(),
                "active", userRepository.countByStatus(UserEntity.Status.ACTIVE),
                "inactive", userRepository.countByStatus(UserEntity.Status.INACTIVE)
        );
    }
}
