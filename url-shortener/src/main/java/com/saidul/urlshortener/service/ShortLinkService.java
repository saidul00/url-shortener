package com.saidul.urlshortener.service;

import com.saidul.urlshortener.dto.CreateLinkRequest;
import com.saidul.urlshortener.dto.LinkResponse;
import com.saidul.urlshortener.entity.ShortLink;
import com.saidul.urlshortener.exception.LinkNotFoundException;
import com.saidul.urlshortener.repository.ShortLinkRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.security.SecureRandom;
import java.util.List;

@Service
public class ShortLinkService {

    private static final String ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final SecureRandom RANDOM = new SecureRandom();
    private final ShortLinkRepository repository;

    public ShortLinkService(ShortLinkRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public LinkResponse createShortLink(CreateLinkRequest request, String baseUrl) {
        String code = generateUniqueCode(6);
        ShortLink saved = repository.save(new ShortLink(code, request.url()));
        return toResponse(saved, baseUrl);
    }

    @Transactional
    public String resolveAndTrack(String code) {
        ShortLink link = repository.findByCode(code)
                .orElseThrow(() -> new LinkNotFoundException(code));
        link.incrementClicks();
        return link.getOriginalUrl();
    }

    @Transactional(readOnly = true)
    public List<LinkResponse> getAllLinks(String baseUrl) {
        return repository.findAll().stream()
                .map(link -> toResponse(link, baseUrl))
                .toList();
    }

    private String generateUniqueCode(int length) {
        String code;
        do {
            StringBuilder sb = new StringBuilder(length);
            for (int i = 0; i < length; i++) {
                sb.append(ALPHABET.charAt(RANDOM.nextInt(ALPHABET.length())));
            }
            code = sb.toString();
        } while (repository.existsByCode(code));
        return code;
    }

    private LinkResponse toResponse(ShortLink link, String baseUrl) {
        return new LinkResponse(
                link.getCode(),
                baseUrl + "/" + link.getCode(),
                link.getOriginalUrl(),
                link.getClickCount(),
                link.getCreatedAt()
        );
    }
}