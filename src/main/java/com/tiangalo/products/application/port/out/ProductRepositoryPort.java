package com.tiangalo.products.application.port.out;

import com.tiangalo.products.application.query.SearchProductsQuery;
import com.tiangalo.products.application.result.SearchProductsResult;
import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.domain.model.ProductId;

import java.util.Optional;

public interface ProductRepositoryPort {
    void save(Product product);
    Optional<Product> findById(ProductId productId);
    SearchProductsResult search(SearchProductsQuery query);
}
