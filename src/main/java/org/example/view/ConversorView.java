package org.example.view;

import org.example.Navigation.ScreenManager;
import org.example.view.util.InputHandler;
import org.example.view.util.OutputHandler;
import org.example.viewmodel.BasicConverterViewModel;
import org.example.viewmodel.ConversorViewModel;

public class ConversorView implements View{
    ConversorViewModel conversorViewModel;
    OutputHandler outputHandler;
    InputHandler inputHandler;
    ScreenManager screenManager;


    public ConversorView(ConversorViewModel conversorViewModel,
                         OutputHandler outputHandler,
                         InputHandler inputHandler,
                         ScreenManager screenManager) {
        this.conversorViewModel = conversorViewModel;
        this.outputHandler = outputHandler;
        this.inputHandler = inputHandler;
        this.screenManager = screenManager;
    }

    @Override
    public boolean render() {

        String choice = buildMenu(conversorViewModel.getOptions(),
                "CONVERTER",
                conversorViewModel.getTitle());

        return switch (choice) {
            case "EXIT" -> false;
            case "BASIC_CONVERTER" -> {
                BasicConverterViewModel basicConverterViewModel = new BasicConverterViewModel();
                BasicConverterView basicConverterView = new BasicConverterView(
                        basicConverterViewModel,
                        outputHandler,
                        inputHandler,
                        screenManager);
                screenManager.navigateTo(basicConverterView);
                yield true;
            }
            default -> {
                outputHandler.writeLn("Opção invalida");
                yield true;
            }
        };
    }
}
