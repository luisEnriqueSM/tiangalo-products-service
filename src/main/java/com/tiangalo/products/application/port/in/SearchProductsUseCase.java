package com.tiangalo.products.application.port.in;

import com.tiangalo.products.application.query.SearchProductsQuery;
import com.tiangalo.products.application.result.SearchProductsResult;

public interface SearchProductsUseCase {
    SearchProductsResult search(SearchProductsQuery query);
}
