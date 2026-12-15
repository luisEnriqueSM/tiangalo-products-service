package com.tiangalo.products.application.service;

import com.tiangalo.products.application.port.out.ProductRepositoryPort;
import com.tiangalo.products.application.query.SearchProductsQuery;
import com.tiangalo.products.application.result.SearchProductsResult;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.domain.model.ProductStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.UUID;

public class SearchProductsServiceTest {

    private SearchProductsService searchProductsService;
    private ProductRepositoryPort  productRepository;

    @BeforeEach
    void setup() {
        this.productRepository = Mockito.mock(ProductRepositoryPort.class);
        this.searchProductsService = new SearchProductsService(productRepository);
    }

    @Test
    void searchShouldReturnProducts(){
        SearchProductsQuery query = createSearchProductsQuery();
        when(productRepository.search(query)).thenReturn(createSearchProductsResult());
        SearchProductsResult result = searchProductsService.search(query);
        assertThat(result).isNotNull();
        assertThat(result.items()).hasSize(3);
        assertThat(result.page()).isEqualTo(0);
        assertThat(result.pageSize()).isEqualTo(10);
        assertThat(result.totalElements()).isEqualTo(3);
        assertThat(result.totalPages()).isEqualTo(1);
        verify(productRepository, times(1)).search(query);
    }

    @Test
    void searchShouldReturnEmptyResult(){
        SearchProductsQuery query = createSearchProductsQuery();
        when(productRepository.search(query)).thenReturn(createEmptySearchProductsResult());
        SearchProductsResult result = searchProductsService.search(query);
        assertThat(result).isNotNull();
        assertThat(result.items()).isEmpty();
        assertThat(result.page()).isEqualTo(0);
        assertThat(result.pageSize()).isEqualTo(10);
        assertThat(result.totalElements()).isEqualTo(0);
        verify(productRepository, times(1)).search(query);
    }

    private List<Product> createProducts() {
        Product first = Product.create(
                "Samsung Smart TV Full HD",
                "55 inches TV",
                smartTvCategoryId()
        );
        first.activate();
        Product second = Product.create(
                "Samsung Smart TV NANO 4K",
                "50 inches TV NANO 4K",
                smartTvCategoryId()
        );
        second.activate();
        Product third = Product.create(
                "Samsung Smart TV Mini LED",
                "65 inches TV Mini LED",
                smartTvCategoryId()
        );
        third.activate();
        return List.of(first, second, third);
    }

    private SearchProductsQuery createSearchProductsQuery() {
        String text = "Samsung";
        ProductStatus status = ProductStatus.ACTIVE;
        Integer page = 0;
        Integer pageSize = 10;
        return new SearchProductsQuery(text, smartTvCategoryId(), status, page, pageSize);
    }

    private SearchProductsResult createSearchProductsResult() {
        List<Product> items = createProducts();
        int page = 0;
        int pageSize = 10;
        long totalElements = 3;
        return new SearchProductsResult(items, page, pageSize, totalElements);
    }

    private SearchProductsResult createEmptySearchProductsResult() {
        List<Product> items = List.of();
        int page = 0;
        int pageSize = 10;
        long totalElements = 0;
        return new SearchProductsResult(items, page, pageSize, totalElements);
    }

    private CategoryId smartTvCategoryId() {
        return new CategoryId(
                UUID.fromString("550e8400-e29b-41d4-a716-446655440000"));
    }
}