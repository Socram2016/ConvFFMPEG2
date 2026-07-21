package org.example.model;


import java.util.Arrays;

public class Formats {

    public enum image {
        AVIF("avif"),
        BMP("bmp"),
        JPEG("jpg"),
        GIF("gif"),
        ICO("ico"),
        JPG("jpg"),
        PNG("png"),
        TIFF("tiff");

        private final String format;

        image (String format) {
            this.format = format;
        }

        public String getFormat() {
            return format;
        }

    }

    public enum video {
        ASF("asf"),
        AVI("avi"),
        F4V("f4v"),
        FLV("flv"),
        MP4("mp4"),
        MKV("mkv"),
        MOV("mov"),
        MPG("mpg"),
        MPEG("mpeg"),
        M4V("m4v"),
        MTS("mts"),
        M2TS("m2ts"),
        MXF("mxf"),
        OGV("ogv"),
        TS("ts"),
        VIDEO_3GP("3gp"),
        VOB("vob"),
        WMV("wmv"),
        WEBM("webm");

        private final String format;

        video (String format) {
            this.format = format;
        }

        public String getFormat() {
            return format;
        }

    }


    public static String returnType(String type) {
        boolean isImage = Arrays.stream(image.values())
                .anyMatch(e -> String.valueOf(e).equalsIgnoreCase(type));

        boolean isVideo = Arrays.stream(video.values())
                .anyMatch(e -> String.valueOf(e).equalsIgnoreCase(type));

        if (isImage) {
            return "IMAGE";
        }
        if (isVideo) {
            return "VIDEO";
        }
        return "EXIT";
    }

}
