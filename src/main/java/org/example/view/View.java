package org.example.view;

import org.example.view.util.Handlers.IOHandler;

public interface View {

    IOHandler ioHandler = new IOHandler();
    int screenLength = 32;


    default int getScreeLength() {
        return screenLength;
    }


    boolean render();
}
