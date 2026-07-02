package org.example;

import org.example.view.MainMenuView;
import org.example.view.ScreenManager;
import org.example.view.util.InputHandler;
import org.example.view.util.OutputHandler;
import org.example.viewmodel.MainMenuViewModel;

public class Main {

    public static void main(String[] args) {

        try (InputHandler inputHandler = new InputHandler()){
            ScreenManager screenManager = new ScreenManager();
            OutputHandler outputHandler = new OutputHandler();

            MainMenuViewModel mainMenuViewModel = new MainMenuViewModel();
            MainMenuView mainMenuView = new MainMenuView(mainMenuViewModel, inputHandler, outputHandler, screenManager);


            screenManager.navigateTo(mainMenuView);
            screenManager.start();
            //screenManager.close();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }



    }

}