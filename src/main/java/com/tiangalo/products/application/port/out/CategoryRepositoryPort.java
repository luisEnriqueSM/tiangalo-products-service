package com.tiangalo.products.application.port.out;

import com.tiangalo.products.domain.model.Category;
import com.tiangalo.products.domain.model.CategoryId;

public interface CategoryRepositoryPort {
    boolean existsByName(String name);
    void save(Category category);
    boolean existsById(CategoryId categoryId);
}
