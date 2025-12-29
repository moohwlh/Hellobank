package bank;

import bank.domain.Account;
import bank.domain.Bank;
import bank.domain.SavingsAccount;
import bank.domain.errors.InvalidAmountException;
import bank.domain.errors.TransferException;
import bank.domain.errors.UnknownAccountException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransferExceptionTest {

    private Bank bank;
    private Account accountA;
    private Account accountB;

    @BeforeEach
    void setUp() {
        bank = new Bank();
        // On initialise deux comptes pour les tests
        accountA = new SavingsAccount("A100", 1000, 0.02);
        accountB = new SavingsAccount("B200", 1000, 0.02);

        // IMPORTANT : On doit les ajouter à la banque car elle fonctionne maintenant avec des IDs
        bank.addAccount(accountA);
        bank.addAccount(accountB);
    }

    @Test
    void testTransferNominal() {
        // Cas normal : tout se passe bien
        bank.transfer("A100", "B200", 100);

        assertEquals(900, accountA.getBalance(), "Le compte A doit être débité");
        assertEquals(1100, accountB.getBalance(), "Le compte B doit être crédité");
    }

    @Test
    void testUnknownAccount() {
        // Test avec un ID qui n'existe pas -> Doit lever UnknownAccountException
        assertThrows(UnknownAccountException.class, () -> {
            bank.transfer("A100", "ID_INCONNU", 50);
        });
    }

    @Test
    void testInvalidAmount() {
        // Test avec montant négatif -> Doit lever InvalidAmountException
        assertThrows(InvalidAmountException.class, () -> {
            bank.transfer("A100", "B200", -50);
        });
    }

    @Test
    void testTransferExceptionAtomicity() {
        // On essaie de virer plus que disponible (2000 > 1000)
        // SavingsAccount doit lever une erreur, que Bank attrape et transforme en TransferException
        
        assertThrows(TransferException.class, () -> {
            bank.transfer("A100", "B200", 2000);
        });

        // VERIFICATION DE L'ATOMICITE
        // Le solde ne doit PAS avoir bougé
        assertEquals(1000, accountA.getBalance(), "Le solde de A ne doit pas changer après un échec");
        assertEquals(1000, accountB.getBalance(), "Le solde de B ne doit pas changer après un échec");
    }
}