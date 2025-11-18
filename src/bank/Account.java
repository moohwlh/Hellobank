package bank;

public abstract class Account {
    protected final String accountNumber;
    protected double balance;
    
    protected Account(String accountNumber, double initialBalance){
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }
    public final void deposit(double amount) throws BusinessRuleViolation{
        if (amount <= 0) {
            throw new BusinessRuleViolation("Le montant du dépot doit être positif.");
        }
        this.balance += amount;
    }
    public abstract void withdraw(double amount);
    
    public final String getAccountNumber() {
        return this.accountNumber;
    }
    public final double getBalance(){
        return this.balance;
    }
}
