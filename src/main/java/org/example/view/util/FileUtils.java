package org.example.view.util;

import org.example.model.Formats;
import org.example.view.util.Handlers.OutputHandler;

import java.awt.Frame;
import java.awt.FileDialog;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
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
    public List<String> getVideoFiles(Path path) {

        try (Stream<Path> stream = Files.list(path)) {
            return stream
                    .filter(Files::isRegularFile)
                    .map(path1 -> path1.getFileName().toString())
                    .filter(name -> Stream.of(Formats.video.values())
                            .anyMatch(format -> name.endsWith(format.getFormat())))

                    .toList();
        } catch (Exception e) {
            outputHandler.writeErr("Erro ao pegar a lista de videos: ", e);
            return null;
        }
    }


    public void importFiles() {
        DirectoryUtils directoryUtils = new DirectoryUtils();

        FileDialog fileDialog = getFiles("Selecione um arquivo");

        if (fileDialog.getFile() == null) {
            fileDialog.dispose();
            return;
        }

        String file = fileDialog.getFile();
        String directory = fileDialog.getDirectory();
        Path internalFiles = directoryUtils.getInternalFilePath();

        moveFile(directory, file, String.valueOf(internalFiles));

        fileDialog.dispose();
    }

    public void exportFiles() {
        DirectoryUtils directoryUtils = new DirectoryUtils();

        FileDialog fileDialog = getFiles("Selecione uma pasta");

        if (fileDialog.getDirectory() == null) {
            fileDialog.dispose();
            return;
        }

        String destiny = fileDialog.getDirectory();
        Path source = directoryUtils.getInternalFilePath();
        moveAllFiles(source, destiny);

        fileDialog.dispose();
    }

    private FileDialog getFiles(String message) {
        File root = new File(System.getProperty("user.home"));
        FileDialog fileDialog = new FileDialog((Frame) null, message, FileDialog.LOAD);

        fileDialog.setDirectory(root.getAbsolutePath());
        fileDialog.setVisible(true);

        return fileDialog;
    }

    private void moveFile(String source, String file, String destiny) {
        Path fullSourcePath = Path.of(source, file);
        Path fullDestinyPath = Path.of(destiny, file);

        try {
            Files.move(fullSourcePath, fullDestinyPath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            outputHandler.writeErr("Erro ao importar o arquivo: ", e);
        }
    }

    private void moveAllFiles(Path source, String destiny) {
        try (Stream<Path> paths = Files.list(source)) {
            paths
                    .filter(Files::isRegularFile)
                    .forEach(file -> moveFile(source.toString(), file.getFileName().toString(), destiny));

        } catch (Exception e) {
            outputHandler.writeErr("Erro ao exportar os arquivos: ", e);
        }
    }


    public String getFormat(String file) {
        StringBuilder sb = new StringBuilder(file);
        int index = sb.lastIndexOf(".");
        return sb.delete(0, index + 1).toString();
    }

}
