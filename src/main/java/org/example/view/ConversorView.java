package org.example.view;

import org.example.view.util.InputHandler;
import org.example.view.util.OutputHandler;
import org.example.viewmodel.ConversorViewModel;

public class ConversorView implements View{
    ConversorViewModel conversorViewModel;
    InputHandler inputHandler;
    OutputHandler outputHandler;
    ScreenManager screenManager;


    public ConversorView(ConversorViewModel conversorViewModel,
                         InputHandler inputHandler,
                         OutputHandler outputHandler,
                         ScreenManager screenManager) {
        this.conversorViewModel = conversorViewModel;
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
        this.screenManager = screenManager;
    }

    @Override
    public boolean render() {

        String choice = buildMenu(conversorViewModel.getOptions(),
                "Conversor",
                "Em breve");

        buildLines();

        return switch (choice) {
            case "EXIT" -> false;
            case "BASIC_CONVERTER" -> {
                outputHandler.writeLn("Em Breve");
                yield true;
            }
            default -> {
                outputHandler.writeLn("Opção invalida");
                yield true;
            }
        };
    }
}
