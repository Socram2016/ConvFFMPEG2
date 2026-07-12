package org.example.view;

import org.example.Navigation.ScreenManager;
import org.example.viewmodel.BasicConverterViewModel;
import org.example.viewmodel.MenuConversorViewModel;

public class MenuConversorView implements View{
    MenuConversorViewModel menuConversorViewModel;
    ScreenManager screenManager;


    public MenuConversorView(MenuConversorViewModel menuConversorViewModel,
                             ScreenManager screenManager) {
        this.menuConversorViewModel = menuConversorViewModel;
        this.screenManager = screenManager;
    }

    @Override
    public boolean render() {

        String choice = ioHandler.out().buildMenu(menuConversorViewModel, screenLength);

        return switch (choice) {
            case "EXIT" -> false;
            case "BASIC_CONVERTER" -> {
                BasicConverterViewModel basicConverterViewModel = new BasicConverterViewModel();
                BasicConverterView basicConverterView = new BasicConverterView(
                        basicConverterViewModel,
                        screenManager);
                screenManager.navigateTo(basicConverterView);
                yield true;
            }
            default -> {
                ioHandler.out().writeLn("Opção invalida");
                yield true;
            }
        };
    }
}
