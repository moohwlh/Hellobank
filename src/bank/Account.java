package bank;

import bank.strategies.FeePolicy;
import bank.strategies.NoFeePolicy;
import bank.observer.AccountObserver;
import bank.tx.Transaction;
import bank.tx.TransactionType;
import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    protected final String accountNumber;
    protected double balance;
    protected List<Transaction> transactions = new ArrayList<>();
    
    // PATTERN STRATEGY (Gestion des frais)
    protected FeePolicy feePolicy = new NoFeePolicy();

    // PATTERN OBSERVER (Audit)
    private List<AccountObserver> observers = new ArrayList<>();

    protected Account(String accountNumber, double initialBalance){
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    // --- TEMPLATE METHOD (Retrait) ---
    
    // 1. Version publique (Appelée par défaut : Type WITHDRAW)
    public final void withdraw(double amount) {
        withdraw(amount, TransactionType.WITHDRAW);
    }

    // 2. Version protégée (Accessible par Bank : Type personnalisable)
    protected final void withdraw(double amount, TransactionType type) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du retrait doit être positif.");
        }

        // Etape A : Calcul des frais
        double fees = this.feePolicy.computeFee(amount);
        double totalToDebit = amount + fees;

        // Etape B : Vérification (Hook délégué aux enfants)
        if (!canWithdraw(this.balance, totalToDebit)) {
            throw new RuntimeException("Fonds insuffisants pour le retrait de " + totalToDebit);
        }

        // Etape C : Exécution
        this.balance -= totalToDebit;
        
        // Etape D : Journalisation avec le bon type
        Transaction tx = new Transaction(type, amount, this.balance);
        this.recordTransaction(tx);
    }

    // Méthode abstraite que les enfants doivent implémenter
    protected abstract boolean canWithdraw(double currentBalance, double amountNeeded);

    // --- DEPOT ---

    public final void deposit(double amount) {
        deposit(amount, TransactionType.DEPOSIT);
    }

    protected final void deposit(double amount, TransactionType type) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du dépôt doit être positif.");
        }
        this.balance += amount;
        
        Transaction tx = new Transaction(type, amount, this.balance);
        this.recordTransaction(tx);
    }

    // --- GESTION DES TRANSACTIONS ET OBSERVERS ---

    protected void recordTransaction(Transaction tx) {
        this.transactions.add(tx);
        // Notification des observateurs
        for (AccountObserver observer : observers) {
            observer.onTransaction(this, tx);
        }
    }

    public void addObserver(AccountObserver observer) {
        this.observers.add(observer);
    }

    public void setFeePolicy(FeePolicy feePolicy) {
        this.feePolicy = feePolicy;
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