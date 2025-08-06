// ...existing code...
package com.chefcito.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chefcito.infrastructure.persistence.entity.FavoriteEntity;
import java.util.List;

public interface FavoriteRepository extends JpaRepository<FavoriteEntity, Long> {
    List<FavoriteEntity> findByUserId(String userId);
    List<FavoriteEntity> findByRecipeId(String recipeId);
}
