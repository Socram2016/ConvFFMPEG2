package org.example.model;

import org.example.view.util.DirectoryUtils;
import org.example.view.util.Handlers.IOHandler;

import java.util.concurrent.CompletableFuture;

public class Converter {

    public void changeImageFormat(String fileInput, String format) {

        IOHandler ioHandler = new IOHandler();

        CompletableFuture<Void> future = CompletableFuture.runAsync(
                () -> convert(fileInput, format));


        String[] symbols = new String[]{
                "[*   ]",
                "[**  ]",
                "[*** ]",
                "[****]"
        };
        int i = 0;

        System.out.println("\u001B[?1049l");
        System.out.print("\u001B[H\u001B[2J\u001B[3J");

        while (!future.isDone()) {
            ioHandler.out().writeLn("\r" + symbols[i % symbols.length]);
            i++;

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void convert(String fileInput, String format) {
        DirectoryUtils directoryUtils = new DirectoryUtils();

        try {

            StringBuilder inputFileName = new StringBuilder(fileInput);
            int index = inputFileName.lastIndexOf(".");

            if (index != -1) {
                inputFileName.delete(index, inputFileName.length());
            }

            ProcessBuilder pb = new ProcessBuilder("ffmpeg", "-i", fileInput, inputFileName + "." + format);

            pb.directory(directoryUtils.getInternalFilePath().toFile());
            pb.redirectErrorStream(true);

            Process process = pb.start();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
