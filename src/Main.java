import bank.HelloBank;
import bank.Account;
import bank.SavingsAccount;
import bank.CreditAccount;
import bank.BusinessRuleViolation;
public class Main {
    public static void main(String[]args){
        Account a1 = new SavingsAccount ("SA-1001", 200.0, 0.018);
        Account a2 = new CreditAccount ("CA-9001",0.0, 500.0);
        HelloBank.info();
        try {
            a1.deposit(50);
            a1.withdraw(20);
            a2.withdraw(100);

            System.out.printf("[Savings %s] Solde: %.2f%n", a1.getAccountNumber(), a1.getBalance());
            System.out.printf("[Credit %s] Solde: %.2f%n", a2.getAccountNumber(), a2.getBalance());
        } catch ( BusinessRuleViolation e){
            System.out.println("Erreur: " + e.getMessage() );
        }
        HelloBank b = new HelloBank("Ecobank","Pau", 2019);
        b.greetCustomer("Alice");
        HelloBank c = new HelloBank("MyBank","Paris",1899);
        c.greetCustomer("Fouad");
    }}
    
