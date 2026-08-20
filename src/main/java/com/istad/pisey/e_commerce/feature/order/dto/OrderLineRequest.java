package com.istad.pisey.e_commerce.feature.order.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record OrderLineRequest(
        @NotNull
        String productCode,
        @NotNull
        @Positive
        Integer qty
) {
}
