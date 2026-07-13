package org.example.model;


import java.util.Arrays;

public class Formats {

    public enum image {
        JPEG("jpg"), PNG("png"), GIF("gif"),
        BMP("bmp"), TIFF("tiff"), AVIF("avif"),
        ICO("ico"), JPG("jpg");

        private final String format;

        image (String format) {
            this.format = format;
        }
    }

    public enum video {
        MP4("mp4"), MKV("mkv"), AVI("avif"),
        MOV("mov"), WMV("wmv"), FLV("flv"),
        WEBM("webm"), MPEG("mpeg"), MPG("mpg"),
        M4V("m4v"), VIDEO_3GP("3gp"), TS("ts"),
        VOB("vob"), OGV("ogv"),MTS("mts"),
        M2TS("m2ts"), ASF("asf"), RM("rm"),
        RMVB("rmvb"), DIVX("divx"),
        F4V("f4v"), SWFM("swfm"),
        VIDEO_DVR_MS("dvr-ms"), MXF("mxf");

        private final String format;

        video (String format) {
            this.format = format;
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
