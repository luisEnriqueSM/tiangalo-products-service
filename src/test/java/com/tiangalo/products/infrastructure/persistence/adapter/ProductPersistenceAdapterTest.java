package com.tiangalo.products.infrastructure.persistence.adapter;

import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.domain.model.ProductId;
import com.tiangalo.products.domain.model.ProductStatus;
import com.tiangalo.products.infrastructure.persistence.entity.ProductJpaEntity;
import com.tiangalo.products.infrastructure.persistence.mapper.ProductPersistenceMapper;
import com.tiangalo.products.infrastructure.persistence.repository.ProductJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

public class ProductPersistenceAdapterTest {

    private ProductPersistenceAdapter adapter;
    private ProductJpaRepository repository;
    private ProductPersistenceMapper mapper;

    @BeforeEach
    public void setup() {
        this.repository = mock(ProductJpaRepository.class);
        this.mapper = new ProductPersistenceMapper();
        this.adapter = new ProductPersistenceAdapter(repository, mapper);
    }

    @Test
    void saveShouldPersistProduct(){
        String name = "Samsung Smart TV";
        String description = "55 inches 4K";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);
        product.activate();
        adapter.save(product);
        ArgumentCaptor<ProductJpaEntity> captor =
                ArgumentCaptor.forClass(ProductJpaEntity.class);
        verify(repository, times(1)).save(captor.capture());
        assertThat(captor.getValue().getId()).isEqualTo(product.getId().id());
        assertThat(captor.getValue().getName()).isEqualTo(name);
        assertThat(captor.getValue().getDescription()).isEqualTo(description);
        assertThat(captor.getValue().getCategoryId()).isEqualTo(categoryId.id());
        assertThat(captor.getValue().getStatus()).isEqualTo(ProductStatus.ACTIVE);
    }

    @Test
    void findByIdShouldReturnProduct(){
        UUID id = UUID.randomUUID();
        String name = "Samsung Smart TV";
        String description = "55 inches 4K";
        UUID categoryId = UUID.randomUUID();
        ProductStatus status = ProductStatus.ACTIVE;
        ProductJpaEntity entity = new ProductJpaEntity(
                id,
                name,
                description,
                categoryId,
                status
        );
        when(repository.findById(id)).thenReturn(Optional.of(entity));
        ProductId productId = new ProductId(id);
        Optional<Product> result = adapter.findById(productId);
        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(productId);
        assertThat(result.get().getName()).isEqualTo(name);
        assertThat(result.get().getDescription()).isEqualTo(description);
        assertThat(result.get().getCategoryId()).isEqualTo(new CategoryId(categoryId));
        assertThat(result.get().getStatus()).isEqualTo(ProductStatus.ACTIVE);
        verify(repository).findById(id);
    }

    @Test
    void findByIdShouldReturnEmpty(){
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());
        ProductId productId = new ProductId(id);
        Optional<Product> result = adapter.findById(productId);
        assertThat(result).isEmpty();
        verify(repository).findById(id);
    }
}
