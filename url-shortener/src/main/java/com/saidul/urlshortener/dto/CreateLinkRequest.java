package com.saidul.urlshortener.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public record CreateLinkRequest(
        @NotBlank(message = "URL is required")
        @URL(protocol = "https", message = "Only valid HTTPS URLs are allowed")
        String url
) {}