package com.tiangalo.products.infrastructure.config;

import com.tiangalo.products.application.port.out.ProductRepositoryPort;
import com.tiangalo.products.infrastructure.persistence.adapter.ProductPersistenceAdapter;
import com.tiangalo.products.infrastructure.persistence.mapper.ProductPersistenceMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class ProductPersistenceConfigurationTest {

    @Autowired
    private ProductRepositoryPort repositoryPort;

    @Autowired
    private ProductPersistenceMapper productPersistenceMapper;

    @Test
    void shouldRegisterPersistenceBeans(){
        assertThat(repositoryPort).isNotNull()
                        .isInstanceOf(ProductPersistenceAdapter.class);
        assertThat(productPersistenceMapper).isNotNull();
    }
}
