package com.tiangalo.products.infrastructure.rest.controller;

import com.tiangalo.products.application.port.in.SearchProductsUseCase;
import com.tiangalo.products.application.query.SearchProductsQuery;
import com.tiangalo.products.application.result.SearchProductsResult;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.domain.model.ProductStatus;
import com.tiangalo.products.infrastructure.config.ProductRestConfiguration;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.*;

@Import(ProductRestConfiguration.class)
@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SearchProductsUseCase searchProductsUseCase;

    @Test
    void searchShouldReturnSearchProductsResponse() throws Exception {
        UUID smartTvCategoryId = UUID.randomUUID();
        SearchProductsQuery query = new SearchProductsQuery(
                "OLED",
                null,
                ProductStatus.ACTIVE,
                0,
                10
        );
        List<Product> items = Arrays.asList(
                Product.create(
                        "Samsung Smart TV  OLED",
                        "55 inches OLED",
                        new CategoryId(smartTvCategoryId)
                ),
                Product.create(
                        "LG Smart TV OLED",
                        "65 inches OLED",
                        new CategoryId(smartTvCategoryId)
                ));
        SearchProductsResult result = new SearchProductsResult(
                items,
                0,
                10,
                2L
        );
        when(searchProductsUseCase.search(query)).thenReturn(result);
        mockMvc.perform(get("/api/v1/products")
                        .param("text", "OLED")
                        .param("page", "0")
                        .param("pageSize", "10"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items.length()").value(2))
                .andExpect(jsonPath("$.items[0].name")
                        .value("Samsung Smart TV  OLED"))
                .andExpect(jsonPath("$.items[1].name")
                        .value("LG Smart TV OLED"))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.pageSize").value(10))
                .andExpect(jsonPath("$.totalElements").value(2))
                .andExpect(jsonPath("$.totalPages").value(1))
                .andReturn();
        verify(searchProductsUseCase).search(query);
    }

    @Test
    void searchShouldReturnBadRequestWhenPageIsNegative() throws Exception {
        mockMvc.perform(get("/api/v1/products")
                        .param("text", "OLED")
                        .param("page", "-1")
                        .param("pageSize", "50"))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(content().string("page must be greater than or equal to 0"));
        verifyNoInteractions(searchProductsUseCase);
    }

    @Test
    void searchShouldReturnBadRequestWhenPageSizeExceedsMaximum() throws Exception {
        mockMvc.perform(get("/api/v1/products")
                        .param("text", "OLED")
                        .param("page", "0")
                        .param("pageSize", "100"))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(content().string("pageSize must be at most 50"));
        verifyNoInteractions(searchProductsUseCase);
    }

    @Test
    void searchShouldReturnEmptyResultsWhenNoProductsMatch() throws Exception {
        SearchProductsQuery query = new SearchProductsQuery(
                "Play 5",
                null,
                ProductStatus.ACTIVE,
                0,
                10
        );
        SearchProductsResult result = new SearchProductsResult(
                List.of(),
                0,
                10,
                0
        );
        when(searchProductsUseCase.search(query)).thenReturn(result);
        mockMvc.perform(get("/api/v1/products")
                        .param("text", "Play 5")
                        .param("page", "0")
                        .param("pageSize", "10"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items.length()").value(0))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.pageSize").value(10))
                .andExpect(jsonPath("$.totalElements").value(0))
                .andExpect(jsonPath("$.totalPages").value(0))
                .andReturn();
        verify(searchProductsUseCase).search(query);
    }
}