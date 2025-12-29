package bank;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import bank.tx.TransactionType;
import bank.errors.InvalidAmountException;
import bank.errors.TransferException;
import bank.errors.UnknownAccountException;
class bankTransferTest {

    @Test
    void testTransfer_Success() throws BusinessRuleViolation {
        // 1. Arrange : Une banque et deux comptes
        Bank bank = new Bank();
        SavingsAccount source = new SavingsAccount("SA-SRC", 500.0, 2.0); // 500€
        CreditAccount dest = new CreditAccount("CA-DEST", 0.0, 500.0);    // 0€

        // 2. Act : On vire 100€
        bank.transfer("SA-SRC", "CA-DEST", 100.0);

        // 3. Assert : Vérification des soldes
        assertEquals(400.0, source.getBalance(), "Source débitée");
        assertEquals(100.0, dest.getBalance(), "Destination créditée");

        // 4. Vérification des transactions (TRANSFER_OUT / TRANSFER_IN)
        assertEquals(TransactionType.TRANSFER_OUT, source.history().get(0).getTransactionType());
        assertEquals(TransactionType.TRANSFER_IN, dest.history().get(0).getTransactionType());
    }

    // --- TEST 2 : ATOMICITÉ / ÉCHEC (Section 3.2) ---
    @Test
    void testTransfer_Atomicite_Echec() {
        // 1. Arrange : Une banque et deux comptes
        Bank bank = new Bank();
        SavingsAccount source = new SavingsAccount("SA-LOW", 50.0, 2.0); // Seulement 50€
        CreditAccount dest = new CreditAccount("CA-DEST", 0.0, 500.0);

        // 2. Act & Assert : On essaie de virer 100€ (Impossible car 50 < 100)
        assertThrows(InvalidAmountException.class, () -> {
            bank.transfer("SA-LOW", "CA-DEST", 100.0);
        });

        // 3. ATOMICITÉ : RIEN ne doit avoir changé !
        // Les soldes doivent être intacts
        assertEquals(50.0, source.getBalance(), "Le solde source ne doit pas bouger");
        assertEquals(0.0, dest.getBalance(), "Le solde dest ne doit pas bouger");

        // L'historique doit être VIDE (pas de transaction partielle enregistrée)
        assertEquals(0, source.history().size(), "Aucune transaction ne doit être enregistrée");
        assertEquals(0, dest.history().size(), "Aucune transaction ne doit être enregistrée");
    }


    // --- 3.2 CAS A : Échec du retrait (Fonds insuffisants) ---
    @Test
    void testTransfer_Atomicite_CasA_EchecRetrait() {
        Bank bank = new Bank();
        // Compte source avec seulement 50€
        SavingsAccount source = new SavingsAccount("SA-LOW", 50.0, 2.0);
        CreditAccount dest = new CreditAccount("CA-DEST", 0.0, 500.0);

        // On essaie de virer 100€ (Impossible)
        assertThrows(UnknownAccountException.class, () -> {
            bank.transfer("SA-LOW", "CA-DEST", 100.0);
        });

        // VERIFICATION ATOMICITÉ (Rien ne doit avoir bougé)
        assertEquals(50.0, source.getBalance(), "Solde source intact");
        assertEquals(0.0, dest.getBalance(), "Solde dest intact");
        assertEquals(0, source.history().size(), "Pas de trace dans l'historique source");
    }

    // --- 3.2 CAS B : Compte destination inexistant (Section 3.2 Cas B) ---
    // C'est celui qui nous manquait !
    @Test
    void testTransfer_Atomicite_CasB_CompteInexistant() {
        Bank bank = new Bank();
        SavingsAccount source = new SavingsAccount("SA-SRC", 500.0, 2.0);
        
        // On essaie de virer vers "null"
        assertThrows(TransferException.class, () -> {
            bank.transfer("SA-SRC", null, 100.0);
        });

        // VERIFICATION : L'argent est-il toujours sur le compte source ?
        assertEquals(500.0, source.getBalance(), "L'argent ne doit pas disparaitre !");
        assertEquals(0, source.history().size(), "Aucune transaction enregistrée");
    }
}
