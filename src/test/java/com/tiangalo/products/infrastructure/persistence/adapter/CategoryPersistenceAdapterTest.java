package com.tiangalo.products.infrastructure.persistence.adapter;

import com.tiangalo.products.domain.model.Category;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.infrastructure.persistence.entity.CategoryJpaEntity;
import com.tiangalo.products.infrastructure.persistence.mapper.CategoryPersistenceMapper;
import com.tiangalo.products.infrastructure.persistence.repository.CategoryJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.UUID;

public class CategoryPersistenceAdapterTest {

    private CategoryJpaRepository categoryJpaRepository;
    private CategoryPersistenceMapper categoryPersistenceMapper;
    private CategoryPersistenceAdapter categoryPersistenceAdapter;

    @BeforeEach
    public void setUp() {
        categoryJpaRepository = Mockito.mock(CategoryJpaRepository.class);
        categoryPersistenceMapper = new CategoryPersistenceMapper();
        categoryPersistenceAdapter = new CategoryPersistenceAdapter(categoryJpaRepository, categoryPersistenceMapper);
    }

    @Test
    void existsByNameShouldReturnTrueWhenCategoryExists(){
        String categoryName = "Smart TVs";
        when(categoryJpaRepository.existsByName(categoryName)).thenReturn(true);
        boolean result = categoryPersistenceAdapter.existsByName(categoryName);
        assertThat(result).isTrue();
        verify(categoryJpaRepository, times(1)).existsByName(categoryName);
    }

    @Test
    void saveShouldPersistMappedCategory(){
        String categoryName = "Smart TVs";
        Category category = Category.create(categoryName);
        categoryPersistenceAdapter.save(category);
        ArgumentCaptor<CategoryJpaEntity> captor =
                ArgumentCaptor.forClass(CategoryJpaEntity.class);
        verify(categoryJpaRepository, times(1)).save(captor.capture());
        assertThat(captor.getValue().getId()).isEqualTo(category.getId().id());
        assertThat(captor.getValue().getName()).isEqualTo(category.getName());
    }

    @Test
    void existsByIdShouldReturnTrueWhenCategoryExists(){
        UUID categoryId = UUID.randomUUID();
        when(categoryJpaRepository.existsById(categoryId)).thenReturn(true);
        boolean result = categoryPersistenceAdapter.existsById(new CategoryId(categoryId));
        assertThat(result).isTrue();
        verify(categoryJpaRepository, times(1)).existsById(categoryId);
    }
}