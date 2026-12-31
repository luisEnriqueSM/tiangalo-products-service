package com.tiangalo.products.infrastructure.config;

import com.tiangalo.products.application.port.in.CreateCategoryUseCase;
import com.tiangalo.products.application.service.CreateCategoryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
public class CategoryUseCaseConfigurationTest {

    @Autowired
    private CreateCategoryUseCase createCategoryUseCase;

    @Test
    void shouldRegisterCreateCategoryUseCase() {
        assertThat(createCategoryUseCase).isNotNull();
        assertThat(createCategoryUseCase).isInstanceOf(CreateCategoryService.class);
    }
}