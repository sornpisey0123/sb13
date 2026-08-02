package com.istad.pisey.e_commerce.feature.category.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateCategoryRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 50)
        String name,
        @Size(max = 500)
        String description,

        @Size(max = 255)
        String icon
) {
}
