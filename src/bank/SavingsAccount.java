package bank;

public final class SavingsAccount extends Account {
    private final double interestRate;

    public SavingsAccount(String id , double initialBalance, double interestRate){
        super(id, initialBalance);
        this.interestRate = interestRate;
    }
    public void applyInterest(){
        this.balance += balance * interestRate / 100;
    }
    @Override
    public void withdraw(double amount) throws BusinessRuleViolation {
        if (amount <= 0)
        throw new BusinessRuleViolation("Le montant du retrait doit être positif.");
        if (balance - amount < 0) {
            throw new BusinessRuleViolation("Fonds insuffisants pour ce retrait.");
        } else {
            this.balance -= amount;
        }
    }


    
}
