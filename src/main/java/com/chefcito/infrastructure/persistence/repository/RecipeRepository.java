package com.chefcito.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chefcito.infrastructure.persistence.entity.RecipeEntity;
import java.util.List;

public interface RecipeRepository extends JpaRepository<RecipeEntity, Long> {
    List<RecipeEntity> findByNameContainingIgnoreCase(String name);
}
// ...existing code...
