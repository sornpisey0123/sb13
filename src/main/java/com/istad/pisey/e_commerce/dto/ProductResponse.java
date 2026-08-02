package com.istad.pisey.e_commerce.dto;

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
