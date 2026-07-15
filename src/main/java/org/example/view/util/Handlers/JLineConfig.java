package org.example.view.util.Handlers;

import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;

public class JLineConfig implements AutoCloseable {
    static Terminal terminal;

    static {
        try {
            terminal = TerminalBuilder.builder().system(true).jna(true).build();
            terminal.enterRawMode();
        } catch (
                IOException e) {
            System.err.println("Um erro ocorreu durante Jline.");
            System.err.println(e.getMessage());
        }


    }

    public static void closeTerminal() throws IOException {
        if (terminal != null) {
            terminal.close();
        }
    }

    @Override
    public void close() throws Exception {
        terminal.close();
    }

    public Terminal getTerminal() {
        return terminal;
    }


}
