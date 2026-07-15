package org.example.view;

import org.example.Navigation.ScreenManager;
import org.example.viewmodel.BasicConverterViewModel;

public class BasicConverterView implements View {
    BasicConverterViewModel basicConverterViewModel;
    ScreenManager screenManager;

    public BasicConverterView(BasicConverterViewModel basicConverterViewModel,
                              ScreenManager screenManager) {
        this.basicConverterViewModel = basicConverterViewModel;
        this.screenManager = screenManager;
    }

    @Override
    public boolean render() {

        String inputFile = ioHandler.out().buildFileOptions(basicConverterViewModel, screenLength);

        String choice = "";

        if (inputFile.equalsIgnoreCase("EXIT")){
            choice = "EXIT";
        } else {
            choice = ioHandler.out().buildMenu(basicConverterViewModel, screenLength);
        }

        return switch (choice) {
            case "EXIT" -> false;

            case "CHANGE_FORMAT" -> {
                String format;

                format = switch (basicConverterViewModel.getType(inputFile)) {
                    case "IMAGE" -> ioHandler.out().buildMenu(basicConverterViewModel.getImageFormats(),
                            "FORMATS",
                            "Escolha o formato",
                            screenLength);
                    case "VIDEO" -> ioHandler.out().buildMenu(basicConverterViewModel.getVideoFormats(),
                            "FORMATS",
                            "Escolha o formato",
                            screenLength);
                    default ->
                            throw new IllegalStateException("Unexpected value: " + basicConverterViewModel.getType(inputFile));
                };

                basicConverterViewModel.changeFormat(inputFile, format);

                yield false;
            }
            default -> {
                ioHandler.out().writeLn("Opção invalida.");
                yield true;
            }
        };
    }
}
