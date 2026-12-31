package com.tiangalo.products.infrastructure.rest.controller;

import com.tiangalo.products.application.port.in.CreateCategoryUseCase;
import com.tiangalo.products.domain.model.CategoryId;
import com.tiangalo.products.infrastructure.rest.dto.CreateCategoryRequest;
import com.tiangalo.products.infrastructure.rest.dto.CreateCategoryResponse;
import com.tiangalo.products.infrastructure.rest.mapper.CategoryRestMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CreateCategoryUseCase createCategoryUseCase;
    private final CategoryRestMapper categoryRestMapper;

    public CategoryController(CreateCategoryUseCase createCategoryUseCase, CategoryRestMapper categoryRestMapper) {
        this.createCategoryUseCase = createCategoryUseCase;
        this.categoryRestMapper = categoryRestMapper;
    }

    @PostMapping
    public ResponseEntity<CreateCategoryResponse> create(
            @RequestBody CreateCategoryRequest request) {
        CategoryId categoryId = createCategoryUseCase.create(request.name());
        return new ResponseEntity<>(categoryRestMapper.toCreateResponse(categoryId), HttpStatus.CREATED);
    }
}