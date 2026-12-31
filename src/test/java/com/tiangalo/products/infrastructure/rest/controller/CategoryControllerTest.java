package com.tiangalo.products.infrastructure.rest.controller;

import com.tiangalo.products.application.exception.CategoryAlreadyExistsException;
import com.tiangalo.products.application.port.in.CreateCategoryUseCase;
import com.tiangalo.products.domain.exception.InvalidCategoryNameException;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.infrastructure.config.CategoryRestConfiguration;
import com.tiangalo.products.infrastructure.rest.dto.CreateCategoryRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import static org.mockito.Mockito.verify;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@Import(CategoryRestConfiguration.class)
@WebMvcTest(CategoryController.class)
public class CategoryControllerTest {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreateCategoryUseCase createCategoryUseCase;

    @Test
    void createShouldReturn201AndCategoryId() throws Exception {
        String categoryName = "Gaming";
        CreateCategoryRequest request = new CreateCategoryRequest(categoryName);
        CategoryId categoryId = CategoryId.newId();
        when(createCategoryUseCase.create(categoryName)).thenReturn(categoryId);
        mockMvc.perform(post("/api/v1/categories")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(categoryId.id().toString()));
        verify(createCategoryUseCase).create(categoryName);
    }

    @Test
    void createShouldReturn409WhenCategoryAlreadyExists() throws Exception {
        String categoryName = "Gaming";
        CreateCategoryRequest request = new CreateCategoryRequest(categoryName);
        when(createCategoryUseCase.create(categoryName)).thenThrow(
                new CategoryAlreadyExistsException("Category already exists")
        );
        mockMvc.perform(post("/api/v1/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andDo(print())
                .andExpect(status().isConflict())
                .andExpect(content().string("Category already exists"));
        verify(createCategoryUseCase).create(categoryName);
    }

    @Test
    void createShouldReturn400WhenCategoryNameIsBlank() throws Exception {
        String categoryName = "  ";
        CreateCategoryRequest request = new CreateCategoryRequest(categoryName);
        when(createCategoryUseCase.create(categoryName)).thenThrow(
                new InvalidCategoryNameException("name is required")
        );
        mockMvc.perform(post("/api/v1/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(content().string("name is required"));
        verify(createCategoryUseCase).create(categoryName);
    }
}