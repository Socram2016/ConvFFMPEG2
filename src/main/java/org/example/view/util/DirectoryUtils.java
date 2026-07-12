package org.example.view.util;

import org.example.view.util.Handlers.IOHandler;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DirectoryUtils {

    public Path getInternalFilePath() {
        String userHome = System.getProperty("user.home");
        return Paths.get(userHome, "ConvFFMPEG2", "Files");
    }

    public void createDirectory(Path directory, IOHandler ioHandler) {

        if (!Files.exists(directory)) {

            try {
                Files.createDirectories(directory);
            } catch (IOException e) {
                ioHandler.out().writeErr("Erro ao criar o diretório de arquivos: ", e);
            }
        }
    }
}
