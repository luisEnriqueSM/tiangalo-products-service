package com.tiangalo.products.infrastructure.persistence.specification;

import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.ProductStatus;
import com.tiangalo.products.infrastructure.persistence.entity.ProductJpaEntity;
import com.tiangalo.products.infrastructure.persistence.repository.ProductJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
public class ProductSpecificationsTest {

    @Autowired
    private ProductJpaRepository repository;
    private UUID smartTvCategoryId;
    private UUID gammingCategoryId;

    @BeforeEach
    public void setup() {
        smartTvCategoryId = UUID.randomUUID();
        gammingCategoryId = UUID.randomUUID();
        this.repository.saveAll(List.of(
                new ProductJpaEntity(
                        UUID.randomUUID(),
                        "Samsung Smart TV OLED",
                        "55 inch OLED",
                        smartTvCategoryId,
                        ProductStatus.ACTIVE),
                new ProductJpaEntity(
                        UUID.randomUUID(),
                        "Samsung Smart TV NANO",
                        "48 inch NANO",
                        smartTvCategoryId,
                        ProductStatus.DRAFT
                ),
                new ProductJpaEntity(
                        UUID.randomUUID(),
                        "Samsung Smar TV LED",
                        "65 inch LED",
                        smartTvCategoryId,
                        ProductStatus.INACTIVE
                ),
                new ProductJpaEntity(
                        UUID.randomUUID(),
                        "LG OLED",
                        "55 inch OLED",
                        smartTvCategoryId,
                        ProductStatus.ACTIVE
                ),
                new ProductJpaEntity(
                        UUID.randomUUID(),
                        "PlayStation 5",
                        "Video Game console",
                        gammingCategoryId,
                        ProductStatus.ACTIVE
                )
        ));
    }

    @Test
    void hasStatusShouldReturnOnlyActiveProducts(){
        Specification<ProductJpaEntity> specification =
                ProductSpecifications.hasStatus(ProductStatus.ACTIVE);
        List<ProductJpaEntity> products = repository.findAll(specification);
        assertThat(products).isNotNull();
        assertThat(products)
                .hasSize(3)
                .allMatch(product ->
                        product.getStatus() == ProductStatus.ACTIVE)
                .extracting(ProductJpaEntity::getName)
                .containsExactlyInAnyOrder(
                        "Samsung Smart TV OLED",
                        "LG OLED",
                        "PlayStation 5"
                );
    }

    @Test
    void hasCategoryShouldReturnOnlyProductsFromCategory(){
        Specification<ProductJpaEntity> specification =
                ProductSpecifications.hasCategory(new CategoryId(smartTvCategoryId));
        List<ProductJpaEntity> products = repository.findAll(specification);
        assertThat(products).isNotNull();
        assertThat(products)
                .hasSize(4)
                .allMatch(product ->
                        product.getCategoryId().equals(smartTvCategoryId));
    }

    @Test
    void hasStatusAndCategoryShouldReturnOnlyActiveSmartTvs(){
        Specification<ProductJpaEntity> specification =
                ProductSpecifications.hasStatus(ProductStatus.ACTIVE)
                        .and(ProductSpecifications.hasCategory(new CategoryId(smartTvCategoryId)));
        List<ProductJpaEntity> products = repository.findAll(specification);
        assertThat(products).isNotNull();
        assertThat(products)
                .hasSize(2)
                .allMatch(product ->
                        product.getCategoryId().equals(smartTvCategoryId))
                .allMatch(product ->
                        product.getStatus() == ProductStatus.ACTIVE)
                .extracting(ProductJpaEntity::getName)
                .containsExactlyInAnyOrder(
                        "Samsung Smart TV OLED",
                        "LG OLED"
                );
    }

    @Test
    void hasCategoryShouldReturnAllProductsWhenCategoryIsNull(){
        Specification<ProductJpaEntity> specification =
                ProductSpecifications.hasCategory(null);
        List<ProductJpaEntity> products = repository.findAll(specification);
        assertThat(products).isNotNull();
        assertThat(products)
                .hasSize(5)
                .extracting(ProductJpaEntity::getName)
                .containsExactlyInAnyOrder(
                        "Samsung Smart TV OLED",
                        "Samsung Smart TV NANO",
                        "Samsung Smar TV LED",
                        "LG OLED",
                        "PlayStation 5"
                );
    }

    @Test
    void hasTextShouldFindProductsIgnoringCase(){
        Specification<ProductJpaEntity> specification =
                ProductSpecifications.hasText("OLED");
        List<ProductJpaEntity> products = repository.findAll(specification);
        assertThat(products).isNotNull();
        assertThat(products)
                .hasSize(2)
                .extracting(ProductJpaEntity::getName)
                .containsExactlyInAnyOrder(
                        "Samsung Smart TV OLED",
                        "LG OLED"
                );
    }

    @Test
    void hasTextShouldFindProductsByDescription(){
        Specification<ProductJpaEntity> specification =
                ProductSpecifications.hasText("55 inch");
        List<ProductJpaEntity> products = repository.findAll(specification);
        assertThat(products).isNotNull();
        assertThat(products)
                .hasSize(2)
                .extracting(ProductJpaEntity::getDescription)
                .containsExactlyInAnyOrder(
                        "55 inch OLED",
                        "55 inch OLED"
                );
        assertThat(products)
                .hasSize(2)
                .extracting(ProductJpaEntity::getName)
                .containsExactlyInAnyOrder(
                        "Samsung Smart TV OLED",
                        "LG OLED"
                );
    }

    @Test
    void hasTextShouldReturnAllProductsWhenTextIsBlank(){
        Specification<ProductJpaEntity> specification =
                ProductSpecifications.hasText("    ");
        List<ProductJpaEntity> products = repository.findAll(specification);
        assertThat(products).isNotNull();
        assertThat(products)
                .hasSize(5)
                .extracting(ProductJpaEntity::getName)
                .containsExactlyInAnyOrder(
                        "Samsung Smart TV OLED",
                        "Samsung Smart TV NANO",
                        "Samsung Smar TV LED",
                        "LG OLED",
                        "PlayStation 5"
                );
    }

    @Test
    void hasTextAndCategoryAndStatusShouldReturnMatchingProducts(){
        Specification<ProductJpaEntity> specification =
                ProductSpecifications.hasStatus(ProductStatus.ACTIVE)
                        .and(ProductSpecifications.hasCategory(new CategoryId(smartTvCategoryId)))
                        .and(ProductSpecifications.hasText("Samsung"));
        List<ProductJpaEntity> products = repository.findAll(specification);
        assertThat(products).isNotNull();
        assertThat(products)
                .hasSize(1)
                .extracting(ProductJpaEntity::getName)
                .containsExactlyInAnyOrder(
                        "Samsung Smart TV OLED"
                );
    }

    @Test
    void shouldReturnPaginatedActiveProducts(){
        PageRequest pageRequest = PageRequest.of(0, 2, Sort.by("name").ascending());
        Specification<ProductJpaEntity> specification =
                ProductSpecifications.hasStatus(ProductStatus.ACTIVE);
        Page<ProductJpaEntity> products = repository.findAll(specification, pageRequest);
        assertThat(products).isNotNull();
        assertThat(products.getTotalElements()).isEqualTo(3);
        assertThat(products.getTotalPages()).isEqualTo(2);
        assertThat(products.getNumber()).isEqualTo(0);
        assertThat(products.getNumberOfElements()).isEqualTo(2);
        assertThat(products.getContent())
                .extracting(ProductJpaEntity::getName)
                .containsExactly(
                        "LG OLED",
                        "PlayStation 5"
                );
        assertThat(products.isFirst()).isTrue();
        assertThat(products.isLast()).isFalse();
    }

    @Test
    void shouldReturnSecondPageOfActiveProducts(){
        PageRequest pageRequest = PageRequest.of(1, 2, Sort.by("name").ascending());
        Specification<ProductJpaEntity> specification =
                ProductSpecifications.hasStatus(ProductStatus.ACTIVE);
        Page<ProductJpaEntity> products = repository.findAll(specification, pageRequest);
        assertThat(products).isNotNull();
        assertThat(products.getTotalElements()).isEqualTo(3);
        assertThat(products.getTotalPages()).isEqualTo(2);
        assertThat(products.getNumber()).isEqualTo(1);
        assertThat(products.getNumberOfElements()).isEqualTo(1);
        assertThat(products.getContent())
                .extracting(ProductJpaEntity::getName)
                .containsExactly(
                        "Samsung Smart TV OLED"
                );
        assertThat(products.isFirst()).isFalse();
        assertThat(products.isLast()).isTrue();
    }
}