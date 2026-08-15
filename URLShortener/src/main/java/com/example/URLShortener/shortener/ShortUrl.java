package com.example.URLShortener.shortener;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;

import java.time.LocalDateTime;

@Table("short_urls")
public record ShortUrl(
    @Id
    Long id,

    String shortCode,

    String longUrl,

    LocalDateTime createdAt,
    LocalDateTime expiresAt,

    long clickCount,

    String createdBy,

    @Transient
    boolean isNew
) implements Persistable<Long> {

    public static ShortUrl createNew(Long id, String shortCode, 
        String longUrl, LocalDateTime createdAt, LocalDateTime 
        expiresAt, String createdBy
    ) {
        return new ShortUrl(id, shortCode, longUrl, createdAt, expiresAt, 0L, createdBy, true);
    }

    @Override
    public boolean isNew() {
        return isNew;
    }

    @Override
    public Long getId() {
        return id();
    }
}
// Notes: record is bag of data and its used here and auto generates the constructors
// url rep how i want data to appear on the database, tho SQL db requires schema, hence the redundancy in sql
