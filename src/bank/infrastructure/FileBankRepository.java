package bank.infrastructure;

import bank.domain.Bank;
import bank.domain.BankRepository;
import bank.domain.BankSerializer;
import bank.domain.errors.PersistenceException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileBankRepository implements BankRepository {
    private final Path path;
    private final BankSerializer serializer;

    public FileBankRepository(Path path, BankSerializer serializer) {
        this.path = path;
        this.serializer = serializer;
    }

    @Override
    public void save(Bank bank) throws PersistenceException {
        try {
            String data = serializer.serialize(bank);
            Files.writeString(path, data);
        } catch (IOException e) {
            throw new PersistenceException("Erreur lors de la sauvegarde", e);
        }
    }

    @Override
    public Bank load() throws PersistenceException {
        try {
            // Si le fichier n'existe pas, on retourne une banque vide ou on lève une erreur.
            // Le TP suggère souvent de gérer le cas fichier inexistant.
            if (!Files.exists(path)) {
                return new Bank(); 
            }
            String data = Files.readString(path);
            return serializer.deserialize(data);
        } catch (IOException e) {
            throw new PersistenceException("Erreur lors du chargement", e);
        }
    }
}