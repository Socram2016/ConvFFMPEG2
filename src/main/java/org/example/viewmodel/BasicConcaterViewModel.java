package org.example.viewmodel;

import org.example.model.Converter;
import org.example.model.Formats;
import org.example.model.ListItem;

import java.util.Arrays;
import java.util.List;

public class BasicConcaterViewModel implements ViewModel{

    @Override
    public String getTittle() {
        return "Concatenar";
    }

    @Override
    public List<ListItem> getOptions() {
        return List.of();
    }

    public void concatVideos(String video1, String video2, String outputFormat) {
        Converter converter = new Converter();

        converter.concatVideo(video1, video2, outputFormat);
    }

    public List<ListItem> getVideoFormats() {
        return Arrays.stream(Formats.video.values())
                .map(v -> new ListItem(v.getFormat(), v.getFormat().toUpperCase()))
                .toList();
    }
}
