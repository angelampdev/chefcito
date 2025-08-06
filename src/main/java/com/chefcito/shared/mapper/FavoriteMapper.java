package com.chefcito.shared.mapper;

import com.chefcito.domain.model.Favorite;
import com.chefcito.infrastructure.persistence.entity.FavoriteEntity;

public class FavoriteMapper {
    public static Favorite toDomain(FavoriteEntity entity) {
        return new Favorite(entity.getUserId(), entity.getRecipeId());
    }

    public static FavoriteEntity toEntity(Favorite domain) {
        FavoriteEntity entity = new FavoriteEntity();
        entity.setUserId(domain.getUserId());
        entity.setRecipeId(domain.getRecipeId());
        entity.setSavedAt(domain.getSavedAt());
        return entity;
    }
}
