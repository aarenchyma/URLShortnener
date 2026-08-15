package com.example.URLShortener.shortener;

import com.example.URLShortener.idgen.SnowflakeIdGenerator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@Slf4j
@Service
public class ShortUrlService {
    private final ShortUrlRepository shortUrlRepository;
    private final SnowflakeIdGenerator snowflakeIdGenerator;

    public ShortUrlService(ShortUrlRepository shortUrlRepository, SnowflakeIdGenerator snowflakeIdGenerator) {
        this.shortUrlRepository=shortUrlRepository;
        this.snowflakeIdGenerator=snowflakeIdGenerator;
    }

    public ShortUrl createShortUrl(String longUrl, String createdBy) {
        long id = snowflakeIdGenerator.nextId();
        String shortCode = Base62Encoder.encode(id);

        ShortUrl newShortUrl = ShortUrl.createNew(
            id, 
            shortCode, 
            longUrl, 
            LocalDateTime.now(), 
            null, 
            createdBy
        );

        log.info("Creating short url: {} -> {}", shortCode, longUrl);
        return shortUrlRepository.save(newShortUrl);
    }

    public String resolveAndTrack(String shortCode) {
        ShortUrl shortUrl = shortUrlRepository.findByShortCode(shortCode)
            .orElseThrow(() -> new NoSuchElementException("Short URL not found: " + shortCode));
        
        shortUrlRepository.incrementClickCount(shortUrl.id());
        log.info("Resolved {} -> {}", shortCode, shortUrl.longUrl());

        return shortUrl.longUrl();
    }
}
