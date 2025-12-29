package bank.domain;

public class CreditAccount extends Account {
    private final double creditLimit; // Ex: 500 (signifie qu'on peut descendre à -500)

    public CreditAccount(String id, double initialBalance, double creditLimit) {
        super(id, initialBalance);
        this.creditLimit = creditLimit;
    }

    @Override
    protected boolean canWithdraw(double currentBalance, double amountNeeded) {
        // On vérifie si on reste dans la limite du découvert
        // Ex: Solde 100, Retrait 200 (Total needed). 100 - 200 = -100.
        // Si la limite est 500 (donc jusqu'à -500), c'est bon.
        return (currentBalance - amountNeeded) >= -creditLimit;
    }
}