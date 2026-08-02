package com.istad.pisey.e_commerce.exception;

import lombok.Builder;

import java.time.Instant;

@Builder
public record ApiErrorResponse<T>(
        Integer code,
        Boolean isSuccess,
        String message,
        Instant timestamp,
        T errorDetail
) {
}
