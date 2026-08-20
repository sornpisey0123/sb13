package com.istad.pisey.e_commerce.feature.order.dto;

import com.istad.pisey.e_commerce.feature.product.dto.ProductResponse;

public record OrderLineResponse(
        Long id,
        Integer qty,
        ProductResponse product
) {
}
