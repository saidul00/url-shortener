package com.saidul.urlshortener.dto;

import java.time.Instant;

public record LinkResponse(
        String code,
        String shortUrl,
        String originalUrl,
        long clickCount,
        Instant createdAt
) {}