package com.tiangalo.products.application.service;

import com.tiangalo.products.application.port.out.CategoryRepositoryPort;
import com.tiangalo.products.application.port.out.ProductRepositoryPort;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.domain.model.ProductId;
import com.tiangalo.products.domain.model.ProductStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import static org.mockito.Mockito.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CreateProductServiceTest {

    private CreateProductService createProductService;
    private ProductRepositoryPort productRepositoryPort;
    private CategoryRepositoryPort categoryRepositoryPort;

    @BeforeEach
    public void setUp() {
        this.productRepositoryPort = Mockito.mock(ProductRepositoryPort.class);
        this.categoryRepositoryPort = Mockito.mock(CategoryRepositoryPort.class);
        this.createProductService = new CreateProductService(productRepositoryPort, categoryRepositoryPort);
    }

    @Test
    void createShouldSaveValidProduct(){
        String name = "Samsung Smart TV";
        String description = "55 inches 4K";
        CategoryId categoryId = CategoryId.newId();

        when(categoryRepositoryPort.existsById(categoryId)).thenReturn(true);
        ProductId productId = createProductService.create(name, description, categoryId);
        verify(categoryRepositoryPort, times(1)).existsById(categoryId);
        assertThat(productId).isNotNull();

        ArgumentCaptor<Product> captor =  ArgumentCaptor.forClass(Product.class);
        verify(productRepositoryPort, times(1)).save(captor.capture());
        assertThat(captor.getValue().getId()).isEqualTo(productId);
        assertThat(captor.getValue().getName()).isEqualTo(name);
        assertThat(captor.getValue().getDescription()).isEqualTo(description);
        assertThat(captor.getValue().getCategoryId()).isEqualTo(categoryId);
        assertThat(captor.getValue().getStatus()).isEqualTo(ProductStatus.DRAFT);
    }

    @Test
    void createShouldRejectNonexistentCategory(){
        String name = "Samsung Smart TV";
        String description = "55 inches 4K";
        CategoryId categoryId = CategoryId.newId();

        when(categoryRepositoryPort.existsById(categoryId)).thenReturn(false);
        assertThatThrownBy(() -> createProductService.create(name, description, categoryId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Category does not exist");
        verify(productRepositoryPort, never()).save(any(Product.class));
    }

    @Test
    void createShouldRejectInvalidName(){
        String name = "";
        String description = "55 inches 4K";
        CategoryId categoryId = CategoryId.newId();

        assertThatThrownBy(() -> createProductService.create(null, description, categoryId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("name is required");
        assertThatThrownBy(() -> createProductService.create(name, description, categoryId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("name is required");
        verifyNoInteractions(productRepositoryPort,  categoryRepositoryPort);
    }

    @Test
    void createShouldRejectInvalidDescription(){
        String name = "Samsung Smart TV";
        String description = "";
        CategoryId categoryId = CategoryId.newId();

        assertThatThrownBy(() -> createProductService.create(name, null, categoryId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("description is required");
        assertThatThrownBy(() -> createProductService.create(name, description, categoryId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("description is required");
        verifyNoInteractions(productRepositoryPort, categoryRepositoryPort);
    }

    @Test
    void createShouldRejectNullCategoryId(){
        String name = "Samsung Smart TV";
        String description = "55 inches 4K";

        assertThatThrownBy(() -> createProductService.create(name, description, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("CategoryId is required");
        verifyNoInteractions(productRepositoryPort, categoryRepositoryPort);
    }
}
