package com.tiangalo.products.application.port.in;

import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.ProductId;

public interface CreateProductUseCase {
    ProductId create(String name, String description, CategoryId categoryId);
}
