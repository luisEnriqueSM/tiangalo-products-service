package com.tiangalo.products.infrastructure.persistence.specification;

import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.ProductStatus;
import com.tiangalo.products.infrastructure.persistence.entity.ProductJpaEntity;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;

import java.util.Locale;

public class ProductSpecifications {
    public static Specification<ProductJpaEntity> hasStatus(ProductStatus status) {
        return (root, criteriaQuery, criteriaBuilder) -> {
            if (status == null) {
                return null;
            }
            return criteriaBuilder.equal(root.get("status"), status);
        };
    }

    public static Specification<ProductJpaEntity> hasCategory(CategoryId categoryId) {
        return ((root, query, criteriaBuilder) -> {
            if (categoryId == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("categoryId"), categoryId.id());
        });
    }

    public static Specification<ProductJpaEntity> hasText(String text) {
        return ((root, criteriaQuery, criteriaBuilder) -> {
            if(text == null || text.isBlank()){
                return criteriaBuilder.conjunction();
            }
            String pattern = "%" + text.strip().toLowerCase(Locale.ROOT) + "%";

            Predicate name = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("name")), pattern);
            Predicate description = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("description")), pattern
            );
            return criteriaBuilder.or(name, description);
        });
    }
}