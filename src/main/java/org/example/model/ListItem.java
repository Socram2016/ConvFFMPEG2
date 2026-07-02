package org.example.model;

public record ListItem(String optionId, String optionName) {

    public String getItemId() {
        return optionId;
    }

    public String getItemName() {
        return optionName;
    }

}
