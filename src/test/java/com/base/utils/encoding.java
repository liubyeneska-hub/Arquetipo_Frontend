package com.base.utils;

import java.nio.charset.StandardCharsets;

public class encoding {
    public static String fixEncoding(String textoEncoding) {
        byte[] bytes = textoEncoding.getBytes(StandardCharsets.ISO_8859_1);
        return new String(bytes, StandardCharsets.UTF_8);
    }
}
