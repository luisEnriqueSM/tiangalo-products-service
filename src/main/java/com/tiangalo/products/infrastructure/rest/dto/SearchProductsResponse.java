package com.tiangalo.products.infrastructure.rest.dto;

import java.util.List;

public record SearchProductsResponse(
        List<ProductResponse> items,
        int page,
        int pageSize,
        long totalElements,
        int totalPages) {
}