package org.example.model;

import org.example.view.util.DirectoryUtils;
import org.example.view.util.Handlers.IOHandler;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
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
        String fileName = getFileName(fileInput);
        String fileOutput = fileName + "." + format;

        try {
            List<String> params;

            if (format.equalsIgnoreCase("ico")) {
                params = buildParams(new String[]{fileInput, "-vf", "scale=256:256", fileOutput});
            } else {
                params = buildParams(new String[]{fileInput, fileOutput});
            }

            ProcessBuilder pb = new ProcessBuilder(params);

            pb.directory(directoryUtils.getInternalFilePath().toFile());

            InputStream inputStream = pb.start().getErrorStream();

            Scanner scanner = new Scanner(inputStream);
            scanner.useDelimiter("\r|\n");

            pb.redirectErrorStream(true);

            Process process = pb.start();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void stringBuilderCut(int indexCut, StringBuilder sb) {
        if (indexCut != -1) {
            sb.delete(indexCut, sb.length());
        }
    }

    private String getFileName(String input) {
        StringBuilder inputFileName = new StringBuilder(input);
        int index = inputFileName.lastIndexOf(".");
        stringBuilderCut(index, inputFileName);

        return inputFileName.toString();
    }

    private List<String> buildParams(String[] input) {
        List<String> result = new ArrayList<>();
        result.add("ffmpeg");
        result.add("-i");
        result.addAll(List.of(input));
        return result;
    }
}
