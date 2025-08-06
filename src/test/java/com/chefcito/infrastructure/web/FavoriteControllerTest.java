package com.chefcito.infrastructure.web;

import com.chefcito.domain.model.Favorite;
import com.chefcito.application.port.in.FavoriteUseCases;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import java.util.List;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.mockito.Mockito.when;

@WebMvcTest(FavoriteController.class)
public class FavoriteControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FavoriteUseCases favoriteUseCases;

    @Test
    void testSaveFavorite() throws Exception {
        String jsonBody = "{\"userId\":\"u1\",\"recipeId\":\"r1\"}";
        mockMvc.perform(post("/favorites")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonBody))
                .andExpect(status().isOk());
    }

    @Test
    void testGetFavorites() throws Exception {
        when(favoriteUseCases.getFavoritesByUser("u1"))
            .thenReturn(List.of(new Favorite("u1", "r1")));
        mockMvc.perform(get("/favorites?userId=u1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].recipeId").value("r1"));
    }
}
