package bank;

import bank.tx.Transaction;
import bank.tx.TransactionType;

public final class SavingsAccount extends Account {
    private final double interestRate;
    public SavingsAccount(String id , double initialBalance, double interestRate){
        super(id, initialBalance);
        this.interestRate = interestRate;
    }
    public void applyInterest(){
        double calculatedInterest = this.balance * (this.interestRate / 100.0); 
        this.balance += calculatedInterest;
        Transaction tx = new Transaction(TransactionType.INTEREST, calculatedInterest, this.balance);
        this.recordTransaction(tx);
    }
    @Override
    public void withdraw(double amount) throws BusinessRuleViolation {
        if (amount <= 0)
        throw new BusinessRuleViolation("Le montant du retrait doit être positif.");
        if (balance - amount < 0) {
            throw new BusinessRuleViolation("Fonds insuffisants pour ce retrait.");
        } else {
            this.balance -= amount;
            Transaction tx = new Transaction(TransactionType.WITHDRAW, amount, this.balance);
            this.recordTransaction(tx);
        }
    }


    
}
