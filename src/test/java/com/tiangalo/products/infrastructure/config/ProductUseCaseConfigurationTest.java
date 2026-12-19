package com.tiangalo.products.infrastructure.config;

import com.tiangalo.products.application.port.in.SearchProductsUseCase;
import com.tiangalo.products.application.service.SearchProductsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class ProductUseCaseConfigurationTest {

    @Autowired
    private SearchProductsUseCase  searchProductsUseCase;

    @Test
    void shouldRegisterSearchProductsUseCaseBeans(){
        assertThat(searchProductsUseCase).isNotNull();
        assertThat(searchProductsUseCase)
                .isInstanceOf(SearchProductsService.class);
    }
}