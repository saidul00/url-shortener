package com.saidul.urlshortener;

import jakarta.persistence.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@SpringBootApplication
public class UrlShortenerApplication {
	public static void main(String[] args) {
		SpringApplication.run(UrlShortenerApplication.class, args);
	}
}

@Entity
class ShortLink {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	public Long id;
	public String code;
	public String originalUrl;

	public ShortLink() {}
	public ShortLink(String code, String originalUrl) {
		this.code = code;
		this.originalUrl = originalUrl;
	}
}

interface ShortLinkRepo extends JpaRepository<ShortLink, Long> {
	Optional<ShortLink> findByCode(String code);
}

@RestController
@RequestMapping("/api/links")
class ShortLinkController {
	private final ShortLinkRepo repo;
	ShortLinkController(ShortLinkRepo repo) { this.repo = repo; }

	@PostMapping
	public ShortLink create(@RequestBody Map<String, String> body) {
		String code = UUID.randomUUID().toString().substring(0, 6);
		return repo.save(new ShortLink(code, body.get("url")));
	}

	@GetMapping
	public List<ShortLink> all() {
		return repo.findAll();
	}
}