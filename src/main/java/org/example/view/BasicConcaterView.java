package org.example.view;

import org.example.Navigation.ScreenManager;
import org.example.viewmodel.BasicConcaterViewModel;

public class BasicConcaterView implements View {
    BasicConcaterViewModel basicConcaterViewModel;
    ScreenManager screenManager;

    public BasicConcaterView(BasicConcaterViewModel basicConcaterViewModel,
                             ScreenManager screenManager) {
        this.basicConcaterViewModel = basicConcaterViewModel;
        this.screenManager = screenManager;
    }

    @Override
    public boolean render() {
        String video1 = ioHandler.out().buildFileOptions(basicConcaterViewModel, screenLength, "v");
        if (video1.equalsIgnoreCase("EXIT")) return false;

        String video2 = ioHandler.out().buildFileOptions(basicConcaterViewModel, screenLength, "v");
        if (video2.equalsIgnoreCase("EXIT")) return false;

        String outputFormat = ioHandler.out().buildMenu(
                basicConcaterViewModel.getVideoFormats(),
                "FORMATS",
                "Formato de Saída", screenLength);

        basicConcaterViewModel.concatVideos(video1, video2, outputFormat);
        return false;
    }
}
