package com.tiangalo.products.infrastructure.rest.exception;

import com.tiangalo.products.application.exception.InvalidSearchQueryException;
import com.tiangalo.products.infrastructure.rest.controller.ProductController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = ProductController.class)
public class ProductRequestExceptionHandler {

    @ExceptionHandler(InvalidSearchQueryException.class)
    public ResponseEntity<String> handleInvalidSearchQuery(
            InvalidSearchQueryException exception){
        return ResponseEntity.badRequest()
                .body(exception.getMessage());
    }
}