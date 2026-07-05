package org.example.view;

import org.example.Navigation.ScreenManager;
import org.example.view.util.InputHandler;
import org.example.view.util.OutputHandler;
import org.example.viewmodel.BasicConverterViewModel;

import java.io.IOException;

public class BasicConverterView implements View{
    BasicConverterViewModel basicConverterViewModel;
    OutputHandler outputHandler;
    InputHandler inputHandler;
    ScreenManager screenManager;

    public BasicConverterView(BasicConverterViewModel basicConverterViewModel,
                              OutputHandler outputHandler,
                              InputHandler inputHandler,
                              ScreenManager screenManager) {
        this.basicConverterViewModel = basicConverterViewModel;
        this.outputHandler = outputHandler;
        this.inputHandler = inputHandler;
        this.screenManager = screenManager;
    }

    @Override
    public boolean render() {
        try {
            String fileInput = outputHandler.buildOptions("Escolha o arquivo" ,screenLength);
        } catch (IOException e) {
            outputHandler.writeErr("Erro ao Conseguir lista de arquivos: ", e);
        }
        return  false;
    }
}
