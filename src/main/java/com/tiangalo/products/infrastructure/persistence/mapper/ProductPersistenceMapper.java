package com.tiangalo.products.infrastructure.persistence.mapper;

import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.domain.model.ProductId;
import com.tiangalo.products.infrastructure.persistence.entity.ProductJpaEntity;

public class ProductPersistenceMapper {

    public Product toDomain(ProductJpaEntity entity){
        ProductId productId = new ProductId(entity.getId());
        CategoryId categoryId = new CategoryId(entity.getCategoryId());
        return Product.restore(
                productId,
                entity.getName(),
                entity.getDescription(),
                categoryId,
                entity.getStatus()
        );
    }

    public ProductJpaEntity toJpaEntity(Product product){
        return new ProductJpaEntity(
                product.getId().id(),
                product.getName(),
                product.getDescription(),
                product.getCategoryId().uuid(),
                product.getStatus()
        );
    }
}
