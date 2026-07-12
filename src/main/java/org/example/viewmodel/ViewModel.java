package org.example.viewmodel;

import org.example.model.ListItem;

import java.util.List;

public interface ViewModel {
    String getTittle();
    List<ListItem> getOptions();
}
