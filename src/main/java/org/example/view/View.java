package org.example.view;

import org.example.model.ListItem;
import org.example.view.util.Handlers.OutputHandler;

import java.util.List;

public interface View {

    OutputHandler outputHandler = new OutputHandler();
    int screenLength = 32;

    default String buildMenu(List<ListItem> list,
                             String listName,
                             String message) {

        try{
            return outputHandler.buildMenu(list, listName, message, screenLength);
        } catch (Exception e) {
            outputHandler.writeErr("Ocorreu um erro ao iniciar o menu: ", e);
        }

        return null;
    }

    boolean render();
}
