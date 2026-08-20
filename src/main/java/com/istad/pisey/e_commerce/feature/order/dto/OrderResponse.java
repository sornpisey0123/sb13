package com.istad.pisey.e_commerce.feature.order.dto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderResponse(
        UUID id,
        String customerId,
        Float discount,
        String address,
        Instant orderedAt,
        String remark,
        Boolean status,
        List<OrderLineResponse> orderLines
) {
}
