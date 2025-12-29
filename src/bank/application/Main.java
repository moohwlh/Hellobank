package bank.application;

import bank.domain.Bank;
import bank.domain.SavingsAccount;
import bank.domain.BankRepository;
import bank.infrastructure.FileBankRepository;
import bank.infrastructure.TextBankSerializer;
import bank.infrastructure.InMemoryBankRepository;

import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("=== TP7 : Démarrage UPPA Bank ===");

            // 1. Choix du Repository (Exercice 2 : on peut switcher facilement)
            // Pour le fichier :
            BankRepository repo = new FileBankRepository(Path.of("bank_tp7.txt"), new TextBankSerializer());
            // Pour la mémoire (test) :
            // BankRepository repo = new InMemoryBankRepository();

            // 2. Création et manipulation (Logique Métier)
            Bank bank = new Bank();
            bank.addAccount(new SavingsAccount("SA-TP7", 500.0, 2.0));
            
            System.out.println("Compte ajouté. Solde : " + bank.getAccount("SA-TP7").getBalance());

            // 3. Sauvegarde (Persistence)
            repo.save(bank);
            
            // 4. Rechargement pour prouver que ça marche
            Bank loadedBank = repo.load();
            System.out.println("Banque rechargée. Comptes : " + loadedBank.getAllAccounts().size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}