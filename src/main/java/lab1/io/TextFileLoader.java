package lab1.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextFileLoader {
    public String load(Path path) throws IOException {
        return Files.readString(path);
    }
}

