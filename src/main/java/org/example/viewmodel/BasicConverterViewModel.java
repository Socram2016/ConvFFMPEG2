package org.example.viewmodel;

import org.example.model.Converter;
import org.example.model.Formats;
import org.example.model.ListItem;

import java.util.Arrays;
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

    public List<ListItem> getImageFormats() {
        return Arrays.stream(Formats.image.values())
                .map(i -> new ListItem(i.getFormat(), i.getFormat().toUpperCase()))
                .toList();
    }
    public List<ListItem> getVideoFormats() {
        return Arrays.stream(Formats.video.values())
                .map(v -> new ListItem(v.getFormat(), v.getFormat().toUpperCase()))
                .toList();
    }


    public void changeFormat(String inputFile, String format) {

        Converter conversor = new Converter();
        String formatType = getType(inputFile);

        switch (formatType) {
            case "IMAGE" -> conversor.changeImageFormat(inputFile, format);
            case "VIDEO" -> conversor.changeVideoFormat(inputFile, format);
        }

    }

    public String getType(String inputFileName) {
        StringBuilder fileFormat = new StringBuilder(inputFileName);

        int index = fileFormat.lastIndexOf(".");

        return Formats.returnType(fileFormat.substring(index+1));
    }

}
