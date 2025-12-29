package bank;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import bank.domain.CreditAccount;
import bank.domain.TransactionType;

class CreditAccountTest {

    //  TEST DU RETRAIT

    @Test
    void testWithdraw_AutoriseDansLaLimite() throws BusinessRuleViolation {
        // 1. Arrange : Compte avec 0€ et un découvert autorisé de 500€
        CreditAccount ca = new CreditAccount("CA-1", 0.0, 500.0);

        // 2. Act : On retire 100€ (on passe à -100)
        ca.withdraw(100.0);

        // 3. Assert
        assertEquals(-100.0, ca.getBalance(), "Le solde doit être -100.0");
        
        // Vérifie la transaction
        assertEquals(TransactionType.WITHDRAW, ca.history().get(0).getTransactionType());
    }

    @Test
    void testWithdraw_CasLimite_MaxDecouvert() throws BusinessRuleViolation {
        // 1. Arrange : Compte à 0, découvert 500
        CreditAccount ca = new CreditAccount("CA-LIMIT", 0.0, 500.0);

        // 2. Act : On retire exactement 500€ (on atteint la limite)
        ca.withdraw(500.0);

        // 3. Assert
        assertEquals(-500.0, ca.getBalance());
    }

    @Test
    void testWithdraw_Erreur_DepassementLimite() {
        // 1. Arrange : Compte à 0, découvert 500
        CreditAccount ca = new CreditAccount("CA-ERR", 0.0, 500.0);

        // 2. Act & Assert : On essaie de retirer 501€ (Interdit !)
        assertThrows(BusinessRuleViolation.class, () -> {
            ca.withdraw(501.0);
        });
    }
}