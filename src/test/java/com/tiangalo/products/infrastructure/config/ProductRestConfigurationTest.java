package com.tiangalo.products.infrastructure.config;

import com.tiangalo.products.infrastructure.rest.mapper.ProductRestMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
public class ProductRestConfigurationTest {

    @Autowired
    private ProductRestMapper  productRestMapper;

    @Test
    void shouldRegisterProductRestMapperBeans(){
        assertThat(productRestMapper).isNotNull();
        assertThat(productRestMapper).isInstanceOf(ProductRestMapper.class);
    }
}
