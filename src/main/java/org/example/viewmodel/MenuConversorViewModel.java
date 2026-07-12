package org.example.viewmodel;

import org.example.model.ListItem;

import java.util.List;

public class MenuConversorViewModel implements ViewModel {

    @Override
    public String getTittle (){
        return "Conversor";
    }

    @Override
    public List<ListItem> getOptions (){
        return List.of(
                new ListItem("EXIT", "Voltar"),
                new ListItem("BASIC_CONVERTER", "Conversão básica"),
                new ListItem("ADVANCED_CONVERTER", "Conversão avançada")
        );
    }

}
