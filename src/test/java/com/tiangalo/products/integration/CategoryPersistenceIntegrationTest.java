package com.tiangalo.products.integration;

import com.tiangalo.products.application.port.out.CategoryRepositoryPort;
import com.tiangalo.products.domain.model.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.Assertions.assertThat;

import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
public class CategoryPersistenceIntegrationTest {

    @Autowired
    private CategoryRepositoryPort categoryRepositoryPort;

    @Test
    void saveShouldPersistCategoryThroughRepositoryPort(){
        String categoryName = "Gaming";
        Category category = Category.create(categoryName);
        categoryRepositoryPort.save(category);

        boolean existsById = categoryRepositoryPort.existsById(category.getId());
        assertThat(existsById).isTrue();

        boolean existsByName = categoryRepositoryPort.existsByName(categoryName);
        assertThat(existsByName).isTrue();
    }
}