package com.tiangalo.products.infrastructure.config;

import com.tiangalo.products.infrastructure.rest.mapper.ProductRestMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductRestConfiguration {
    @Bean
    public ProductRestMapper productRestMapper() {
        return new ProductRestMapper();
    }
}