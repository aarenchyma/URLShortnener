package com.example.URLShortener.idgen;

import org.springframework.stereotype.Component;

@Component
public class SnowflakeIdGenerator {
    // starting point
    private static final long EPOCH = 1704067200000L;

    // 4 bits of ID for shard, 12 bits for sequence number
    private static final long SHARD_ID_BITS = 4L;
    private static final long SEQUENCE_BITS = 12L;

    // 
    private static final long MAX_SHARD_ID = (1L << SHARD_ID_BITS) - 1;
    private static final long MAX_SEQUENCE = (1L << SEQUENCE_BITS) - 1;

    private static final long SHARD_ID_SHIFT = SEQUENCE_BITS;
    private static final long TIMESTAMP_SHIFT = SEQUENCE_BITS + SHARD_ID_BITS;

    private final long shardId;
    private long lastTimeStamp = -1L;
    private long sequence = 0L;
    // Notes: if seq = 5, 6th Id and 5 in binary is 0101 but 12 bits was reserved for the sequnec,
    //  then << does 000000000101

    // sequence is a counter for How many IDs have I generated during this exact millisecond?
    // shardId = "which ID generator/worker am I?"  

    // constructor
    public SnowflakeIdGenerator(long shardId) {
        if (shardId > MAX_SHARD_ID || shardId < 0) {
            throw new IllegalArgumentException(
                    "Shard Id must be between 0 and " + MAX_SHARD_ID);
        }
        this.shardId = shardId;
    }

    public synchronized long nextId() {
        long timestamp = System.currentTimeMillis();

        if (timestamp < lastTimeStamp) {
            throw new IllegalStateException(
                "Clock moved backward. cannot generate id."
            );
        }

        if (timestamp == lastTimeStamp) {
            sequence = (sequence + 1) & MAX_SEQUENCE;
            if (sequence==0) {
                timestamp = waitNextMillis(lastTimeStamp);
            }

        } else {
            sequence = 0L;
        }

        lastTimeStamp = timestamp;

        //  << means left shift: take shardId (e.g 2 and 10 in binary) and slide it left by 
        // SHARD_ID_SHIFT(12) positions and fill vacated spots with zeros 
        // timestamp - EPOCH = current starting point
        return ((timestamp - EPOCH) << TIMESTAMP_SHIFT)
                | (shardId << SHARD_ID_SHIFT)
                | sequence;
    }

    public static long extractShardId(long id) {
        return (id >> SHARD_ID_SHIFT) & MAX_SHARD_ID;
    }

    private long waitNextMillis(long lastTimestamp) {
        long timestamp = System.currentTimeMillis();

        while (timestamp <= lastTimeStamp) {
            timestamp=System.currentTimeMillis();
        }

        return timestamp;
    }

}
