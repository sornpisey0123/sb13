package com.istad.pisey.e_commerce.feature.product.dto;

import com.istad.pisey.e_commerce.feature.tag.dto.TagResponse;
import com.istad.pisey.e_commerce.feature.category.dto.CategoryResponse;

import java.math.BigDecimal;
import java.util.List;

public record ProductResponse(
        String code,
        String slug,
        String name,
        Integer qty,
        BigDecimal unitPrice,

        String thumbnail,

        String description,
        Boolean isAvailable,

        List<TagResponse> tags,

        CategoryResponse category

) {
}
