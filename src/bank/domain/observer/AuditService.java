package bank.domain.observer;

import bank.domain.Account;
import bank.domain.Transaction;
import bank.infrastructure.Logger;

public class AuditService implements AccountObserver {
    
    @Override
    public void onTransaction(Account account, Transaction transaction) {
        String message = String.format("AUDIT: Compte %s -> %s de %.2f", 
                                       account.getAccountNumber(), 
                                       transaction.getTransactionType(), 
                                       transaction.getAmount());
        
        // On affiche dans la console et on loggue
        System.out.println(message);
        Logger.logInfo(message);
    }
}