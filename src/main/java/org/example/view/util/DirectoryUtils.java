package org.example.view.util;

import java.nio.file.Path;
import java.nio.file.Paths;

public class DirectoryUtils {

    public Path getInternalFilePath() {
        String userHome = System.getProperty("user.home");
        return Paths.get(userHome, "ConvFFMPEG2", "Files");
    }
}
