package com.tiangalo.products.infrastructure.rest.controller;

import com.tiangalo.products.application.port.in.SearchProductsUseCase;
import com.tiangalo.products.application.query.SearchProductsQuery;
import com.tiangalo.products.application.result.SearchProductsResult;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.ProductStatus;
import com.tiangalo.products.infrastructure.rest.dto.SearchProductsResponse;
import com.tiangalo.products.infrastructure.rest.mapper.ProductRestMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final SearchProductsUseCase searchProductsUseCase;
    private final ProductRestMapper productRestMapper;

    public ProductController(
            SearchProductsUseCase searchProductsUseCase,
            ProductRestMapper productRestMapper) {
        this.searchProductsUseCase = searchProductsUseCase;
        this.productRestMapper = productRestMapper;
    }

    @GetMapping
    public SearchProductsResponse search(
            @RequestParam(required = false) String text,
            @RequestParam(required = false)UUID categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int pageSize){
        SearchProductsQuery query = new SearchProductsQuery(
                text,
                categoryId == null ? null : new CategoryId(categoryId),
                ProductStatus.ACTIVE,
                page,
                pageSize
        );
        SearchProductsResult result = searchProductsUseCase.search(query);
        return productRestMapper.toSearchResponse(result);
    }
}