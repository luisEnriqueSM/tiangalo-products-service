package com.tiangalo.products.infrastructure.persistence.mapper;

import com.tiangalo.products.domain.model.Category;
import com.tiangalo.products.infrastructure.persistence.entity.CategoryJpaEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class CategoryPersistenceMapperTest {

    private CategoryPersistenceMapper categoryPersistenceMapper;

    @BeforeEach
    public void setUp() {
        categoryPersistenceMapper = new CategoryPersistenceMapper();
    }

    @Test
    void toJpaEntityShouldPreserveCategoryIdAndName(){
        Category category = Category.create(
                "Smart TVs"
        );
        CategoryJpaEntity categoryJpaEntity = categoryPersistenceMapper.toJpaEntity(category);
        assertThat(categoryJpaEntity).isNotNull();
        assertThat(categoryJpaEntity.getId()).isEqualTo(category.getId().id());
        assertThat(categoryJpaEntity.getName()).isEqualTo(category.getName());
    }
}