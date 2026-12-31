package com.tiangalo.products.infrastructure.rest.mapper;

import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.infrastructure.rest.dto.CreateCategoryResponse;

public class CategoryRestMapper {

    public CreateCategoryResponse toCreateResponse(CategoryId categoryId) {
        return new CreateCategoryResponse(categoryId.id());
    }
}