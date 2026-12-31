package com.tiangalo.products.infrastructure.config;

import com.tiangalo.products.application.port.in.CreateCategoryUseCase;
import com.tiangalo.products.application.port.out.CategoryRepositoryPort;
import com.tiangalo.products.application.service.CreateCategoryService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CategoryUseCaseConfiguration {

    @Bean
    public CreateCategoryUseCase createCategoryUseCase(CategoryRepositoryPort categoryRepositoryPort) {
        return new CreateCategoryService(categoryRepositoryPort);
    }
}