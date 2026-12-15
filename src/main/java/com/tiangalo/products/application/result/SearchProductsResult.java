package com.tiangalo.products.application.result;

import com.tiangalo.products.domain.model.Product;

import java.util.List;

public record SearchProductsResult(
        List<Product> items,
        int page,
        int pageSize,
        long totalElements
) {
    public SearchProductsResult {
        if(items == null) {
            throw new IllegalArgumentException("items cannot be null");
        }
        if(page < 0){
            throw new IllegalArgumentException("page must be greater than or equal to 0");
        }
        if(pageSize <= 0 || pageSize > 50) {
            throw new IllegalArgumentException("pageSize must be between 1 and 50");
        }
        if(totalElements < 0) {
            throw new IllegalArgumentException("totalElements must be greater than or equal to 0");
        }
        if(items.size() > pageSize) {
            throw new IllegalArgumentException("items size must not exceed pageSize");
        }
        if(items.size() > totalElements) {
            throw new IllegalArgumentException("items size must not be greater than totalElements");
        }
        items = List.copyOf(items);
    }

    public int totalPages(){
        if (totalElements % pageSize != 0) {
            return Math.toIntExact(totalElements / pageSize + 1);
        }
        return Math.toIntExact(totalElements / pageSize);
    }
}
