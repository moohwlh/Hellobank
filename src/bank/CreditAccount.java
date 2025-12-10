package bank;
import bank.tx.Transaction;
import bank.tx.TransactionType;
public class CreditAccount extends Account {
    private final double creditLimit;

    public CreditAccount(String id, double initialBalance, double creditLimit){
        super(id, initialBalance);
        this.creditLimit = creditLimit;
    }
    @Override
    public void withdraw(double amount) throws BusinessRuleViolation{
        if (amount<= 0) {
            throw new BusinessRuleViolation("Le montant du retrait doit être positif.");
        }if (balance - amount < -creditLimit){
            throw new BusinessRuleViolation("Limite de crédit dépassée pour ce retrait.");
        } else {
            this.balance -= amount;
            Transaction tx = new Transaction(TransactionType.WITHDRAW, amount, this.balance);
            this.recordTransaction(tx);
        }
    }
    
}
