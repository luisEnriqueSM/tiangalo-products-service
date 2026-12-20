package com.tiangalo.products.application.query;
import com.tiangalo.products.application.exception.InvalidSearchQueryException;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.ProductStatus;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class SearchProductsQueryTest {

    @Test
    void shouldCreateSearchProductsQueryWithValidValues() {
        String text = "Samsung";
        CategoryId categoryId = CategoryId.newId();
        ProductStatus status = ProductStatus.ACTIVE;
        Integer page = 1;
        Integer pageSize = 10;
        SearchProductsQuery query = new SearchProductsQuery(text, categoryId, status, page, pageSize);
        assertThat(query).isNotNull();
        assertThat(query.text()).isEqualTo(text);
        assertThat(query.categoryId()).isEqualTo(categoryId);
        assertThat(query.status()).isEqualTo(status);
        assertThat(query.page()).isEqualTo(page);
        assertThat(query.pageSize()).isEqualTo(pageSize);
    }

    @Test
    void shouldThrowExceptionWhenPageIsLessThanZero() {
        String text = "Samsung";
        CategoryId categoryId = CategoryId.newId();
        ProductStatus status = ProductStatus.ACTIVE;
        Integer page = -1;
        Integer pageSize = 10;
        assertThatThrownBy(() -> new SearchProductsQuery(text, categoryId, status, page, pageSize))
                .isInstanceOf(InvalidSearchQueryException.class)
                .hasMessage("page must be greater than or equal to 0");
    }

    @Test
    void shouldThrowExceptionWhenPageSizeIsEqualToZero() {
        String text = "Samsung";
        CategoryId categoryId = CategoryId.newId();
        ProductStatus status = ProductStatus.ACTIVE;
        Integer page = 1;
        Integer pageSize = 0;
        assertThatThrownBy(() -> new SearchProductsQuery(text, categoryId, status, page, pageSize))
                .isInstanceOf(InvalidSearchQueryException.class)
                .hasMessage("pageSize must be greater than 0");
    }

    @Test
    void shouldThrowExceptionWhenSizeIsGreaterThanFifty() {
        String text = "Samsung";
        CategoryId categoryId = CategoryId.newId();
        ProductStatus status = ProductStatus.ACTIVE;
        Integer page = 1;
        Integer pageSize = 51;
        assertThatThrownBy(() -> new SearchProductsQuery(text, categoryId, status, page, pageSize))
                .isInstanceOf(InvalidSearchQueryException.class)
                .hasMessage("pageSize must be at most 50");
    }

    @Test
    void shouldThrowExceptionWhenProductStatusIsNull() {
        String text = "Samsung";
        CategoryId categoryId = CategoryId.newId();
        Integer page = 1;
        Integer pageSize = 10;
        assertThatThrownBy(() -> new SearchProductsQuery(text, categoryId, null, page, pageSize))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("status must not be null");
    }

    @Test
    void shouldCreateProductQueryWithCategoryIdIsNull() {
        String text = "Samsung";
        ProductStatus status = ProductStatus.ACTIVE;
        Integer page = 1;
        Integer pageSize = 10;
        SearchProductsQuery query = new SearchProductsQuery(text, null, status, page, pageSize);
        assertThat(query).isNotNull();
        assertThat(query.text()).isEqualTo(text);
        assertThat(query.categoryId()).isNull();
        assertThat(query.status()).isEqualTo(status);
        assertThat(query.page()).isEqualTo(page);
        assertThat(query.pageSize()).isEqualTo(pageSize);
    }

    @Test
    void shouldCreateProductQueryWithTextIsNull(){
        CategoryId categoryId = CategoryId.newId();
        ProductStatus status = ProductStatus.ACTIVE;
        Integer page = 1;
        Integer pageSize = 10;
        SearchProductsQuery query = new SearchProductsQuery(null, categoryId, status, page, pageSize);
        assertThat(query).isNotNull();
        assertThat(query.text()).isNull();
        assertThat(query.categoryId()).isEqualTo(categoryId);
        assertThat(query.status()).isEqualTo(status);
        assertThat(query.page()).isEqualTo(page);
        assertThat(query.pageSize()).isEqualTo(pageSize);
    }

    @Test
    void shouldCreateProductQueryWithTextIsBlank(){
        String text = " ";
        CategoryId categoryId = CategoryId.newId();
        ProductStatus status = ProductStatus.ACTIVE;
        Integer page = 1;
        Integer pageSize = 10;
        SearchProductsQuery query = new SearchProductsQuery(text, categoryId, status, page, pageSize);
        assertThat(query).isNotNull();
        assertThat(query.text()).isNull();
        assertThat(query.categoryId()).isEqualTo(categoryId);
        assertThat(query.status()).isEqualTo(status);
        assertThat(query.page()).isEqualTo(page);
        assertThat(query.pageSize()).isEqualTo(pageSize);
    }

    @Test
    void shouldCreateProductQueryWithTextHasWithSpace(){
        String text = " Samsung       ";
        CategoryId categoryId = CategoryId.newId();
        ProductStatus status = ProductStatus.ACTIVE;
        Integer page = 1;
        Integer pageSize = 10;
        SearchProductsQuery query = new SearchProductsQuery(text, categoryId, status, page, pageSize);
        assertThat(query).isNotNull();
        assertThat(query.text()).isEqualTo("Samsung");
        assertThat(query.categoryId()).isEqualTo(categoryId);
        assertThat(query.status()).isEqualTo(status);
        assertThat(query.page()).isEqualTo(page);
        assertThat(query.pageSize()).isEqualTo(pageSize);
    }

    @Test
    void shouldCreateSearchProductsQueryWithValidPage(){
        String text = "Samsung";
        CategoryId categoryId = CategoryId.newId();
        ProductStatus status = ProductStatus.ACTIVE;
        Integer page = 0;
        Integer pageSize = 10;
        SearchProductsQuery query = new SearchProductsQuery(text, categoryId, status, page, pageSize);
        assertThat(query).isNotNull();
        assertThat(query.text()).isEqualTo(text);
        assertThat(query.categoryId()).isEqualTo(categoryId);
        assertThat(query.status()).isEqualTo(status);
        assertThat(query.page()).isEqualTo(page);
        assertThat(query.pageSize()).isEqualTo(pageSize);
    }

    @Test
    void shouldCreateSearchProductsQueryWithValidPageSize(){
        String text = "Samsung";
        CategoryId categoryId = CategoryId.newId();
        ProductStatus status = ProductStatus.ACTIVE;
        Integer page = 1;
        Integer pageSize = 50;
        SearchProductsQuery query = new SearchProductsQuery(text, categoryId, status, page, pageSize);
        assertThat(query).isNotNull();
        assertThat(query.text()).isEqualTo(text);
        assertThat(query.categoryId()).isEqualTo(categoryId);
        assertThat(query.status()).isEqualTo(status);
        assertThat(query.page()).isEqualTo(page);
        assertThat(query.pageSize()).isEqualTo(pageSize);
    }
}
