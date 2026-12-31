package com.tiangalo.products.infrastructure.rest.exception;

import com.tiangalo.products.application.exception.CategoryAlreadyExistsException;
import com.tiangalo.products.application.exception.InvalidSearchQueryException;
import com.tiangalo.products.domain.exception.InvalidCategoryNameException;
import com.tiangalo.products.infrastructure.rest.controller.CategoryController;
import com.tiangalo.products.infrastructure.rest.controller.ProductController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = {ProductController.class, CategoryController.class})
public class RestExceptionHandler {

    @ExceptionHandler(InvalidSearchQueryException.class)
    public ResponseEntity<String> handleInvalidSearchQuery(
            InvalidSearchQueryException exception){
        return ResponseEntity.badRequest()
                .body(exception.getMessage());
    }

    @ExceptionHandler(CategoryAlreadyExistsException.class)
    public ResponseEntity<String> handleCategoryAlreadyExists(
            CategoryAlreadyExistsException exception){
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(exception.getMessage());
    }

    @ExceptionHandler(InvalidCategoryNameException.class)
    public ResponseEntity<String> handleInvalidCategoryName(
            InvalidCategoryNameException exception){
        return ResponseEntity.badRequest()
                .body(exception.getMessage());
    }
}