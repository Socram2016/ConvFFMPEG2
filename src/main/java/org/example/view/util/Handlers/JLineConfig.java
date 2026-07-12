package org.example.view.util.Handlers;

import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;

public class JLineConfig implements AutoCloseable {
    static Terminal terminal;
    static LineReader reader;

    static {
        try {
            terminal = TerminalBuilder.builder().system(true).build();
            terminal.enterRawMode();

            reader = LineReaderBuilder.builder().terminal(terminal).build();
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
