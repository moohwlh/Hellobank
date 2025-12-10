package bank;

import org.junit.jupiter.api.Test;

import bank.tx.TransactionType;

import static org.junit.jupiter.api.Assertions.*; 
import bank.tx.TransactionType;

class SavingsAccountTest {

    @Test
    void testDeposit_CasNormal() throws BusinessRuleViolation {
        // 1. Arrange : Création du compte
        SavingsAccount compte = new SavingsAccount("SA-1", 0.0, 5.0);

        // 2. Act : Dépôt
        compte.deposit(100.0);

        // 3. Assert : Vérification
        assertEquals(100.0, compte.getBalance());
    }

    @Test
    void testDeposit_CasLimite() throws BusinessRuleViolation {
        // 1. Arrange
        SavingsAccount compte = new SavingsAccount("SA-LIMIT", 0.0, 5.0);
        
        // 2. Act : Dépôt de 1 centime
        compte.deposit(0.01);
        
        // 3. Assert
        assertEquals(0.01, compte.getBalance());
    }

    @Test
    void testDeposit_CasErreur() {
        // 1. Arrange
        SavingsAccount compte = new SavingsAccount("SA-ERR", 100.0, 5.0);
        
        // 2. Act & Assert combinés
        // On vérifie que le code entre parenthèses PROVOQUE une erreur
        assertThrows(BusinessRuleViolation.class, () -> {
            compte.deposit(-50.0);
        });
    }

    @Test
    void testWithdraw_Nominal() throws BusinessRuleViolation {
        // 1. Arrange : Compte avec 200€
        SavingsAccount sa = new SavingsAccount("SA-W1", 200.0, 5.0);

        // 2. Act : On retire 50€
        sa.withdraw(50.0);

        // 3. Assert : Il doit rester 150€
        assertEquals(150.0, sa.getBalance());
        
        // Vérifie qu'on a bien une transaction de type WITHDRAW
        assertEquals(TransactionType.WITHDRAW, sa.history().get(0).getTransactionType());
    }

    @Test
    void testWithdraw_CasLimite() throws BusinessRuleViolation {
        // 1. Arrange : Compte avec 100€
        SavingsAccount sa = new SavingsAccount("SA-W2", 100.0, 5.0);

        // 2. Act : On retire TOUT (100€)
        sa.withdraw(100.0);

        // 3. Assert : Solde doit être 0.0
        assertEquals(0.0, sa.getBalance());
    }

    @Test
    void testWithdraw_ErreurFondsInsuffisants() {
        // 1. Arrange : Compte avec 50€
        SavingsAccount sa = new SavingsAccount("SA-W3", 50.0, 5.0);

        // 2. Act & Assert : On essaie de retirer 100€ (impossible)
        assertThrows(BusinessRuleViolation.class, () -> {
            sa.withdraw(100.0); 
        });
    }
}