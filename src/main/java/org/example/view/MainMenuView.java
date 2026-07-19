package org.example.view;

import org.example.Navigation.ScreenManager;

import org.example.view.util.FileUtils;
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
            case "CONCAT" -> false;
            case "IMPORT" -> {
                FileUtils fileUtils = new FileUtils();
                fileUtils.importFiles();
                yield true;
            }
            case "EXPORT" -> {

                FileUtils fileUtils = new FileUtils();
                fileUtils.exportFiles();
                yield true;
            }
            default -> {
                ioHandler.out().writeLn("Opção invalida");
                yield true;
            }
        };
    }

}