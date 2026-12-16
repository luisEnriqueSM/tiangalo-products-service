package com.tiangalo.products.infrastructure.persistence.mapper;

import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.domain.model.ProductId;
import com.tiangalo.products.domain.model.ProductStatus;
import com.tiangalo.products.infrastructure.persistence.entity.ProductJpaEntity;
import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

public class ProductPersistenceMapperTest {

    private ProductPersistenceMapper mapper;

    @BeforeEach
    public void setUp() {
        mapper = new ProductPersistenceMapper();
    }

    @Test
    void toDomainShouldRestoreProduct(){
        UUID productId = UUID.randomUUID();
        UUID categoryId = UUID.randomUUID();
        String name = "Samsung Smart TV Full HD";
        String description = "55 inches TV";
        ProductJpaEntity entity = new ProductJpaEntity(
                productId,
                name,
                description,
                categoryId,
                ProductStatus.ACTIVE
        );
        Product product = mapper.toDomain(entity);
        assertThat(product).isNotNull();
        assertThat(product.getId()).isEqualTo(new ProductId(productId));
        assertThat(product.getName()).isEqualTo(name);
        assertThat(product.getDescription()).isEqualTo(description);
        assertThat(product.getCategoryId()).isEqualTo(new CategoryId(categoryId));
        assertThat(product.getStatus()).isEqualTo(ProductStatus.ACTIVE);
    }

    @Test
    void toJpaEntityShouldMapProduct(){
        String name = "Samsung Smart TV Full HD";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(
                name,
                description,
                categoryId
        );
        product.activate();

        ProductJpaEntity entity = mapper.toJpaEntity(product);
        assertThat(entity).isNotNull();
        assertThat(entity.getId()).isEqualTo(product.getId().id());
        assertThat(entity.getName()).isEqualTo(name);
        assertThat(entity.getDescription()).isEqualTo(description);
        assertThat(entity.getCategoryId()).isEqualTo(categoryId.uuid());
        assertThat(entity.getStatus()).isEqualTo(ProductStatus.ACTIVE);
    }

    @Test
    void shouldPreserveProductDataThroughRoundTrip(){
        String name = "Samsung Smart TV Full HD";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(
                name,
                description,
                categoryId
        );
        product.activate();
        ProductJpaEntity entity = mapper.toJpaEntity(product);
        assertThat(entity).isNotNull();
        assertThat(entity.getId()).isEqualTo(product.getId().id());
        assertThat(entity.getName()).isEqualTo(name);
        assertThat(entity.getDescription()).isEqualTo(description);
        assertThat(entity.getCategoryId()).isEqualTo(categoryId.uuid());
        assertThat(entity.getStatus()).isEqualTo(ProductStatus.ACTIVE);

        Product restoredProduct = mapper.toDomain(entity);
        assertThat(restoredProduct).isNotNull();
        assertThat(restoredProduct.getId()).isEqualTo(product.getId());
        assertThat(restoredProduct.getName()).isEqualTo(product.getName());
        assertThat(restoredProduct.getDescription()).isEqualTo(product.getDescription());
        assertThat(restoredProduct.getCategoryId()).isEqualTo(product.getCategoryId());
        assertThat(restoredProduct.getStatus()).isEqualTo(product.getStatus());
        
        assertThat(restoredProduct).isNotSameAs(product);
    }
}
