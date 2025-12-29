package bank;

import org.junit.jupiter.api.Test;

import bank.infrastructure.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class LoggerTest {

    @Test
    void testLogCreation() throws IOException {
        // On écrit un message de test
        String testMessage = "Test de log " + System.currentTimeMillis();
        Logger.logInfo(testMessage);

        // On relit le fichier bank.log
        Path path = Path.of("bank.log");
        assertTrue(Files.exists(path), "Le fichier bank.log doit exister");

        List<String> lines = Files.readAllLines(path);
        
        // On vérifie que la dernière ligne contient bien notre message et le niveau INFO
        boolean found = false;
        for (String line : lines) {
            if (line.contains(testMessage) && line.contains("INFO")) {
                found = true;
                break;
            }
        }
        assertTrue(found, "Le fichier de log doit contenir le message écrit");
    }
}