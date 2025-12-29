package bank;

import bank.tx.Transaction;
import bank.tx.TransactionType;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("=== DÉMARRAGE DE LA BANQUE UPPA ===");

            // 1. Initialisation de la banque (nécessaire pour les transferts)
            Bank uppaBank = new Bank();

            // 2. Création des comptes
            // Compte épargne : ID "SA-101", Solde 0, Taux 5%
            SavingsAccount sa1 = new SavingsAccount("SA-101", 0.0, 5.0);
            // Compte courant (crédit) : ID "CA-901", Solde 0, Découvert 500
            CreditAccount ca1 = new CreditAccount("CA-901", 0.0, 500.0);

            System.out.println("Comptes créés avec succès.");

            // 3. Opérations de base sur le compte épargne
            System.out.println("\n--- Opérations sur SA-101 ---");
            sa1.deposit(500.0);   // Dépôt
            sa1.withdraw(200.0);  // Retrait
            sa1.applyInterest();  // Intérêts (5% de 300 = 15)
            
            System.out.println("Solde SA-101 actuel : " + sa1.getBalance());

            // 4. TEST DU TRANSFERT (Le plus important)
            System.out.println("\n--- Test de Transfert (100.0 de SA-101 vers CA-901) ---");
            // On utilise la classe Bank pour faire le transfert
            uppaBank.transfer(sa1.getAccountNumber(), ca1.getAccountNumber(), 100.0);

            System.out.println("Transfert terminé.");
            System.out.println("Nouveau solde SA-101 : " + sa1.getBalance());
            System.out.println("Nouveau solde CA-901 : " + ca1.getBalance());

            // 5. Affichage des historiques (Preuve que ça marche)
            afficherHistorique(sa1);
            afficherHistorique(ca1);

        } catch (Exception e) {
            System.err.println("ERREUR : " + e.getMessage());
            e.printStackTrace();
        }
    }

    // méthode pour afficher proprement l'historique
    private static void afficherHistorique(Account a) {
        System.out.println("\n[Historique " + a.getAccountNumber() + "]");
        // On récupère la liste des transactions
        List<Transaction> historique = a.history();
        
        for (Transaction t : historique) {
            System.out.println(t.toString());
        }
        System.out.println("-----------------------------------");
    }
}