package com.tiangalo.products.infrastructure.rest.dto;

import java.util.UUID;

public record ProductResponse(
        UUID id,
        String name,
        String description,
        UUID categoryId) {
}