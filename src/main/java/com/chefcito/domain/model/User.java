
package com.chefcito.domain.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class User {
    private String id;
    private String name;
    private String email;
    private List<Recipe> favoriteRecipes = new ArrayList<>();

    public User(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new com.chefcito.domain.exception.DomainException("El nombre de usuario no puede estar vacío");
        }
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new com.chefcito.domain.exception.DomainException("El email no es válido");
        }
        this.email = email;
    }
    public List<Recipe> getFavoriteRecipes() {
        return Collections.unmodifiableList(favoriteRecipes);
    }
    public void addFavoriteRecipe(Recipe recipe) {
        if (!favoriteRecipes.contains(recipe)) {
            favoriteRecipes.add(recipe);
        }
    }
    public void removeFavoriteRecipe(Recipe recipe) {
        favoriteRecipes.remove(recipe);
    }
    // Lógica de negocio: solo se puede agregar una receta favorita una vez
    public boolean hasFavoriteRecipe(Recipe recipe) {
        return favoriteRecipes.contains(recipe);
    }
}