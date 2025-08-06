package com.chefcito.shared.mapper;

import com.chefcito.domain.model.User;
import com.chefcito.infrastructure.persistence.entity.UserEntity;

public class UserMapper {
    public static User toDomain(UserEntity entity) {
        User user = new User(
            String.valueOf(entity.getId()),
            entity.getName(),
            entity.getEmail()
        );
        // Aquí podrías mapear las recetas favoritas si tienes acceso a ellas
        return user;
    }

    public static UserEntity toEntity(User domain) {
        UserEntity entity = new UserEntity();
        entity.setName(domain.getName());
        entity.setEmail(domain.getEmail());
        // Aquí podrías mapear los IDs de recetas favoritas si tienes acceso a ellas
        return entity;
    }
}
