package org.example.view.util.Handlers;

import org.example.model.ListItem;
import org.example.view.util.DirectoryUtils;
import org.example.view.util.FileUtils;
import org.example.viewmodel.ViewModel;
import org.jline.consoleui.prompt.ConsolePrompt;
import org.jline.consoleui.prompt.PromptResultItemIF;
import org.jline.consoleui.prompt.builder.ListPromptBuilder;
import org.jline.consoleui.prompt.builder.PromptBuilder;
import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStyle;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.example.view.View.ioHandler;

public class OutputHandler extends JLineConfig {

    public void write(String s) {
        terminal.writer().write(s);
        terminal.flush();
    }

    public void writeLn(String s) {
        terminal.writer().println(s);
        terminal.flush();
    }

    public void writeErr(String err, Exception e) {
        AttributedString redText =
                new AttributedString(err,
                        AttributedStyle.DEFAULT.foreground(AttributedStyle.RED));

        redText.println(terminal);
        terminal.writer().println(e.getMessage());
        terminal.flush();

        try {
            Thread.sleep(2000);
        } catch (Exception ignore) {
        }
    }

    public void writeErr(String err) {
        AttributedString redText = new AttributedString(err, AttributedStyle.DEFAULT.foreground(AttributedStyle.RED));
        redText.println(terminal);
        terminal.flush();
        try {
            Thread.sleep(2000);
        } catch (Exception ignore) {
        }
    }

    public String buildMenu(List<ListItem> list,
                            String listName,
                            String message,
                            int screenLength) {

        String centerTittle = buildTitle(message, screenLength);

        ConsolePrompt prompt = new ConsolePrompt(getTerminal());
        PromptBuilder builder = prompt.getPromptBuilder();

        ListPromptBuilder listBuilder =
                builder.createListPrompt()
                        .name(listName)
                        .message(centerTittle);

        for (ListItem item : list) {
            listBuilder.newItem(item.getItemId())
                    .text(item.getItemName())
                    .add();
        }

        listBuilder.addPrompt();

        try {
            Map<String, PromptResultItemIF> result = prompt.prompt(builder.build());
            return result.get(listName).getResult();
        } catch (Exception e) {
            ioHandler.out().writeErr("Erro ao construir o Menu: ", e);
            return "EXIT";
        }
    }

    public String buildMenu(ViewModel model,
                            int screenLength) {

        return buildMenu(model.getOptions(),
                model.getTittle(),
                model.getTittle(),
                screenLength
        );
    }

    public String buildFileOptions(ViewModel model, int screenLength, String type) {

        String listName = model.getTittle();
        String message = model.getTittle();
        DirectoryUtils directoryUtils = new DirectoryUtils();
        FileUtils fileUtils = new FileUtils();
        List<String> files;

        if (type.equalsIgnoreCase("v")) {
            files = fileUtils.getVideoFiles(directoryUtils.getInternalFilePath());
        } else {
            files = fileUtils.getAllFiles(directoryUtils.getInternalFilePath());
        }

        boolean directoryEmpty = files.isEmpty();

        if (directoryEmpty) {
            message = "Pasta vázia. Importe algo";
        }

        String centerTittle = buildTitle(message, screenLength);

        ConsolePrompt prompt = new ConsolePrompt(terminal);
        PromptBuilder builder = prompt.getPromptBuilder();

        ListPromptBuilder listBuilder =
                builder.createListPrompt()
                        .name(listName)
                        .message(centerTittle);

        listBuilder.newItem("EXIT").text("Voltar").add();

        if (!directoryEmpty) {
            for (String file : files) {
                listBuilder.newItem(file).text(file).add();
            }
        }

        listBuilder.addPrompt();

        try {
            Map<String, PromptResultItemIF> result = prompt.prompt(builder.build());
            return result.get(listName).getResult();
        } catch (IOException e) {
            ioHandler.out().writeErr("Erro ao listar os arquivos: ", e);
            return "EXIT";
        }
    }

    public String buildFileOptions(ViewModel model, int screenLength) {
        return buildFileOptions(model, screenLength, "");
    }


    private String buildTitle(String message, int screenLength) {
        int lineLength = screenLength - message.length() - 2;
        int halfLineLength = lineLength / 2;
        String halfLine = "=".repeat(halfLineLength);

        return halfLine + " " + message + " " + halfLine;
    }

}
