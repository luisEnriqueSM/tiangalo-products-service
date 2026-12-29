package com.tiangalo.products.infrastructure.config;

import com.tiangalo.products.application.port.out.CategoryRepositoryPort;
import com.tiangalo.products.infrastructure.persistence.adapter.CategoryPersistenceAdapter;
import com.tiangalo.products.infrastructure.persistence.mapper.CategoryPersistenceMapper;
import com.tiangalo.products.infrastructure.persistence.repository.CategoryJpaRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CategoryPersistenceConfiguration {

    @Bean
    public CategoryPersistenceMapper categoryPersistenceMapper() {
        return new CategoryPersistenceMapper();
    }

    @Bean
    public CategoryRepositoryPort categoryRepositoryPort(
            CategoryJpaRepository categoryJpaRepository,
            CategoryPersistenceMapper categoryPersistenceMapper) {
        return new CategoryPersistenceAdapter(
                categoryJpaRepository,
                categoryPersistenceMapper
        );
    }
}