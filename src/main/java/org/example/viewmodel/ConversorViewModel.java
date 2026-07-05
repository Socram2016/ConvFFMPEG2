package org.example.viewmodel;

import org.example.model.ListItem;

import java.util.List;

public class ConversorViewModel {
    public List<ListItem> getOptions (){
        return List.of(new ListItem[]{
                new ListItem("EXIT", "Voltar"),
                new ListItem("BASIC_CONVERTER", "Conversão básica"),
                new ListItem("ADVANCED_CONVERTER", "Conversão avançada")
        });
    }

    public String getTitle (){
        return "Conversor";
    }

}
