package bank.domain;

public final class SavingsAccount extends Account {
    private final double interestRate;

    public SavingsAccount(String id, double initialBalance, double interestRate) {
        super(id, initialBalance);
        this.interestRate = interestRate;
    }

    // IMPORTANT : PAS de méthode withdraw ici !
    
    // On implémente SEULEMENT la logique de vérification
    @Override
    protected boolean canWithdraw(double currentBalance, double amountNeeded) {
        // Le solde doit rester positif
        return currentBalance - amountNeeded >= 0;
    }

    public void applyInterest() {
        double interest = this.balance * (this.interestRate / 100.0);
        this.balance += interest;
        // Pas de recordTransaction ici ? Si tu veux le garder, assure-toi d'utiliser la bonne méthode
    }
}