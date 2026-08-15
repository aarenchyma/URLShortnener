package com.example.URLShortener.shortener;


// % returns remainder only
public class Base62Encoder {
    private static final String ALPHABET = 
        "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    
    private static final int BASE = 62;

    public static String encode(long number) {
        if (number == 0) {
            return String.valueOf(ALPHABET.charAt(0));
        }

        StringBuilder sb = new StringBuilder();
        while (number > 0) {
            int remainder = (int) (number % BASE); // ret remainder
            sb.append(ALPHABET.charAt(remainder)); // map remainder to ALPHABET
            number = number / BASE;
        }

        return sb.reverse().toString();
    }
}
