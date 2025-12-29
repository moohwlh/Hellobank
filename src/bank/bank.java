package bank;
import bank.errors.*;
import bank.errors.InvalidAmountException;
import bank.errors.TransferException;
import bank.errors.UnknownAccountException;
import bank.tx.Transaction;
import bank.tx.TransactionType;

public class Bank {

    private java.util.Map<String, Account> accounts = new java.util.HashMap<>();

    public void addAccount(Account account) {
        this.accounts.put(account.getAccountNumber(), account);
    }

    public void transfer(String fromId, String toId, double amount) {
        // 1. Validation basique
        if (amount <= 0) {
            throw new InvalidAmountException("Le montant doit être positif.");
        }

        // 2. Récupération des comptes (On vérifie s'ils existent dans la Map)
        Account from = accounts.get(fromId);
        Account to = accounts.get(toId);

        if (from == null || to == null) {
            throw new UnknownAccountException("Compte émetteur ou destinataire introuvable.");
        }

        // 3. Exécution atomique avec Logger
        try {
            // On utilise les méthodes métier (plus de calculs directs ici !)
            from.withdraw(amount); 
            to.deposit(amount);

            // SUCCÈS : On loggue l'info
            Logger.logInfo("Transfert OK : " + amount + " de " + fromId + " vers " + toId);

        } catch (Exception e) {
            // ECHEC : On loggue l'erreur
            Logger.logError("Echec transfert de " + fromId + " vers " + toId);
            throw new TransferException("Le transfert a échoué : " + e.getMessage(), e);        
    }
} }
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
