package com.tiangalo.products.infrastructure.persistence.mapper;

import com.tiangalo.products.domain.model.Category;
import com.tiangalo.products.infrastructure.persistence.entity.CategoryJpaEntity;

public class CategoryPersistenceMapper {

    public CategoryJpaEntity toJpaEntity(Category category) {
        return new CategoryJpaEntity(
                category.getId().id(),
                category.getName()
        );
    }
}