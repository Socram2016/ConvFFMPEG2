package org.example;

import org.example.Navigation.ScreenManager;
import org.example.view.MainMenuView;
import org.example.view.util.DirectoryUtils;
import org.example.view.util.InputHandler;
import org.example.view.util.JLineConfig;
import org.example.view.util.OutputHandler;
import org.example.viewmodel.MainMenuViewModel;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class StartApp {

    public static void start() {
        try (InputHandler inputHandler = new InputHandler()){
            ScreenManager screenManager = new ScreenManager();
            OutputHandler outputHandler = new OutputHandler();
            DirectoryUtils directoryUtils = new DirectoryUtils();

            Path internalFiles = directoryUtils.getInternalFilePath();

            if (!Files.exists(internalFiles)) {
                try {
                    Files.createDirectories(internalFiles);
                } catch (IOException e) {
                    outputHandler.writeErr("Erro ao criar o diretório de arquivos: ", e);
                }
            }

            MainMenuViewModel mainMenuViewModel = new MainMenuViewModel();
            MainMenuView mainMenuView = new MainMenuView(
                    mainMenuViewModel,
                    outputHandler,
                    inputHandler,
                    screenManager);

            screenManager.navigateTo(mainMenuView);
            screenManager.start();

        } catch (Exception e) {
            OutputHandler outputHandler = new OutputHandler();
            outputHandler.writeErr("Erro ao iniciar o App: ", e);
            close();
            System.exit(1);
        }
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
