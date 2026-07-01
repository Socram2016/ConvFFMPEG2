package org.example.view;

import org.example.view.util.InputHandler;
import org.example.view.util.OutputHandler;
import org.example.viewmodel.ConversorViewModel;

public class ConversorView implements View{
    ConversorViewModel conversorViewModel;
    InputHandler inputHandler;
    OutputHandler outputHandler;


    public ConversorView(ConversorViewModel conversorViewModel, InputHandler inputHandler, OutputHandler outputHandler) {
        this.conversorViewModel = conversorViewModel;
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
    }

    @Override
    public boolean render() {
        buildTitle(conversorViewModel.getTitle());

        buildOptions(conversorViewModel.getOptions());

        buildLines();

        int choice = inputHandler.readInt();

        return false;
    }
}
