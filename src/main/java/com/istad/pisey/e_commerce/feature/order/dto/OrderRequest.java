package com.istad.pisey.e_commerce.feature.order.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;

public record OrderRequest(
        @NotBlank
        String customerId,
        @NotNull
        @PositiveOrZero
        Float discount,
        @NotBlank
        String address,
        String remark,
        @NotEmpty
        List<OrderLineRequest> orderLines
) {
}
