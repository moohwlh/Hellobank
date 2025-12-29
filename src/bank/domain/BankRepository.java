package bank.domain;

import bank.domain.errors.PersistenceException;

public interface BankRepository {
    void save(Bank bank) throws PersistenceException;
    Bank load() throws PersistenceException;
}