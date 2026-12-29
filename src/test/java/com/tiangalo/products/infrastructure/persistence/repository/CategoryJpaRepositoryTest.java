package com.tiangalo.products.infrastructure.persistence.repository;

import com.tiangalo.products.infrastructure.persistence.entity.CategoryJpaEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
public class CategoryJpaRepositoryTest {

    @Autowired
    private CategoryJpaRepository categoryJpaRepository;

    @Test
    void existsByNameShouldReturnTrueWhenCategoryExists(){
        UUID categoryId = UUID.randomUUID();
        String categoryName = "Smart TVs";
        CategoryJpaEntity categoryJpaEntity = new CategoryJpaEntity(
                categoryId,
                categoryName);
        categoryJpaRepository.save(categoryJpaEntity);
        boolean exists = categoryJpaRepository.existsByName(categoryName);
        assertThat(exists).isTrue();
    }

    @Test
    void existsByNameShouldReturnFalseWhenCategoryDoesNotExist(){
        boolean exists = categoryJpaRepository.existsByName("Video games");
        assertThat(exists).isFalse();
    }

    @Test
    void existsByIdShouldReturnTrueWhenCategoryExists(){
        UUID categoryId = UUID.randomUUID();
        String categoryName = "Shoes";
        CategoryJpaEntity categoryJpaEntity = new CategoryJpaEntity(
                categoryId,
                categoryName
        );
        categoryJpaRepository.save(categoryJpaEntity);
        boolean exists = categoryJpaRepository.existsById(categoryId);
        assertThat(exists).isTrue();
    }
}