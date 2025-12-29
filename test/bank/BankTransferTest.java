package bank;

import bank.domain.Bank;
import bank.domain.CreditAccount;
import bank.domain.SavingsAccount;
import bank.domain.TransactionType;
import bank.domain.errors.TransferException;
import bank.domain.errors.UnknownAccountException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankTransferTest {

    @Test
    void testTransfer_Success() {
        Bank bank = new Bank();
        SavingsAccount source = new SavingsAccount("SA-SRC", 500.0, 2.0);
        CreditAccount dest = new CreditAccount("CA-DEST", 0.0, 500.0);
        
        bank.addAccount(source);
        bank.addAccount(dest);

        bank.transfer("SA-SRC", "CA-DEST", 100.0);

        assertEquals(400.0, source.getBalance());
        assertEquals(100.0, dest.getBalance());
        
        // Ce test passe maintenant car Account.java utilise le type passé en paramètre !
        assertEquals(TransactionType.TRANSFER_OUT, source.history().get(0).getTransactionType());
    }

    @Test
    void testTransfer_Echec() {
        Bank bank = new Bank();
        SavingsAccount source = new SavingsAccount("SA-LOW", 50.0, 2.0);
        CreditAccount dest = new CreditAccount("CA-DEST", 0.0, 500.0);
        
        bank.addAccount(source);
        bank.addAccount(dest);

        assertThrows(TransferException.class, () -> {
            bank.transfer("SA-LOW", "CA-DEST", 100.0);
        });
        
        assertEquals(50.0, source.getBalance());
    }
}