package bank.infrastructure;

import bank.domain.Account;
import bank.domain.Bank;
import bank.domain.BankSerializer;
import bank.domain.BusinessAccount;
import bank.domain.CreditAccount;
import bank.domain.SavingsAccount;

import java.util.List;

public class TextBankSerializer implements BankSerializer {

    @Override
    public String serialize(Bank bank) {
        StringBuilder sb = new StringBuilder();
        // Attention : il faut que Bank ait la méthode getAllAccounts() (voir étape suivante)
        for (Account acc : bank.getAllAccounts()) {
            sb.append("ACCOUNT;");
            
            // Détection du type
            if (acc instanceof SavingsAccount) {
                sb.append("SAVINGS;");
            } else if (acc instanceof BusinessAccount) {
                sb.append("BUSINESS;");
            } else if (acc instanceof CreditAccount) {
                sb.append("CREDIT;");
            }
            
            // Ajout ID et Solde
            sb.append(acc.getAccountNumber()).append(";");
            sb.append(acc.getBalance()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public Bank deserialize(String data) {
        Bank bank = new Bank();
        String[] lines = data.split("\n");
        
        for (String line : lines) {
            if (line.trim().isEmpty()) continue; // On ignore les lignes vides
            
            String[] parts = line.split(";");
            if (parts[0].equals("ACCOUNT") && parts.length >= 4) {
                String type = parts[1];
                String id = parts[2];
                double balance = Double.parseDouble(parts[3]);
                
                // Reconstruction des comptes
                // (Valeurs par défaut pour taux/limites car le format TP6 est simplifié)
                switch (type) {
                    case "SAVINGS":
                        bank.addAccount(new SavingsAccount(id, balance, 2.0));
                        break;
                    case "BUSINESS":
                        bank.addAccount(new BusinessAccount(id, balance, 500.0, 2.0));
                        break;
                    case "CREDIT":
                        bank.addAccount(new CreditAccount(id, balance, 500.0));
                        break;
                }
            }
        }
        return bank;
    }
}