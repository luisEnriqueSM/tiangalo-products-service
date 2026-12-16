package com.tiangalo.products.domain.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertNotSame;


public class ProductTest {

    @Test
    void createShouldReturnDraftProduct(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        assertThat(product).isNotNull();
        assertThat(product.getId()).isNotNull();
        assertThat(product.getName()).isEqualTo(name);
        assertThat(product.getDescription()).isEqualTo(description);
        assertThat(product.getCategoryId()).isEqualTo(categoryId);
        assertThat(product.getStatus()).isEqualTo(ProductStatus.DRAFT);
    }

    @Test
    void createShouldRejectBlankName(){
        String name = "";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.create(name, description, categoryId))
                .hasMessage("name is required");
    }

    @Test
    void createShouldRejectNullName(){
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.create(null, description, categoryId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("name is required");
    }

    @Test
    void createShouldRejectSpaceName(){
        String name = "     ";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.create(name, description, categoryId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("name is required");
    }

    @Test
    void createShouldRejectBlankDescription(){
        String name = "Smart TV";
        String description = "";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.create(name, description, categoryId))
                .hasMessage("description is required");
    }

    @Test
    void createShouldRejectNullDescription(){
        String name = "Smart TV";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.create(name, null, categoryId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("description is required");
    }

    @Test
    void createShouldRejectSpaceDescription(){
        String name = "Smart TV";
        String description = "    ";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.create(name, description, categoryId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("description is required");
    }

    @Test
    void createShouldRejectNullCategoryId(){
        String name = "Smart TV";
        String description = "55 inches TV";

        assertThatThrownBy(() -> Product.create(name, description, null))
                .hasMessage("CategoryId is required");
    }

    @Test
    void createShouldCreateDifferentInstance(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();

        Product first = Product.create(name, description, categoryId);
        Product second = Product.create(name, description, categoryId);

        assertThat(first).isNotNull();
        assertThat(second).isNotNull();
        assertNotSame(first, second);
        assertThat(first.getId()).isNotEqualTo(second.getId());
    }

    @Test
    void renameShouldUpdateName(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);
        ProductId productId = product.getId();

        String newName = "Samsung Smart TV";
        product.rename(newName);

        assertThat(product).isNotNull();
        assertThat(product.getId()).isEqualTo(productId);
        assertThat(product.getName()).isEqualTo(newName);
        assertThat(product.getDescription()).isEqualTo(description);
        assertThat(product.getCategoryId()).isEqualTo(categoryId);
        assertThat(product.getStatus()).isEqualTo(ProductStatus.DRAFT);
    }

    @Test
    void renameShouldRejectNullName(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        assertThatThrownBy(() -> product.rename(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("name is required");
    }

    @Test
    void renameShouldRejectBlankName(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        assertThatThrownBy(() -> product.rename(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("name is required");
    }

    @Test
    void renameShouldRejectWhitespaceName(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        assertThatThrownBy(() -> product.rename(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("name is required");
    }

    @Test
    void renameShouldPreserveNameOnFailure(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        assertThatThrownBy(() -> product.rename(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("name is required");

        assertThat(product.getName()).isEqualTo(name);
    }

    @Test
    void renameShouldIgnoreSameName(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        product.rename(name);
        assertThat(product.getName()).isEqualTo(name);
    }

    @Test
    void changeDescriptionShouldChangeDescription(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);
        ProductId productId = product.getId();

        String newDescription = "66 inches TV";
        product.changeDescription(newDescription);

        assertThat(product).isNotNull();
        assertThat(product.getId()).isEqualTo(productId);
        assertThat(product.getName()).isEqualTo(name);
        assertThat(product.getDescription()).isEqualTo(newDescription);
        assertThat(product.getCategoryId()).isEqualTo(categoryId);
        assertThat(product.getStatus()).isEqualTo(ProductStatus.DRAFT);
    }

    @Test
    void changeDescriptionShouldRejectNullDescription(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        assertThatThrownBy(() -> product.changeDescription(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("description is required");
    }

    @Test
    void changeDescriptionShouldRejectBlankDescription(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        assertThatThrownBy(() -> product.changeDescription(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("description is required");
    }

    @Test
    void changeDescriptionShouldRejectWhitespaceDescription(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        assertThatThrownBy(() -> product.changeDescription("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("description is required");
    }

    @Test
    void changeDescriptionShouldPreserveDescriptionOnFailure(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        assertThatThrownBy(() -> product.changeDescription(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("description is required");

        assertThat(product.getDescription()).isEqualTo(description);
    }

    @Test
    void changeDescriptionShouldIgnoreSameDescription(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        product.changeDescription(description);
        assertThat(product.getDescription()).isEqualTo(description);
    }

    @Test
    void activateShouldActivateDraftProduct(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        product.activate();
        assertThat(product.getStatus()).isEqualTo(ProductStatus.ACTIVE);
    }

    @Test
    void activateShouldReactivateInactiveProduct(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        product.activate();
        assertThat(product.getStatus()).isEqualTo(ProductStatus.ACTIVE);

        product.deactivate();
        assertThat(product.getStatus()).isEqualTo(ProductStatus.INACTIVE);

        product.activate();
        assertThat(product.getStatus()).isEqualTo(ProductStatus.ACTIVE);
    }

    @Test
    void activateShouldNotDoAnythingForActiveProduct(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        product.activate();
        assertThat(product.getStatus()).isEqualTo(ProductStatus.ACTIVE);

        product.activate();
        assertThat(product.getStatus()).isEqualTo(ProductStatus.ACTIVE);
    }

    @Test
    void deactivateShouldDeactivateActiveProduct(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        product.activate();
        assertThat(product.getStatus()).isEqualTo(ProductStatus.ACTIVE);

        product.deactivate();
        assertThat(product.getStatus()).isEqualTo(ProductStatus.INACTIVE);
    }

    @Test
    void deactivateShouldNotDoAnythingForInactiveProduct(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        product.activate();
        assertThat(product.getStatus()).isEqualTo(ProductStatus.ACTIVE);

        product.deactivate();
        assertThat(product.getStatus()).isEqualTo(ProductStatus.INACTIVE);

        product.deactivate();
        assertThat(product.getStatus()).isEqualTo(ProductStatus.INACTIVE);
    }

    @Test
    void deactivateShouldRejectDraftProduct(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.create(name, description, categoryId);

        assertThatThrownBy(() -> product.deactivate())
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Cannot deactivate this product");
        assertThat(product.getStatus()).isEqualTo(ProductStatus.DRAFT);
    }

    @Test
    void restoreShouldRestoreActiveProduct(){
        ProductId productId = ProductId.newId();
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.restore(
                productId,
                name,
                description,
                categoryId,
                ProductStatus.ACTIVE
        );
        assertThat(product).isNotNull();
        assertThat(product.getId()).isEqualTo(productId);
        assertThat(product.getName()).isEqualTo(name);
        assertThat(product.getDescription()).isEqualTo(description);
        assertThat(product.getCategoryId()).isEqualTo(categoryId);
        assertThat(product.getStatus()).isEqualTo(ProductStatus.ACTIVE);
    }

    @Test
    void restoreShouldRestoreInactiveProduct(){
        ProductId productId = ProductId.newId();
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.restore(
                productId,
                name,
                description,
                categoryId,
                ProductStatus.INACTIVE
        );
        assertThat(product).isNotNull();
        assertThat(product.getId()).isEqualTo(productId);
        assertThat(product.getName()).isEqualTo(name);
        assertThat(product.getDescription()).isEqualTo(description);
        assertThat(product.getCategoryId()).isEqualTo(categoryId);
        assertThat(product.getStatus()).isEqualTo(ProductStatus.INACTIVE);
    }

    @Test
    void restoreShouldRestoreDraftProduct(){
        ProductId productId = ProductId.newId();
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        Product product = Product.restore(
                productId,
                name,
                description,
                categoryId,
                ProductStatus.DRAFT
        );
        assertThat(product).isNotNull();
        assertThat(product.getId()).isEqualTo(productId);
        assertThat(product.getName()).isEqualTo(name);
        assertThat(product.getDescription()).isEqualTo(description);
        assertThat(product.getCategoryId()).isEqualTo(categoryId);
        assertThat(product.getStatus()).isEqualTo(ProductStatus.DRAFT);
    }

    @Test
    void restoreShouldRejectNullProductId(){
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.restore(
                null,
                name,
                description,
                categoryId,
                ProductStatus.ACTIVE))
                .hasMessage("ProductId is required");
    }

    @Test
    void restoreShouldRejectBlankName(){
        ProductId productId = ProductId.newId();
        String name = "";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.restore(
                productId,
                name,
                description,
                categoryId,
                ProductStatus.ACTIVE))
                .hasMessage("name is required");
    }

    @Test
    void restoreShouldRejectNullName(){
        ProductId productId = ProductId.newId();
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.restore(
                productId,
                null,
                description,
                categoryId,
                ProductStatus.ACTIVE))
                .hasMessage("name is required");
    }

    @Test
    void restoreShouldRejectSpaceName(){
        ProductId productId = ProductId.newId();
        String name = "     ";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.restore(
                productId,
                name,
                description,
                categoryId,
                ProductStatus.ACTIVE))
                .hasMessage("name is required");
    }

    @Test
    void restoreShouldRejectBlankDescription(){
        ProductId productId = ProductId.newId();
        String name = "Smart TV";
        String description = "";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.restore(
                productId,
                name,
                description,
                categoryId,
                ProductStatus.ACTIVE))
                .hasMessage("description is required");
    }

    @Test
    void restoreShouldRejectNullDescription(){
        ProductId productId = ProductId.newId();
        String name = "Smart TV";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.restore(
                productId,
                name,
                null,
                categoryId,
                ProductStatus.ACTIVE))
                .hasMessage("description is required");
    }

    @Test
    void restoreShouldRejectSpaceDescription(){
        ProductId productId = ProductId.newId();
        String name = "Smart TV";
        String description = "     ";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.restore(
                productId,
                name,
                description,
                categoryId,
                ProductStatus.ACTIVE))
                .hasMessage("description is required");
    }

    @Test
    void restoreShouldRejectNullCategoryId(){
        ProductId productId = ProductId.newId();
        String name = "Smart TV";
        String description = "55 inches TV";
        assertThatThrownBy(() -> Product.restore(
                productId,
                name,
                description,
                null,
                ProductStatus.ACTIVE))
                .hasMessage("CategoryId is required");
    }

    @Test
    void restoreShouldRejectNullProductStatus(){
        ProductId productId = ProductId.newId();
        String name = "Smart TV";
        String description = "55 inches TV";
        CategoryId categoryId = CategoryId.newId();
        assertThatThrownBy(() -> Product.restore(
                productId,
                name,
                description,
                categoryId,
                null))
                .hasMessage("ProductStatus is required");
    }
}
