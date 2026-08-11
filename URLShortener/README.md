Suggested build order (so this doesn't collapse under its own ambition):

### Single-shard Spring Boot + Postgres, Snowflake ID + base62, basic create/redirect
## Redis cache-aside + Bloom filter
## Redis-backed rate limiter (Lua script)
## Multi-shard: consistent hashing ring, 2–3 shards
## Kafka click-events → async analytics aggregation
## Nginx LB + multiple app instances, Docker Compose
## Observability: Micrometer + Prometheus + Grafana on top