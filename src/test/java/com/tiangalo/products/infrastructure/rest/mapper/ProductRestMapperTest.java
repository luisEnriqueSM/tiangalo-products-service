package com.tiangalo.products.infrastructure.rest.mapper;

import com.tiangalo.products.application.result.SearchProductsResult;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.infrastructure.rest.dto.ProductResponse;
import com.tiangalo.products.infrastructure.rest.dto.SearchProductsResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ProductRestMapperTest {

    private ProductRestMapper productRestMapper;

    @BeforeEach
    public void setUp() {
        productRestMapper = new ProductRestMapper();
    }

    @Test
    void toResponseShouldMapProductFields(){
        CategoryId smartTvCategory = CategoryId.newId();
        String name = "Samsung Smart TV";
        String description = "55 inches OLED";
        Product product = Product.create(
                name,
                description,
                smartTvCategory);
        ProductResponse response = productRestMapper.toResponse(product);
        assertThat(response).isNotNull();
        assertThat(response.id()).isEqualTo(product.getId().id());
        assertThat(response.name()).isEqualTo(name);
        assertThat(response.description()).isEqualTo(description);
        assertThat(response.categoryId()).isEqualTo(smartTvCategory.id());
    }

    @Test
    void toSearchResponseShouldMapSearchProductsResult(){
        CategoryId smartTvCategory = CategoryId.newId();
        List<Product> products = List.of(
                Product.create(
                "Samsung Smart TV OLED",
                        "55 inches OLED",
                        smartTvCategory),
                Product.create(
                        "LG OLED",
                        "65 inches OLED",
                        smartTvCategory)
                );
        SearchProductsResult result = new SearchProductsResult(
                products,
                0,
                10,
                2L);
        SearchProductsResponse response = productRestMapper.toSearchResponse(result);
        assertThat(response).isNotNull();
        assertThat(response.items()).hasSize(2);
        assertThat(response.items().getFirst().name()).isEqualTo("Samsung Smart TV OLED");
        assertThat(response.items().getFirst().description()).isEqualTo("55 inches OLED");
        assertThat(response.items().getFirst().categoryId()).isEqualTo(smartTvCategory.id());
        assertThat(response.items().getLast().name()).isEqualTo("LG OLED");
        assertThat(response.items().getLast().description()).isEqualTo("65 inches OLED");
        assertThat(response.items().getLast().categoryId()).isEqualTo(smartTvCategory.id());
        assertThat(response.page()).isEqualTo(0);
        assertThat(response.pageSize()).isEqualTo(10);
        assertThat(response.totalElements()).isEqualTo(2L);
        assertThat(response.totalPages()).isEqualTo(1);
    }
}