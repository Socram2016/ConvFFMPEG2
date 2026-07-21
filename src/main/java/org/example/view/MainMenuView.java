package org.example.view;

import org.example.Navigation.ScreenManager;

import org.example.viewmodel.BasicConcaterViewModel;
import org.example.viewmodel.MenuConversorViewModel;
import org.example.viewmodel.MainMenuViewModel;


public class MainMenuView implements View {
    private final MainMenuViewModel mainMenuViewModel;
    private final ScreenManager screenManager;

    public MainMenuView(MainMenuViewModel mainMenuViewModel,
                        ScreenManager screenManager) {

        this.mainMenuViewModel = mainMenuViewModel;
        this.screenManager = screenManager;
    }


    @Override
    public boolean render() {

        String choice = ioHandler.out().buildMenu(mainMenuViewModel, screenLength);

        return switch (choice) {
            case "EXIT" -> false;
            case "CONVERTER" -> {
                MenuConversorViewModel menuConversorViewModel = new MenuConversorViewModel();
                MenuConversorView menuConversorView =
                        new MenuConversorView(
                                menuConversorViewModel,
                                screenManager);

                screenManager.navigateTo(menuConversorView);
                yield true;
            }

            case "CONCAT" -> {
                BasicConcaterViewModel basicConcaterViewModel = new BasicConcaterViewModel();
                BasicConcaterView basicConcaterView =
                        new BasicConcaterView(
                                basicConcaterViewModel,
                                screenManager);
                screenManager.navigateTo(basicConcaterView);
             yield true;
            }

            case "IMPORT" -> {
                mainMenuViewModel.importFile();
                yield true;
            }

            case "EXPORT" -> {
                mainMenuViewModel.exportFiles();
                yield true;
            }

            default -> {
                ioHandler.out().writeLn("Opção invalida");
                yield true;
            }
        };
    }

}