package com.tiangalo.products.application.query;

import com.tiangalo.products.application.exception.InvalidSearchQueryException;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.ProductStatus;

import java.util.Objects;

public record SearchProductsQuery(String text, CategoryId categoryId, ProductStatus status, Integer page, Integer pageSize) {
    public SearchProductsQuery {
        Objects.requireNonNull(status, "status must not be null");
        if(text == null || text.isBlank()) {
            text = null;
        } else {
            text = text.strip();
        }
        if(page == null || page < 0) {
            throw new InvalidSearchQueryException("page must be greater than or equal to 0");
        }
        if(pageSize == null || pageSize <= 0) {
            throw new InvalidSearchQueryException("pageSize must be greater than 0");
        }
        if(pageSize > 50) {
            throw new InvalidSearchQueryException("pageSize must be at most 50");
        }
    }
}
