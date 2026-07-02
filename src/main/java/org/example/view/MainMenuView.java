package org.example.view;

import org.example.view.util.InputHandler;
import org.example.view.util.OutputHandler;
import org.example.viewmodel.ConversorViewModel;
import org.example.viewmodel.MainMenuViewModel;


public class MainMenuView implements View {
    private final MainMenuViewModel mainMenuViewModel;
    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;
    private final ScreenManager screenManager;

    public MainMenuView(MainMenuViewModel mainMenuViewModel,
                        InputHandler inputHandler,
                        OutputHandler outputHandler,
                        ScreenManager screenManager) {

        this.mainMenuViewModel = mainMenuViewModel;
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
        this.screenManager = screenManager;
    }


    @Override
    public boolean render() {

        String choice = buildMenu(mainMenuViewModel.getOptions(),
                "MainMenuList",
                mainMenuViewModel.getTitle());

        buildLines();

        return switch (choice) {
            case "EXIT" -> false;
            case "CONVERTER" -> {
                ConversorViewModel conversorViewModel = new ConversorViewModel();
                ConversorView conversorView = new ConversorView(conversorViewModel,
                        inputHandler,
                        outputHandler,
                        screenManager);
                screenManager.navigateTo(conversorView);
                yield true;
            }
            default -> {
                outputHandler.writeLn("Opção invalida");
                yield true;
            }
        };
    }

}