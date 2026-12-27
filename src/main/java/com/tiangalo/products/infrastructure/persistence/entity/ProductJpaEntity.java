package com.tiangalo.products.infrastructure.persistence.entity;

import com.tiangalo.products.domain.model.ProductStatus;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "products")
public class ProductJpaEntity {

    @Id
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "category_id", nullable = false)
    private UUID categoryId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 8)
    private ProductStatus status;

    protected ProductJpaEntity() {}

    public ProductJpaEntity(
            UUID id,
            String name,
            String description,
            UUID categoryId,
            ProductStatus status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.categoryId = categoryId;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public UUID getCategoryId() {
        return categoryId;
    }

    public ProductStatus getStatus() {
        return status;
    }
}
