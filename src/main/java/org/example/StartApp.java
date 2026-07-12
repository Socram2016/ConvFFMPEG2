package org.example;

import org.example.Navigation.ScreenManager;
import org.example.view.MainMenuView;
import org.example.view.util.DirectoryUtils;
import org.example.view.util.Handlers.IOHandler;
import org.example.view.util.Handlers.JLineConfig;
import org.example.view.util.Handlers.OutputHandler;
import org.example.viewmodel.MainMenuViewModel;

import java.nio.file.Path;

public class StartApp {

    public static void start() {

        try (IOHandler ioHandler = new IOHandler()) {

            ScreenManager screenManager = new ScreenManager();
            MainMenuView mainMenuView = getMainMenuView(ioHandler, screenManager);
            DirectoryUtils directoryUtils = new DirectoryUtils();
            Path internalFiles = directoryUtils.getInternalFilePath();

            directoryUtils.createDirectory(internalFiles, ioHandler);

            screenManager.navigateTo(mainMenuView);
            screenManager.start();

        } catch (Exception e) {
            OutputHandler outputHandler = new OutputHandler();
            outputHandler.writeErr("Erro ao iniciar o App: ", e);
            close();
            System.exit(1);
        }
    }

    private static MainMenuView getMainMenuView(IOHandler ioHandler, ScreenManager screenManager) {
        MainMenuViewModel mainMenuViewModel = new MainMenuViewModel();

        return new MainMenuView(
                mainMenuViewModel,
                ioHandler,
                screenManager);
    }


    public static void close() {
        OutputHandler outputHandler = new OutputHandler();

        try {
            JLineConfig.closeTerminal();
        } catch (Exception e) {
            outputHandler.writeErr("Erro ao fechar o terminal: ", e);
        }

        System.out.println("\u001B[?1049l");
        System.out.print("\u001B[H\u001B[2J\u001B[3J");
        System.out.flush();
    }
}
