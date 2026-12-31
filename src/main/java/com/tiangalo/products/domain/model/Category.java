package com.tiangalo.products.domain.model;

import com.tiangalo.products.domain.exception.InvalidCategoryNameException;

import java.util.Objects;

public class Category {

    private final CategoryId id;
    private String name;

    private Category(CategoryId id, String name) {
        validateRequiredText(name, "name");
        Objects.requireNonNull(id, "CategoryId");
        this.id = id;
        this.name = name;
    }

    public static Category create(String name){
        return new Category(CategoryId.newId(), name);
    }

    private static void validateRequiredText(String value, String fieldName){
        if(value == null || value.isBlank()){
            throw new InvalidCategoryNameException(fieldName + " is required");
        }
    }

    public CategoryId getId() {
        return id;
    }
    public String getName() {
        return name;
    }
}