package org.example.viewmodel;

import org.example.model.ListItem;
import java.util.List;

public class MainMenuViewModel {
    public MainMenuViewModel() {}

    public String getTitle() {
        return "Menu Principal";
    }

    public List<ListItem> getOptions() {
        return List.of(new ListItem[]{
                new ListItem("EXIT", "Sair"),
                new ListItem("CONVERTER", "Converter"),
                new ListItem("CONCAT", "Concatenar"),
                new ListItem("IMPORT", "Importar"),
                new ListItem("EXPORT", "Exportar")
        });
    }
}
