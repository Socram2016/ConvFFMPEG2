package org.example.viewmodel;

import org.example.model.Converter;
import org.example.model.Formats;
import org.example.model.ListItem;

import java.util.List;

public class BasicConverterViewModel implements ViewModel {


    @Override
    public String getTittle() {
        return "Escolha o arquivo";
    }

    @Override
    public List<ListItem> getOptions() {
        return List.of(new ListItem[]{
                new ListItem("EXIT", "Voltar"),
                new ListItem("CHANGE_FORMAT", "Mudar formato")
        });
    }

    public List<ListItem> getFormats() {
        return List.of(
                new ListItem("jpeg", "JPEG"),
                new ListItem("png", "PNG"),
                new ListItem("gif", "GIF"),
                new ListItem("webp", "WEBP"),
                new ListItem("bmp", "BMP"),
                new ListItem("tiff", "TIFF"),
                new ListItem("avif", "AVIF"),
                new ListItem("ico", "ICO"),
                new ListItem("heic", "HEIC"),
                new ListItem("raw", "RAW"),
                new ListItem("psd", "PSD"),
                new ListItem("eps", "EPS"),
                new ListItem("pdf", "PDF"),
                new ListItem("nef", "NEF"),
                new ListItem("cr2", "CR2"),
                new ListItem("arw", "ARW"),
                new ListItem("dng", "DNG"),
                new ListItem("jp2", "JP2"),
                new ListItem("pcx", "PCX"),
                new ListItem("tga", "TGA")
        );
    }

    public void changeFormat(String inputFile, String format) {

        Converter conversor = new Converter();
        String formatType = getType(inputFile);

        switch (formatType) {
            case "IMAGE" -> conversor.changeImageFormat(inputFile, format);
        }

    }

    public String getType(String inputFileName) {
        StringBuilder fileFormat = new StringBuilder(inputFileName);

        int index = fileFormat.lastIndexOf(".");

        return Formats.returnType(fileFormat.substring(index+1));
    }

}
