package com.tiangalo.products.infrastructure.rest.mapper;

import com.tiangalo.products.application.result.SearchProductsResult;
import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.infrastructure.rest.dto.ProductResponse;
import com.tiangalo.products.infrastructure.rest.dto.SearchProductsResponse;

public class ProductRestMapper {

    public ProductResponse toResponse(Product product){
        return new ProductResponse(
                product.getId().id(),
                product.getName(),
                product.getDescription(),
                product.getCategoryId().id()
        );
    }

    public SearchProductsResponse toSearchResponse(
            SearchProductsResult searchProductsResult){
        return new SearchProductsResponse(
                searchProductsResult.items()
                        .stream()
                        .map(this::toResponse)
                        .toList(),
                searchProductsResult.page(),
                searchProductsResult.pageSize(),
                searchProductsResult.totalElements(),
                searchProductsResult.totalPages()
        );
    }
}