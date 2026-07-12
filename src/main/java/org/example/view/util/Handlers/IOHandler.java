package org.example.view.util.Handlers;

public class IOHandler implements AutoCloseable {
    OutputHandler outputHandler;
    InputHandler inputHandler;

    public IOHandler() {
        outputHandler = new OutputHandler();
        inputHandler = new InputHandler();
    }

    public InputHandler in() {
        return inputHandler;
    }

    public OutputHandler out() {
        return outputHandler;
    }

    @Override
    public void close() {}
}
