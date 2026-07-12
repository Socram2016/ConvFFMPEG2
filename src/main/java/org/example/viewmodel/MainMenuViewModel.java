package org.example.viewmodel;

import org.example.model.ListItem;
import java.util.List;

public class MainMenuViewModel implements ViewModel{
    public MainMenuViewModel() {}

    @Override
    public String getTittle() {
        return "Menu Principal";
    }

    @Override
    public List<ListItem> getOptions() {
        return List.of(
                new ListItem("EXIT", "Sair"),
                new ListItem("CONVERTER", "Converter"),
                new ListItem("CONCAT", "Concatenar"),
                new ListItem("IMPORT", "Importar"),
                new ListItem("EXPORT", "Exportar")
        );
    }
}
