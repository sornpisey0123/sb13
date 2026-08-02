package com.istad.pisey.e_commerce.feature.media.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record MediaResponse(
        UUID id,
        String name,
        String extension,

        Float size, // convert from B to MB

        String mediaType,

        String measurement,

        String uri
) {
}
