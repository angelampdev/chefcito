package com.chefcito.infrastructure.web;

import com.chefcito.application.port.out.RecipeQuery;
import com.chefcito.domain.model.Recipe;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import java.util.List;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.mockito.Mockito.when;

@WebMvcTest(RecipeController.class)
public class RecipeControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RecipeQuery recipeQuery;

    @Test
    void testGetRecipesByIngredients() throws Exception {
        when(recipeQuery.findByIngredients(List.of("pollo", "arroz", "tomate")))
            .thenReturn(List.of(new Recipe("1", "Arroz con pollo", "Receta clásica")));

        String jsonBody = "{\"ingredients\":[\"pollo\",\"arroz\",\"tomate\"]}";
        mockMvc.perform(post("/recipes/by-ingredients")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Arroz con pollo"));
    }
}
