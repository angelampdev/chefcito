package com.chefcito.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chefcito.infrastructure.persistence.entity.UserEntity;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmail(String email);
}

// ...existing code...
// ...existing code...
