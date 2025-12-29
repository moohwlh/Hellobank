package bank.domain;

import java.time.LocalDateTime;

public final class Transaction {
    private final TransactionType type;
    private final double amount;
    private final double postBalance;
    private final java.time.LocalDateTime timestamp = java.time.LocalDateTime.now();
 
 public Transaction(TransactionType type, double amount, double postBalance){
     this.type = type;
     this.amount = amount;
     this.postBalance = postBalance;
 }
 public  TransactionType getTransactionType(){
     return type;
 }
    public double getAmount(){
        return amount;
    }
    public double getPostBalance(){
        return postBalance;
    }
    public java.time.LocalDateTime getTimestamp(){
        return timestamp;
    }
    @Override
public String toString () {
// TODO : format lisible
return "Transaction["+type+" de "+amount+"€, solde apres : "+postBalance+"€, le "+timestamp+"]";


}}
