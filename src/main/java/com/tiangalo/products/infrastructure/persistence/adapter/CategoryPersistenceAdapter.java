package com.tiangalo.products.infrastructure.persistence.adapter;

import com.tiangalo.products.application.port.out.CategoryRepositoryPort;
import com.tiangalo.products.domain.model.Category;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.infrastructure.persistence.mapper.CategoryPersistenceMapper;
import com.tiangalo.products.infrastructure.persistence.repository.CategoryJpaRepository;

public class CategoryPersistenceAdapter implements CategoryRepositoryPort {

    private final CategoryJpaRepository categoryJpaRepository;
    private final CategoryPersistenceMapper categoryPersistenceMapper;

    public CategoryPersistenceAdapter(CategoryJpaRepository categoryJpaRepository, CategoryPersistenceMapper categoryPersistenceMapper) {
        this.categoryJpaRepository = categoryJpaRepository;
        this.categoryPersistenceMapper = categoryPersistenceMapper;
    }

    @Override
    public boolean existsByName(String name) {
        return categoryJpaRepository.existsByName(name);
    }

    @Override
    public void save(Category category) {
        categoryJpaRepository.save(
                categoryPersistenceMapper.toJpaEntity(category)
        );
    }

    @Override
    public boolean existsById(CategoryId categoryId) {
        return categoryJpaRepository.existsById(categoryId.id());
    }
}