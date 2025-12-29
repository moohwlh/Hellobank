package bank;

import bank.domain.BusinessAccount;
import bank.domain.TransactionType;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BusinessAccountTest {

    @Test
    void testWithdraw_Nominal() {
        BusinessAccount ba = new BusinessAccount("BA-1", 100.0, 500.0, 2.0);
        ba.withdraw(50.0);
        assertEquals(50.0, ba.getBalance());
        assertEquals(TransactionType.WITHDRAW, ba.history().get(0).getTransactionType());
    }

    @Test
    void testWithdraw_Depassement() {
        BusinessAccount ba = new BusinessAccount("BA-ERR", 0.0, 500.0, 2.0);
        
        // On vérifie qu'une exception est levée (RuntimeException via le Template Method)
        assertThrows(Exception.class, () -> {
            ba.withdraw(501.0);
        });
    }

    @Test
    void testApplyInterest_Positif() {
        BusinessAccount ba = new BusinessAccount("BA-POS", 100.0, 500.0, 10.0);
        ba.applyInterest();
        assertEquals(110.0, ba.getBalance());
    }
}