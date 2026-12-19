package com.tiangalo.products.infrastructure.persistence.adapter;

import com.tiangalo.products.application.port.out.ProductRepositoryPort;
import com.tiangalo.products.application.query.SearchProductsQuery;
import com.tiangalo.products.application.result.SearchProductsResult;
import com.tiangalo.products.domain.model.Product;
import com.tiangalo.products.domain.model.ProductId;
import com.tiangalo.products.infrastructure.persistence.entity.ProductJpaEntity;
import com.tiangalo.products.infrastructure.persistence.mapper.ProductPersistenceMapper;
import com.tiangalo.products.infrastructure.persistence.repository.ProductJpaRepository;
import com.tiangalo.products.infrastructure.persistence.specification.ProductSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

import java.util.Optional;
import java.util.UUID;

public class ProductPersistenceAdapter implements ProductRepositoryPort {

    private final ProductJpaRepository repository;
    private final ProductPersistenceMapper mapper;

    public ProductPersistenceAdapter(
            ProductJpaRepository repository,
            ProductPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public void save(Product product){
        ProductJpaEntity entity = mapper.toJpaEntity(product);
        repository.save(entity);
    }

    @Override
    public Optional<Product> findById(ProductId productId){
        UUID id = productId.id();
        Optional<ProductJpaEntity> entity = repository.findById(id);
        return entity.map(mapper::toDomain);
    }

    @Override
    public SearchProductsResult search(SearchProductsQuery query){
        Specification<ProductJpaEntity> specification =
                ProductSpecifications.hasStatus(query.status())
                        .and(ProductSpecifications.hasCategory(query.categoryId()))
                        .and(ProductSpecifications.hasText(query.text()));
        Sort sort = Sort.by("name").ascending()
                .and(Sort.by("id").ascending());
        PageRequest pageRequest = PageRequest.of(query.page(), query.pageSize(), sort);
        Page<ProductJpaEntity> products = repository.findAll(specification, pageRequest);
        return new SearchProductsResult(
                products.getContent().stream().map(mapper::toDomain).toList(),
                products.getNumber(),
                products.getSize(),
                products.getTotalElements()
        );
    }
}
