package com.saidul.urlshortener.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "short_links", indexes = @Index(name = "idx_short_code", columnList = "code", unique = true))
public class ShortLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 12)
    private String code;

    @Column(name = "original_url", nullable = false, length = 2048)
    private String originalUrl;

    @Column(name = "click_count", nullable = false)
    private long clickCount = 0;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected ShortLink() {}

    public ShortLink(String code, String originalUrl) {
        this.code = code;
        this.originalUrl = originalUrl;
    }

    public void incrementClicks() {
        this.clickCount++;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getOriginalUrl() { return originalUrl; }
    public long getClickCount() { return clickCount; }
    public Instant getCreatedAt() { return createdAt; }
}