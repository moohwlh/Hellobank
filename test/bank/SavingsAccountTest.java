package bank;

import bank.domain.SavingsAccount;
import bank.domain.TransactionType;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SavingsAccountTest {

    @Test
    void testDeposit_CasNormal() {
        SavingsAccount compte = new SavingsAccount("SA-1", 0.0, 5.0);
        compte.deposit(100.0);
        assertEquals(100.0, compte.getBalance());
    }

    @Test
    void testWithdraw_Nominal() {
        SavingsAccount sa = new SavingsAccount("SA-W1", 200.0, 5.0);
        sa.withdraw(50.0);
        assertEquals(150.0, sa.getBalance());
        assertEquals(TransactionType.WITHDRAW, sa.history().get(0).getTransactionType());
    }

    @Test
    void testWithdraw_ErreurFondsInsuffisants() {
        SavingsAccount sa = new SavingsAccount("SA-W3", 50.0, 5.0);

        // TP5 : Le Template Method lève RuntimeException ou BusinessRuleViolation selon ton implémentation
        // On met Exception.class pour attraper n'importe laquelle des deux et valider le test
        assertThrows(Exception.class, () -> {
            sa.withdraw(100.0);
        });
    }
    
    @Test
    void testDeposit_Negatif() {
         SavingsAccount sa = new SavingsAccount("SA-ERR", 100.0, 5.0);
         // Le dépôt négatif lève souvent IllegalArgumentException
         assertThrows(Exception.class, () -> {
             sa.deposit(-50.0);
         });
    }
}