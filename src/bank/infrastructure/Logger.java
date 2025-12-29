package bank.infrastructure;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static final Path LOG_FILE = Path.of("bank.log");
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void logInfo(String message) {
        write("INFO", message);
    }

    public static void logError(String message) {
        write("ERROR", message);
    }

    private static void write(String level, String message) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        String line = String.format("[%s] %s %s%n", timestamp, level, message);
        
        try {
            Files.writeString(LOG_FILE, line, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Impossible d'écrire dans le log : " + e.getMessage());
        }
    }
}