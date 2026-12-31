package com.tiangalo.products.infrastructure.config;

import com.tiangalo.products.infrastructure.rest.mapper.CategoryRestMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
public class CategoryRestConfigurationTest {

    @Autowired
    private CategoryRestMapper categoryRestMapper;

    @Test
    void shouldRegisterCategoryRestMapper(){
        assertThat(categoryRestMapper).isNotNull();
        assertThat(categoryRestMapper).isInstanceOf(CategoryRestMapper.class);
    }
}