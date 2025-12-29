package bank.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bank.domain.errors.InvalidAmountException;
import bank.domain.errors.TransferException;
import bank.domain.errors.UnknownAccountException;

public class Bank {
    // TP6 : La Map DOIT être ici
    private Map<String, Account> accounts = new HashMap<>();

    public Bank() {
        // Constructeur vide
    }

    public void addAccount(Account account) {
        this.accounts.put(account.getAccountNumber(), account);
    }

    // TP6 : Obligatoire pour le Serializer
    public List<Account> getAllAccounts() {
        return new ArrayList<>(this.accounts.values());
    }

    public Account getAccount(String id) {
        return accounts.get(id);
    }

    public void transfer(String fromId, String toId, double amount) {
        if (amount <= 0) throw new InvalidAmountException("Montant négatif");
        
        Account from = accounts.get(fromId);
        Account to = accounts.get(toId);

        if (from == null || to == null) throw new UnknownAccountException("Compte introuvable");

        try {
            // Utilise les méthodes protégées d'Account (TP5)
            from.withdraw(amount, TransactionType.TRANSFER_OUT);
            to.deposit(amount, TransactionType.TRANSFER_IN);
            
            // Logger (si tu l'as gardé)
            // Logger.logInfo("Transfert OK...");
        } catch (Exception e) {
            // Logger.logError("Transfert Fail...");
            throw new TransferException("Erreur transfert", e);
        }
    }
}
/* * REPONSES AUX QUESTIONS DU TP 2  :
 * * 1. Que se passe-t-il si le retrait échoue ?
 * R: Dans notre implémentation, le "retrait" (modification du solde) ne se fait 
 * qu'après avoir vérifié la solvabilité. Si la vérification échoue, 
 * une exception est levée AVANT de toucher au solde. L'argent reste sur le compte.
 * * 2. Que se passe-t-il si le dépôt échoue ?
 * R: Comme nous manipulons des objets en mémoire, le dépôt (addition) ne peut techniquement 
 * pas échouer pour des raisons métier (pas de plafond max ici). Si une erreur technique 
 * survenait, elle arriverait avant l'enregistrement des transactions.
 * * 3. Comment garantir qu’aucune transaction incorrecte n’est enregistrée ?
 * R: Nous créons et enregistrons les objets Transaction uniquement à la toute fin 
 * de la méthode (étape 3), une fois que les soldes ont été mis à jour avec succès. 
 * Si une erreur survient avant (étape 1), le code s'arrête et rien n'est écrit dans l'historique.
 * * 4. Où placer la logique métier : dans Bank ou dans les comptes ?
 * R: La logique de transfert est placée dans Bank car elle orchestre une interaction 
 * entre DEUX comptes. Un compte individuel (Account) ne devrait pas avoir la responsabilité 
 * de connaître ou manipuler un autre compte directement.
 */
