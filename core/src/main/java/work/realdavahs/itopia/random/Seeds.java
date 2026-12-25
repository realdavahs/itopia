package work.realdavahs.itopia.random;

import java.nio.charset.StandardCharsets;

public final class Seeds {

    private Seeds() {}

    public static long fromString(String input) {
        try {
            return Long.parseLong(input);
        } catch (NumberFormatException ex) {
            return fnv1a(input);
        }
    }

    private static long fnv1a(String s) {
        long h = 0xcbf29ce484222325L;
        for (byte b : s.getBytes(StandardCharsets.UTF_8)) {
            h ^= (b & 0xff);
            h *= 0x100000001b3L;
        }
        return h;
    }
}
