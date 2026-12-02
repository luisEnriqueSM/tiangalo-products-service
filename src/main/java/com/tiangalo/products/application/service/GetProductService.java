package com.tiangalo.products.application.service;

import com.tiangalo.products.application.port.in.GetProductUseCase;
import com.tiangalo.products.application.port.out.ProductRepositoryPort;
import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.domain.model.ProductId;

import java.util.Optional;

public class GetProductService implements GetProductUseCase {

    private final ProductRepositoryPort productRepositoryPort;

    public GetProductService(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public Optional<Product> findById(ProductId productId) {
        return productRepositoryPort.findById(productId);
    }
}
