package org.example.view.util;

public class InputHandler extends JLineConfig {

    OutputHandler outputHandler = new OutputHandler();

    public InputHandler() {}

    /*public int readInt() {
        String input = reader.readLine("> ");

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            outputHandler.writeErr("Erro: Por gentileza, insira um número inteiro.");
        }
        return 0;

    }

    public String readString(String prompt) {
        return "";
    }*/

}
