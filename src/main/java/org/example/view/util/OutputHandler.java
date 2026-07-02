package org.example.view.util;

import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStyle;

public class OutputHandler extends JLineConfig {

    public static void write(String s) {
        terminal.writer().write(s);
        terminal.flush();
    }

    public void writeLn(String s) {
        terminal.writer().println(s);
        terminal.flush();
    }

    public void writeErr(String err, Exception e) {
        AttributedString redText = new AttributedString(err, AttributedStyle.DEFAULT.foreground(AttributedStyle.RED));
        redText.println(terminal);
        terminal.writer().println(e.getMessage());
        terminal.flush();
    }

    public void writeErr(String err) {
        AttributedString redText = new AttributedString(err, AttributedStyle.DEFAULT.foreground(AttributedStyle.RED));
        redText.println(terminal);
        terminal.flush();
    }


}
