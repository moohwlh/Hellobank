package bank;
import bank.tx.Transaction;
import bank.tx.TransactionType;

public class bank {
    public void transfer(Account from, Account to, double amount) throws BusinessRuleViolation {
        //  1. VERIFICATION DES PRECONDITIONS 
        
        if (from == null || to == null) {
            throw new BusinessRuleViolation("Les comptes doivent exister.");
        }

        if (amount <= 0) {
            throw new BusinessRuleViolation("Le montant du transfert doit être positif.");
        }

        // Vérification de la solvabilité du compte émetteur
        if (from instanceof SavingsAccount && (from.balance - amount < 0)) {
            throw new BusinessRuleViolation("Fonds insuffisants pour le transfert.");
        }

        //  2. EXECUTION 
        
        from.balance -= amount; 
        to.balance += amount;   

        //  3. JOURNALISATION 
        
        // Transaction pour l'émetteur (TRANSFER_OUT)
        from.recordTransaction(new Transaction(
            TransactionType.TRANSFER_OUT, 
            amount, 
            from.balance
        ));

        // Transaction pour le récepteur (TRANSFER_IN)
        to.recordTransaction(new Transaction(
            TransactionType.TRANSFER_IN, 
            amount, 
            to.balance
        ));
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
