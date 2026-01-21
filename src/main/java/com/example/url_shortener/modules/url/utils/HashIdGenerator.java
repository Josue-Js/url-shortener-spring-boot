package com.example.url_shortener.modules.url.utils;

import org.hashids.Hashids;

public final class HashIdGenerator {

    private static final String SALT = "my_secret_key";
    private static final int MIN_LENGTH = 6;

    private static final Hashids HASHIDS =
            new Hashids(SALT, MIN_LENGTH);

    private HashIdGenerator() {}

    public static String encode(long id) {
        return HASHIDS.encode(id);
    }

    public static long decode(String hash) {
        long[] decoded = HASHIDS.decode(hash);
        if (decoded.length == 0) {
            throw new IllegalArgumentException("Invalid hash");
        }
        return decoded[0];
    }
}
