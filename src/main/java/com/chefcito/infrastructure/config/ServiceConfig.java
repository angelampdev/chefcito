package com.chefcito.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.chefcito.domain.service.RecipeService;
import com.chefcito.domain.service.StepService;
import com.chefcito.domain.service.FavoriteService;
import com.chefcito.application.service.UserService;
import com.chefcito.application.port.in.RecipeUseCases;
import com.chefcito.application.port.in.StepUseCases;
import com.chefcito.application.port.in.FavoriteUseCases;
import com.chefcito.application.port.out.RecipeQuery;
import com.chefcito.application.port.out.StepQuery;
import com.chefcito.application.port.out.FavoriteQuery;
import com.chefcito.infrastructure.persistence.adapter.RecipeQueryAdapter;
import com.chefcito.infrastructure.persistence.adapter.StepQueryAdapter;
import com.chefcito.infrastructure.persistence.adapter.FavoriteQueryAdapter;
import com.chefcito.infrastructure.persistence.repository.RecipeRepository;
import com.chefcito.infrastructure.persistence.repository.FavoriteRepository;

@Configuration
public class ServiceConfig {
    @Bean
    public RecipeQuery recipeQuery(RecipeRepository recipeRepository) {
        return new RecipeQueryAdapter(recipeRepository);
    }

    @Bean
    public StepQuery stepQuery(RecipeRepository recipeRepository) {
        return new StepQueryAdapter(recipeRepository);
    }

    @Bean
    public FavoriteQuery favoriteQuery(FavoriteRepository favoriteRepository) {
        return new FavoriteQueryAdapter(favoriteRepository);
    }

    @Bean
    public RecipeUseCases recipeUseCases(RecipeQuery recipeQuery) {
        return new RecipeService(recipeQuery);
    }

    @Bean
    public StepUseCases stepUseCases(StepQuery stepQuery) {
        return new StepService(stepQuery);
    }

    @Bean
    public FavoriteUseCases favoriteUseCases(FavoriteQuery favoriteQuery) {
        return new FavoriteService(favoriteQuery);
    }
    
    @Bean
    public UserService userService() {
        return new UserService();
    }
}
