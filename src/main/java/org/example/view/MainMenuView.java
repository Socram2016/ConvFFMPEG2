package org.example.view;

import org.example.Navigation.ScreenManager;
import org.example.view.util.Handlers.IOHandler;
import org.example.viewmodel.ConversorViewModel;
import org.example.viewmodel.MainMenuViewModel;


public class MainMenuView implements View {
    private final MainMenuViewModel mainMenuViewModel;
    private final IOHandler ioHandler;
    private final ScreenManager screenManager;

    public MainMenuView(MainMenuViewModel mainMenuViewModel,
                        IOHandler ioHandler,
                        ScreenManager screenManager) {

        this.mainMenuViewModel = mainMenuViewModel;
        this.ioHandler = ioHandler;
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
                        ioHandler,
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