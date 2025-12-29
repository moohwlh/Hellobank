package bank;

import bank.tx.Transaction;
import bank.tx.TransactionType;

public class BusinessAccount extends Account {
    
    private final double creditLimit;
    private final double interestRate;

    public BusinessAccount(String id, double initialBalance, double creditLimit, double interestRate) {
        super(id, initialBalance);
        this.creditLimit = creditLimit;
        this.interestRate = interestRate;
    }

    // --- MODIFICATION TP5 : Template Method ---
    // On supprime withdraw() et on implémente canWithdraw() à la place.
    // C'est la seule méthode qui change pour s'adapter au pattern.
    @Override
    protected boolean canWithdraw(double currentBalance, double amountNeeded) {
        // Règle : Le solde restant (après retrait et frais) doit être supérieur ou égal à la limite de découvert (négative)
        // amountNeeded inclut déjà les frais calculés par la classe mère
        return (currentBalance - amountNeeded) >= -this.creditLimit;
    }

    // Cette méthode reste inchangée, elle est spécifique au BusinessAccount
    public void applyInterest() {
        // On applique les intérêts SEULEMENT si le solde est positif
        if (balance > 0) {
            double interest = balance * (interestRate / 100.0);
            this.balance += interest;
            
            // Enregistrement transaction INTEREST
            this.recordTransaction(new Transaction(TransactionType.INTEREST, interest, this.balance));
        }
    }
}