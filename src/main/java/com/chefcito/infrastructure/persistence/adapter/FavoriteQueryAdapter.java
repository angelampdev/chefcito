// ...existing code...
package com.chefcito.infrastructure.persistence.adapter;

import com.chefcito.application.port.out.FavoriteQuery;
import com.chefcito.domain.model.Favorite;
import com.chefcito.shared.mapper.FavoriteMapper;
import com.chefcito.infrastructure.persistence.repository.FavoriteRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class FavoriteQueryAdapter implements FavoriteQuery {
    private final FavoriteRepository favoriteRepository;

    public FavoriteQueryAdapter(FavoriteRepository favoriteRepository) {
        this.favoriteRepository = favoriteRepository;
    }

    @Override
    public void saveFavorite(String userId, String recipeId) {
        Favorite favorite = new Favorite(userId, recipeId);
        favoriteRepository.save(FavoriteMapper.toEntity(favorite));
    }

    @Override
    public List<Favorite> getFavoritesByUser(String userId) {
        return favoriteRepository.findByUserId(userId).stream()
            .map(FavoriteMapper::toDomain)
            .collect(Collectors.toList());
    }
}
