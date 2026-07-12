package org.example.model;


import java.util.Arrays;

public class Formats {

    public enum image {
        JPEG, PNG, GIF,
        BMP, TIFF, AVIF,
        ICO, HEIC, RAW, PSD,
        EPS, PDF, NEF,
        CR2, ARW, DNG, WEBP,
        JP2, PCX, TGA,
        JPG
    }

    public static String returnType(String type) {
        boolean isImage = Arrays.stream(image.values())
                .anyMatch(e -> String.valueOf(e).equalsIgnoreCase(type));

        if (isImage) {
            return "IMAGE";
        }
        return "EXIT";
    }

}
