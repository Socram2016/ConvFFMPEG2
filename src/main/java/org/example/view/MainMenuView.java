package org.example.view;

import org.example.Navigation.ScreenManager;
import org.example.view.util.InputHandler;
import org.example.view.util.OutputHandler;
import org.example.viewmodel.ConversorViewModel;
import org.example.viewmodel.MainMenuViewModel;


public class MainMenuView implements View {
    private final MainMenuViewModel mainMenuViewModel;
    private final OutputHandler outputHandler;
    private final InputHandler inputHandler;
    private final ScreenManager screenManager;

    public MainMenuView(MainMenuViewModel mainMenuViewModel,
                        OutputHandler outputHandler,
                        InputHandler inputHandler,
                        ScreenManager screenManager) {

        this.mainMenuViewModel = mainMenuViewModel;
        this.outputHandler = outputHandler;
        this.inputHandler = inputHandler;
        this.screenManager = screenManager;
    }


    @Override
    public boolean render() {

        String choice = buildMenu(mainMenuViewModel.getOptions(),
                "MainMenuList",
                mainMenuViewModel.getTitle());



        return switch (choice) {
            case "EXIT" -> false;
            case "CONVERTER" -> {
                ConversorViewModel conversorViewModel = new ConversorViewModel();
                ConversorView conversorView = new ConversorView(
                        conversorViewModel,
                        outputHandler,
                        inputHandler,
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