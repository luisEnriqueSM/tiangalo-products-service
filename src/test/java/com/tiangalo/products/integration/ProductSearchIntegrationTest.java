package com.tiangalo.products.integration;

import com.tiangalo.products.application.port.out.ProductRepositoryPort;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.domain.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@ActiveProfiles("test")
public class ProductSearchIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProductRepositoryPort productRepositoryPort;

    @BeforeEach
    public void setup() {
        CategoryId smarTVCategory = CategoryId.newId();
        Product product1 = Product.create(
                "Samsung Smart TV OLED",
                "55 inches OLED",
                smarTVCategory
        );
        Product product2 = Product.create(
                "LG OLED 65\"",
                "65 inches OLED",
                smarTVCategory
        );
        Product product3 = Product.create(
                "Sony LED 55\"",
                "55 inches LED",
                smarTVCategory
        );
        product1.activate();
        product2.activate();
        product2.deactivate();
        product3.activate();
        productRepositoryPort.save(product1);
        productRepositoryPort.save(product2);
        productRepositoryPort.save(product3);
    }

    @Test
    void searchShouldReturnOnlyActiveProductsMatchingText() throws Exception {
        mockMvc.perform(get("/api/v1/products")
                        .param("text", "OLED")
                        .param("page", "0")
                        .param("pageSize", "10"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items.length()").value(1))
                .andExpect(jsonPath("$.items[0].name")
                        .value("Samsung Smart TV OLED"))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.pageSize").value(10))
                .andExpect(jsonPath("$.totalElements").value(1))
                .andExpect(jsonPath("$.totalPages").value(1))
                .andReturn();
    }
}