package com.tiangalo.products.infrastructure.persistence.adapter;

import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.domain.model.ProductId;
import com.tiangalo.products.infrastructure.persistence.entity.ProductJpaEntity;
import com.tiangalo.products.infrastructure.persistence.mapper.ProductPersistenceMapper;
import com.tiangalo.products.infrastructure.persistence.repository.ProductJpaRepository;

import java.util.Optional;
import java.util.UUID;

public class ProductPersistenceAdapter {

    private final ProductJpaRepository repository;
    private final ProductPersistenceMapper mapper;

    public ProductPersistenceAdapter(
            ProductJpaRepository repository,
            ProductPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public void save(Product product){
        ProductJpaEntity entity = mapper.toJpaEntity(product);
        repository.save(entity);
    }

    public Optional<Product> findById(ProductId productId){
        UUID id = productId.id();
        Optional<ProductJpaEntity> entity = repository.findById(id);
        return entity.map(mapper::toDomain);
    }
}
