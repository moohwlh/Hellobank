package bank.infrastructure;

import bank.domain.Bank;
import bank.domain.BankRepository; 
import bank.domain.errors.PersistenceException;

public class InMemoryBankRepository implements BankRepository {
    
    // On garde la banque en mémoire vive (RAM)
    private Bank savedBank;

    @Override
    public void save(Bank bank) throws PersistenceException {
        // On simule une sauvegarde en clonant ou stockant la référence
        // Pour faire simple ici, on stocke la référence
        this.savedBank = bank; 
        System.out.println("[InMemory] Banque sauvegardée en mémoire.");
    }

    @Override
    public Bank load() throws PersistenceException {
        if (this.savedBank == null) {
            throw new PersistenceException("Aucune banque en mémoire !");
        }
        System.out.println("[InMemory] Banque chargée depuis la mémoire.");
        return this.savedBank;
    }
}