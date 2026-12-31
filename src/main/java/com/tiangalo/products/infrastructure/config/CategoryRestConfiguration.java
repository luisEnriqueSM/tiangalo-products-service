package com.tiangalo.products.infrastructure.config;

import com.tiangalo.products.infrastructure.rest.mapper.CategoryRestMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CategoryRestConfiguration {

    @Bean
    public CategoryRestMapper categoryRestMapper() {
        return new CategoryRestMapper();
    }
}