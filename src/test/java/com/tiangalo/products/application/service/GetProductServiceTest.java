package com.tiangalo.products.application.service;

import com.tiangalo.products.application.port.out.ProductRepositoryPort;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.ArgumentCaptor;

import java.util.Optional;

import static org.mockito.Mockito.*;

import static org.assertj.core.api.Assertions.assertThat;

public class GetProductServiceTest {

    private GetProductService getProductService;
    private ProductRepositoryPort productRepositoryPort;

    @BeforeEach
    public void setUp() {
        this.productRepositoryPort = Mockito.mock(ProductRepositoryPort.class);
        this.getProductService = new GetProductService(productRepositoryPort);
    }

    @Test
    void findByIdShouldReturnProductWhenExists(){
        String name = "Smart Tv";
        String description = "55 inches 4K";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        when(productRepositoryPort.findById(product.getId())).thenReturn(Optional.of(product));
        Optional<Product> result = getProductService.findById(product.getId());
        assertThat(result).isPresent();
        Product foundProduct = result.get();
        assertThat(foundProduct.getId()).isEqualTo(product.getId());
        assertThat(foundProduct.getName()).isEqualTo(name);
        assertThat(foundProduct.getDescription()).isEqualTo(description);
        assertThat(foundProduct.getCategoryId()).isEqualTo(categoryId);

        verify(productRepositoryPort, times(1)).findById(product.getId());
    }

    @Test
    void findByIdShouldReturnEmptyWhenNotFound(){
        String name = "Smart Tv";
        String description = "55 inches 4K";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        when(productRepositoryPort.findById(product.getId())).thenReturn(Optional.empty());
        Optional<Product> result = getProductService.findById(product.getId());
        assertThat(result).isEmpty();
        verify(productRepositoryPort, times(1)).findById(product.getId());
    }
}
