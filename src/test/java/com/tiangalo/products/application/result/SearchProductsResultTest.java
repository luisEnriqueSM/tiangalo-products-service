package com.tiangalo.products.application.result;

import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.Product;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;

public class SearchProductsResultTest {

    @Test
    void shouldCreateSearchProductResultWithValidValues() {
        List<Product> items = createProducts();
        int page = 0;
        int pageSize = 10;
        long totalElements = 2;
        SearchProductsResult result = new SearchProductsResult(
                items,
                page,
                pageSize,
                totalElements);
        assertThat(result).isNotNull();
        assertThat(result.items()).hasSize(items.size());
        assertThat(result.page()).isEqualTo(page);
        assertThat(result.pageSize()).isEqualTo(pageSize);
        assertThat(result.totalElements()).isEqualTo(totalElements);
        assertThat(result.totalPages()).isEqualTo(1);
    }

    @Test
    void shouldThrowExceptionWhenItemsAreNull(){
        int page = 1;
        int pageSize = 10;
        long totalElements = 100;
        assertThatThrownBy(() -> new SearchProductsResult(
                null,
                page,
                pageSize,
                totalElements
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("items cannot be null");
    }

    @Test
    void shouldThrowExceptionWhenPageIsLessThanZero(){
        List<Product> items = createProducts();
        int page = -1;
        int pageSize = 10;
        long totalElements = 100;
        assertThatThrownBy(() -> new SearchProductsResult(
                items,
                page,
                pageSize,
                totalElements
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("page must be greater than or equal to 0");
    }

    @Test
    void shouldThrowExceptionWhenPageSizeIsEqualOrLessThanZero(){
        List<Product> items = createProducts();
        int page = 0;
        int pageSize = 0;
        long totalElements = 100;
        assertThatThrownBy(() -> new SearchProductsResult(
                items,
                page,
                pageSize,
                totalElements
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("pageSize must be between 1 and 50");

        assertThatThrownBy(() -> new SearchProductsResult(
                items,
                page,
                -1,
                totalElements
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("pageSize must be between 1 and 50");
    }

    @Test
    void shouldThrowExceptionWhenPageSizeIsGreaterThanFifty(){
        List<Product> items = createProducts();
        int page = 0;
        int pageSize = 51;
        long totalElements = 100;
        assertThatThrownBy(() -> new SearchProductsResult(
                items,
                page,
                pageSize,
                totalElements
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("pageSize must be between 1 and 50");
    }

    @Test
    void shouldThrowExceptionWhenTotalElementsIsLessThanZero(){
        List<Product> items = createProducts();
        int page = 0;
        int pageSize = 10;
        long totalElements = -1;
        assertThatThrownBy(() -> new SearchProductsResult(
                items,
                page,
                pageSize,
                totalElements
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("totalElements must be greater than or equal to 0");
    }

    @Test
    void shouldThrowExceptionWhenItemSiceExceedsPageSize(){
        List<Product> items = createProducts();
        int page = 0;
        int pageSize = 1;
        long totalElements = 100;
        assertThatThrownBy(() -> new SearchProductsResult(
                items,
                page,
                pageSize,
                totalElements
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("items size must not exceed pageSize");
    }

    @Test
    void shouldCreateSearchProductResultWithTwentyThreeTotalElements() {
        List<Product> items = createProducts();
        int page = 0;
        int pageSize = 10;
        long totalElements = 23;
        SearchProductsResult result = new SearchProductsResult(
                items,
                page,
                pageSize,
                totalElements);
        assertThat(result).isNotNull();
        assertThat(result.items()).hasSize(items.size());
        assertThat(result.page()).isEqualTo(page);
        assertThat(result.pageSize()).isEqualTo(pageSize);
        assertThat(result.totalElements()).isEqualTo(totalElements);
        assertThat(result.totalPages()).isEqualTo(3);
    }

    @Test
    void shouldCreateSearchProductResultWithOneHundredFiveTotalElements() {
        List<Product> items = createProducts();
        int page = 0;
        int pageSize = 10;
        long totalElements = 105;
        SearchProductsResult result = new SearchProductsResult(
                items,
                page,
                pageSize,
                totalElements);
        assertThat(result).isNotNull();
        assertThat(result.items()).hasSize(items.size());
        assertThat(result.page()).isEqualTo(page);
        assertThat(result.pageSize()).isEqualTo(pageSize);
        assertThat(result.totalElements()).isEqualTo(totalElements);
        assertThat(result.totalPages()).isEqualTo(11);
    }

    @Test
    void shouldCreateSearchProductResultWithZeroTotalElements() {
        List<Product> items = List.of();
        int page = 0;
        int pageSize = 10;
        long totalElements = 0;
        SearchProductsResult result = new SearchProductsResult(
                items,
                page,
                pageSize,
                totalElements);
        assertThat(result).isNotNull();
        assertThat(result.items()).isEmpty();
        assertThat(result.totalElements()).isEqualTo(totalElements);
        assertThat(result.page()).isEqualTo(page);
        assertThat(result.pageSize()).isEqualTo(pageSize);
        assertThat(result.totalElements()).isEqualTo(totalElements);
        assertThat(result.totalPages()).isEqualTo(0);
    }

    @Test
    void shouldPreserveSameItemsWhenAddingItems() {
        List<Product> items = new ArrayList<>();
        Product first = Product.create(
                "Samsung Smart TV",
                "55 inches TV",
                CategoryId.newId()
        );
        Product second = Product.create(
                "Powerbeats Fit",
                "Wireless headphones",
                CategoryId.newId()
        );
        items.add(first);
        items.add(second);
        int page = 0;
        int pageSize = 10;
        long totalElements = 100;
        SearchProductsResult result = new SearchProductsResult(
                items,
                page,
                pageSize,
                totalElements);
        assertThat(result).isNotNull();
        assertThat(result.items()).hasSize(items.size());
        assertThat(result.page()).isEqualTo(page);
        assertThat(result.pageSize()).isEqualTo(pageSize);
        assertThat(result.totalElements()).isEqualTo(totalElements);
        assertThat(result.totalPages()).isEqualTo(10);

        Product third = Product.create(
                "Xbox",
                "Xbox Series X",
                CategoryId.newId()
        );
        items.add(third);
        assertThat(result.items()).hasSize(2);
    }

    @Test
    void shouldThrowExceptionWhenItemSizeIsGreaterThanTotalElements() {
        List<Product> items = createProducts();
        int page = 0;
        int pageSize = 10;
        long totalElements = 1;
        assertThatThrownBy(() -> new SearchProductsResult(
                items,
                page,
                pageSize,
                totalElements
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("items size must not be greater than totalElements");
    }

    private List<Product> createProducts(){
        Product first = Product.create(
                "Samsung Smart TV",
                "55 inches TV",
                CategoryId.newId()
        );
        Product second = Product.create(
                "Powerbeats Fit",
                "Wireless headphones",
                CategoryId.newId()
        );
        return List.of(first, second);
    }
}
