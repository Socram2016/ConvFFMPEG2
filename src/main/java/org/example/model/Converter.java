package org.example.model;

import org.example.view.util.DirectoryUtils;
import org.example.view.util.FileUtils;
import org.example.view.util.Handlers.IOHandler;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class Converter {

    public void changeImageFormat(String inputFile, String format) {
        FileUtils fileUtils = new FileUtils();

        String inputFileFormat = fileUtils.getFormat(inputFile);

        if (inputFileFormat.equalsIgnoreCase(format)) return;

        String fileName = getFileName(inputFile);
        String fileOutput = fileName + "." + format;
        List<String> params = buildParams("IMAGE", new String[]{inputFile, fileOutput}, "Change");

        CompletableFuture<Void> future = CompletableFuture.runAsync(
                () -> convert(params));

        System.out.println("\u001B[?1049l");
        System.out.print("\u001B[H\u001B[2J\u001B[3J");

        animation(future);
    }

    public void changeVideoFormat(String inputFile, String format) {
        FileUtils fileUtils = new FileUtils();

        String inputFileFormat = fileUtils.getFormat(inputFile);

        if (inputFileFormat.equalsIgnoreCase(format)) return;

        String fileName = getFileName(inputFile);
        String fileOutput = fileName + "." + format;
        List<String> params = buildParams("VIDEO", new String[]{inputFile, fileOutput}, "Change");


        CompletableFuture<Void> future = CompletableFuture.runAsync(
                () -> convert(params));

        animation(future);
    }

    private void animation(CompletableFuture<Void> future) {
        System.out.println("\u001B[?1049l");
        System.out.print("\u001B[H\u001B[2J\u001B[3J");

        try (IOHandler ioHandler = new IOHandler()) {
            String[] symbols = new String[]{
                    "[*   ]",
                    "[**  ]",
                    "[*** ]",
                    "[****]"
            };
            int i = 0;

            while (!future.isDone()) {
                ioHandler.out().write("\rConvertendo: " + symbols[i % symbols.length]);
                i++;

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }


    }

    private void convert(List<String> params) {
        initProcess(params);
    }

    private void initProcess(List<String> params) {
        try {
            DirectoryUtils directoryUtils = new DirectoryUtils();

            ProcessBuilder pb = new ProcessBuilder(params);

            pb.directory(directoryUtils.getInternalFilePath().toFile());

            pb.redirectErrorStream(true);

            Process process = pb.start();

            process.waitFor();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void concatVideo(String video1, String video2, String outputFormat) {
        List<String> params = buildParams(new String[]{video1, video2, outputFormat}, "Concat");

        CompletableFuture<Void> future = CompletableFuture.runAsync(() ->
                concat(params));

        animation(future);
    }

    private void concat(List<String> params) {
        initProcess(params);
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

    private List<String> buildParams(String typeInput, String[] input, String type) {
        FileUtils fileUtils = new FileUtils();
        boolean isImage;
        boolean outputIco;

        boolean isVideo;
        boolean output3gp;

        List<String> result = new ArrayList<>();

        result.add("ffmpeg");
        result.add("-i");

        if (type.equalsIgnoreCase("Change")) {
            isImage = typeInput.equalsIgnoreCase("IMAGE");
            outputIco = fileUtils.getFormat(input[input.length - 1]).equalsIgnoreCase("ico");

            isVideo = typeInput.equalsIgnoreCase("VIDEO");
            output3gp = fileUtils.getFormat(input[input.length - 1]).equalsIgnoreCase("3gp");
            if (isImage && outputIco) {
                result.add(input[0]);
                result.add("-vf");
                result.add("scale=256:256");
                result.addAll(List.of(Arrays.copyOfRange(input, 1, input.length)));
                return result;
            }

            if (isVideo && output3gp) {
                result.add(input[0]);
                result.add("-c:v");
                result.add("libx264");
                result.add("-c:a");
                result.add("aac");
                result.addAll(List.of(Arrays.copyOfRange(input, 1, input.length)));
                return result;
            }
        }

        if (type.equalsIgnoreCase("Concat")) {
            LocalDateTime now = LocalDateTime.now();
            String outputName = now.getYear() + "." +
                    now.getMonthValue() + "." +
                    now.getDayOfMonth() + "_" +
                    now.getHour() + ":" +
                    now.getMinute() + ":" +
                    now.getSecond() + "." + input[2];

            result.add(input[0]);
            result.add("-i");
            result.add(input[1]);
            result.add("-filter_complex");
            result.add("[0:v]scale=1280:720,setsar=1[v0]; [1:v]scale=1280:720,setsar=1[v1]; [v0][0:a][v1][1:a] concat=n=2:v=1:a=1 [v][a]");
            result.add("-map");
            result.add("[v]");
            result.add("-map");
            result.add("[a]");
            result.add(outputName);
            return result;
        }

        result.addAll(List.of(input));
        return result;
    }

    private List<String> buildParams(String[] input, String type) {
        return buildParams("", input, type);
    }

}
