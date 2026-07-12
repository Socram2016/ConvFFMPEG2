package org.example.view.util;

import org.example.view.util.Handlers.OutputHandler;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class FileUtils {
    OutputHandler outputHandler = new OutputHandler();

    public List<String> getAllFiles(Path path) {

        try (Stream<Path> stream = Files.list(path)) {

            return stream
                    .map(path1 -> path1.getFileName().toString())
                    .toList();

        } catch (Exception e) {
            outputHandler.writeErr("Erro ao pegar lista de arquivos: ", e);
            return null;
        }
    }

}
