package com.tiangalo.products.application.service;

import com.tiangalo.products.application.port.in.SearchProductsUseCase;
import com.tiangalo.products.application.port.out.ProductRepositoryPort;
import com.tiangalo.products.application.query.SearchProductsQuery;
import com.tiangalo.products.application.result.SearchProductsResult;

public class SearchProductsService implements SearchProductsUseCase {

    private final ProductRepositoryPort productRepository;

    public SearchProductsService(ProductRepositoryPort productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public SearchProductsResult search(SearchProductsQuery query) {
        return productRepository.search(query);
    }
}
