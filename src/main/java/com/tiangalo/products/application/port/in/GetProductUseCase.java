package com.tiangalo.products.application.port.in;

import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.domain.model.ProductId;

import java.util.Optional;

public interface GetProductUseCase {
    Optional<Product> findById(ProductId productId);
}
