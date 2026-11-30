package com.tiangalo.products.application.service;

import com.tiangalo.products.application.port.in.CreateProductUseCase;
import com.tiangalo.products.application.port.out.CategoryRepositoryPort;
import com.tiangalo.products.application.port.out.ProductRepositoryPort;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.domain.model.ProductId;

public class CreateProductService implements CreateProductUseCase {

    private final ProductRepositoryPort productRepositoryPort;
    private final CategoryRepositoryPort categoryRepositoryPort;

    public CreateProductService(ProductRepositoryPort productRepositoryPort,
                                CategoryRepositoryPort categoryRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
        this.categoryRepositoryPort = categoryRepositoryPort;
    }

    @Override
    public ProductId create(String name, String description, CategoryId categoryId) {
        Product product = Product.create(name, description, categoryId);
        if(!categoryRepositoryPort.existsById(categoryId)) {
            throw new IllegalArgumentException("Category does not exist");
        }
        productRepositoryPort.save(product);
        return product.getId();
    }
}
