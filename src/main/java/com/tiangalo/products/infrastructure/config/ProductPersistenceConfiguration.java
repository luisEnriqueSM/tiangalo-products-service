package com.tiangalo.products.infrastructure.config;

import com.tiangalo.products.application.port.out.ProductRepositoryPort;
import com.tiangalo.products.infrastructure.persistence.adapter.ProductPersistenceAdapter;
import com.tiangalo.products.infrastructure.persistence.mapper.ProductPersistenceMapper;
import com.tiangalo.products.infrastructure.persistence.repository.ProductJpaRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductPersistenceConfiguration {
    @Bean
    public ProductPersistenceMapper productPersistenceMapper() {
        return new ProductPersistenceMapper();
    }
    @Bean
    public ProductRepositoryPort productPersistenceAdapter(
            ProductJpaRepository productJpaRepository,
            ProductPersistenceMapper productPersistenceMapper) {
        return new ProductPersistenceAdapter(productJpaRepository, productPersistenceMapper);
    }
}
