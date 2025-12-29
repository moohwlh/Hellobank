package bank.domain;

public interface BankSerializer {
    String serialize(Bank bank);
    Bank deserialize(String data);
}