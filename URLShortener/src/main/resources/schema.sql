CREATE TABLE IF NOT EXISTS short_urls (
    id BIGINT PRIMARY KEY, -- snowflake controlled
    short_code VARCHAR(10) NOT NULL, -- base62-encoded id
    long_url TEXT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    expired_at TIMESTAMP,
    click_count BIGINT NOT NULL DEFAULT 0,
    created_by VARCHAR(100),
    CONSTRAINT uq_short_code UNIQUE (short_code)
)

CREATE INDEXIF NOT EXISTS idx_short_code ON short_urls (short_code);