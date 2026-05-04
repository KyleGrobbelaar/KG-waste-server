package com.enviro.assessment.grad001.kg;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.enviro.assessment.grad001.kg.dto.WasteCategoryDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class WasteCategoryControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllCategories_shouldReturnSeededData() throws Exception {
        mockMvc.perform(get("/api/v1/waste-categories"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(5))));
    }

    @Test
    void getCategoryById_shouldReturnCategory() throws Exception {
        mockMvc.perform(get("/api/v1/waste-categories/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Plastic"));
    }

    @Test
    void getCategoryById_shouldReturn404_whenNotFound() throws Exception {
        mockMvc.perform(get("/api/v1/waste-categories/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not Found"));
    }

    @Test
    void createCategory_shouldReturn201() throws Exception {
        WasteCategoryDTO dto = new WasteCategoryDTO("E-Waste", "Electronic waste items");

        mockMvc.perform(post("/api/v1/waste-categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("E-Waste"))
                .andExpect(jsonPath("$.id").isNotEmpty());
    }

    @Test
    void createCategory_shouldReturn400_whenNameBlank() throws Exception {
        WasteCategoryDTO dto = new WasteCategoryDTO("", "Some description");

        mockMvc.perform(post("/api/v1/waste-categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Failed"));
    }

    @Test
    void updateCategory_shouldReturn200() throws Exception {
        WasteCategoryDTO dto = new WasteCategoryDTO("Updated Plastic", "Updated plastic description");

        mockMvc.perform(put("/api/v1/waste-categories/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Plastic"));
    }

    @Test
    void deleteCategory_shouldReturn204() throws Exception {
        // Create a category to delete
        WasteCategoryDTO dto = new WasteCategoryDTO("Temporary", "Will be deleted");
        String response = mockMvc.perform(post("/api/v1/waste-categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        Long id = objectMapper.readTree(response).get("id").asLong();

        mockMvc.perform(delete("/api/v1/waste-categories/" + id))
                .andExpect(status().isNoContent());
    }
}
