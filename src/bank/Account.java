package bank;
import java.util.ArrayList;
import java.util.List;
import bank.tx.Transaction;
import bank.tx.TransactionType;

public abstract class Account {
    protected final String accountNumber;
    protected double balance;
    protected List<Transaction> transactions = new ArrayList<>();
   
    protected Account(String accountNumber, double initialBalance){
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }
    public final void deposit(double amount) throws BusinessRuleViolation{
        if (amount <= 0) {
            throw new BusinessRuleViolation("Le montant du dépot doit être positif.");
        }
        this.balance += amount;
        Transaction tx = new Transaction(TransactionType.DEPOSIT, amount, this.balance);
            this.recordTransaction(tx);
    }

    public abstract void withdraw(double amount);

    protected void recordTransaction(Transaction tx) {
    this.transactions.add(tx);
}
    public List<Transaction> history() {
    return new ArrayList<>(this.transactions);
}
    public final String getAccountNumber() {
        return this.accountNumber;
    }
    public final double getBalance(){
        return this.balance;
    }
}
