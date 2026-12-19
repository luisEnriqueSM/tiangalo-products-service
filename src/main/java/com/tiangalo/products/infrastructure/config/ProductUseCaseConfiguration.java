package com.tiangalo.products.infrastructure.config;

import com.tiangalo.products.application.port.in.SearchProductsUseCase;
import com.tiangalo.products.application.port.out.ProductRepositoryPort;
import com.tiangalo.products.application.service.SearchProductsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductUseCaseConfiguration {
    @Bean
    public SearchProductsUseCase  searchProductsUseCase(
            ProductRepositoryPort productRepository) {
        return new SearchProductsService(productRepository);
    }
}
