package com.companyplatform.user_service.repository;

import com.companyplatform.user_service.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    long countByStatus(UserEntity.Status status);
}
