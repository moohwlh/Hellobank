package bank;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import bank.tx.TransactionType;

class BusinessAccountTest {

    // --- 5.1 Tests de withdraw ---

    @Test
    void testWithdraw_Nominal() throws BusinessRuleViolation {
        // Compte avec 100€ et découvert 500€
        BusinessAccount ba = new BusinessAccount("BA-1", 100.0, 500.0, 2.0);
        
        // On retire 50€
        ba.withdraw(50.0);
        
        assertEquals(50.0, ba.getBalance());
        assertEquals(TransactionType.WITHDRAW, ba.history().get(0).getTransactionType());
    }

    @Test
    void testWithdraw_Limite() throws BusinessRuleViolation {
        // Cas limite : On atteint exactement le découvert autorisé
        BusinessAccount ba = new BusinessAccount("BA-LIM", 0.0, 500.0, 2.0);
        
        // Solde 0 - 500 = -500 (Autorisé car limite est 500)
        ba.withdraw(500.0);
        
        assertEquals(-500.0, ba.getBalance());
    }

    @Test
    void testWithdraw_Depassement() {
        // Cas d'erreur : On dépasse la limite
        BusinessAccount ba = new BusinessAccount("BA-ERR", 0.0, 500.0, 2.0);
        
        assertThrows(BusinessRuleViolation.class, () -> {
            ba.withdraw(501.0);
        });
    }

    // --- 5.2 Tests de applyInterest ---

    @Test
    void testApplyInterest_Positif() {
        // Cas A : Solde positif -> Gagne des intérêts
        BusinessAccount ba = new BusinessAccount("BA-POS", 100.0, 500.0, 10.0); // 10%
        
        ba.applyInterest();
        
        assertEquals(110.0, ba.getBalance()); // 100 + 10
        assertEquals(TransactionType.INTEREST, ba.history().get(0).getTransactionType());
    }

    @Test
    void testApplyInterest_Negatif() {
        // Cas B : Solde négatif -> Pas d'intérêts
        BusinessAccount ba = new BusinessAccount("BA-NEG", -50.0, 500.0, 10.0);
        
        ba.applyInterest();
        
        assertEquals(-50.0, ba.getBalance(), "Solde ne doit pas bouger");
        assertEquals(0, ba.history().size(), "Aucune transaction ne doit être créée");
    }
}