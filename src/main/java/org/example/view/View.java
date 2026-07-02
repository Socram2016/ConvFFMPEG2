package org.example.view;

import org.example.model.ListItem;
import org.example.view.util.OutputHandler;
import org.jline.consoleui.prompt.ConsolePrompt;
import org.jline.consoleui.prompt.PromptResultItemIF;
import org.jline.consoleui.prompt.builder.ListPromptBuilder;
import org.jline.consoleui.prompt.builder.PromptBuilder;

import java.util.List;
import java.util.Map;

public interface View {

    OutputHandler outputHandler = new OutputHandler();
    int screenLength = 32;


    default void buildLines() {
        outputHandler.writeLn("=".repeat(screenLength));
    }


    default String buildMenu(List<ListItem> list,
                             String listName,
                             String message) {

        int lineLength = screenLength - message.length() - 2;
        int halfLineLength = lineLength / 2;
        String halfLine = "=".repeat(halfLineLength);

        String centerTittle = halfLine + " " + message + " " + halfLine;

        ConsolePrompt prompt = new ConsolePrompt(outputHandler.getTerminal());
        PromptBuilder builder = prompt.getPromptBuilder();

        ListPromptBuilder listBuilder = builder.createListPrompt().name(listName).message(centerTittle);

        for(ListItem item : list) {
            listBuilder.newItem(item.getItemId()).text(item.getItemName()).add();
        }
        listBuilder.addPrompt();

        try {
            Map<String, PromptResultItemIF> result = prompt.prompt(builder.build());

            return result.get(listName).getResult();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Null";
    }



    boolean render();
}
