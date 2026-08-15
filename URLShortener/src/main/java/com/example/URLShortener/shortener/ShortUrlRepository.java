package com.example.URLShortener.shortener;

import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

// extends CrudRepository provides .save(), .findById(), .findAll(), .deleteById() etc
public interface ShortUrlRepository extends CrudRepository<ShortUrl, Long>{
    Optional<ShortUrl> findByShortCode(String shortCode);

    @Modifying
    @Query("UPDATE short_urls SET click_count = click_count + 1 WHERE id = :id")
    void incrementClickCount(Long id);
}
