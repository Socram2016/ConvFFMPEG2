package org.example.view;

import org.example.Navigation.ScreenManager;
import org.example.view.util.Handlers.IOHandler;
import org.example.viewmodel.BasicConverterViewModel;
import java.io.IOException;

public class BasicConverterView implements View{
    BasicConverterViewModel basicConverterViewModel;
    IOHandler ioHandler;
    ScreenManager screenManager;

    public BasicConverterView(BasicConverterViewModel basicConverterViewModel,
                              IOHandler ioHandler,
                              ScreenManager screenManager) {
        this.basicConverterViewModel = basicConverterViewModel;
        this.ioHandler = ioHandler;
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
