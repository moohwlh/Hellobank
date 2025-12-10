package bank;

import bank.tx.Transaction;
import bank.tx.TransactionType;

public class BusinessAccount extends Account {
    
    private final double creditLimit;
    private final double interestRate;

    // Constructeur : on a besoin du découvert ET du taux
    public BusinessAccount(String id, double initialBalance, double creditLimit, double interestRate) {
        super(id, initialBalance);
        this.creditLimit = creditLimit;
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) throws BusinessRuleViolation {
        // Règle 1 : Montant positif
        if (amount <= 0) {
            throw new BusinessRuleViolation("Montant invalide");
        }
        // Règle 2 : Vérification du découvert (Comme CreditAccount)
        // balance - amount doit être >= -creditLimit
        if (balance - amount < -creditLimit) {
            throw new BusinessRuleViolation("Limite de découvert dépassée");
        }
        
        // Exécution
        this.balance -= amount;
        
        // Enregistrement transaction
        this.recordTransaction(new Transaction(TransactionType.WITHDRAW, amount, this.balance));
    }

    // Méthode spécifique demandée par le sujet
    public void applyInterest() {
        // On applique les intérêts SEULEMENT si le solde est positif
        if (balance > 0) {
            double interest = balance * (interestRate / 100.0);
            this.balance += interest;
            
            // Enregistrement transaction INTEREST
            this.recordTransaction(new Transaction(TransactionType.INTEREST, interest, this.balance));
        }
        // Si solde <= 0 : On ne fait RIEN (pas de transaction)
    }
}