package com.tiangalo.products.application.port.out;

import com.tiangalo.products.domain.model.Product;

public interface ProductRepositoryPort {
    void save(Product product);
}
