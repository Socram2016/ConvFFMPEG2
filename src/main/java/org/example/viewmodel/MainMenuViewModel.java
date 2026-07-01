package org.example.viewmodel;

public class MainMenuViewModel {
    public MainMenuViewModel() {
    }

    public String getTitle() {
        return "Menu Principal";
    }

    public String[] getOptions() {
        return new String[]{
                "Sair",
                "Converter arquivo",
                "Concatenar video",
                "Importar arquivos",
                "Exportar arquivos"};

    }


    public String choiceProcess(int input) {
        switch (input) {
            case 0 -> {return "EXIT";}
            case 1 -> {return "CONVERTER";}
            case 2 -> {return "CONCAT";}
            case 3 -> {return "IMPORT";}
            case 4 -> {return "EXPORT";}
            default -> {return "CONTINUE";}

        }
    }
}
