package com.tiangalo.products.infrastructure.rest.mapper;

import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.infrastructure.rest.dto.CreateCategoryResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;
import static org.assertj.core.api.Assertions.assertThat;

public class CategoryRestMapperTest {

    private CategoryRestMapper categoryRestMapper;

    @BeforeEach
    public void setUp() {
        categoryRestMapper = new CategoryRestMapper();
    }

    @Test
    void toCreateResponseShouldPreserveCategoryId(){
        UUID id = UUID.randomUUID();
        CategoryId categoryId = new CategoryId(id);
        CreateCategoryResponse response = categoryRestMapper.toCreateResponse(categoryId);
        assertThat(response).isNotNull();
        assertThat(response.id()).isEqualTo(id);
    }
}