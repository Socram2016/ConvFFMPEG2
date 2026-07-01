package org.example.view;

import org.example.view.util.OutputHandler;

public interface View {

    OutputHandler outputHandler = new OutputHandler();
    int screenLength = 32;

    default void buildTitle(String title) {
        int lineLength = screenLength-title.length()-2;
        int halfLineLength = lineLength/2;
        String halfLine = "=".repeat(halfLineLength);

        outputHandler.writeLn(halfLine +  " " + title + " " + halfLine);
    }

    default void buildLines() {
        outputHandler.writeLn("=".repeat(screenLength));
    }


    default void buildOptions(String[] options) {
        for (int i = 0; i < options.length; i++) {
            int symbolsCount = 4;
            int blackSpaces = screenLength-symbolsCount-options[i].length();
            if (blackSpaces < 0) blackSpaces = 0;
            outputHandler.writeLn( "|"+ i + "-" + options[i] + " ".repeat(blackSpaces) + "|");
        }
    }


    boolean render();
}
