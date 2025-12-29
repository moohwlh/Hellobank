package bank.infrastructure;

import bank.domain.Account;
import bank.domain.Bank;
import bank.domain.BankRepository;
import bank.domain.SavingsAccount;
import bank.domain.BusinessAccount;
import bank.domain.CreditAccount;
import bank.domain.errors.PersistenceException;

import java.sql.*;

public class SQLiteBankRepository implements BankRepository {
    // L'URL magique pour créer un fichier "bank.db" à la racine
    private static final String URL = "jdbc:sqlite:bank.db";

    public SQLiteBankRepository() {
        // On crée la table automatiquement au démarrage
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS accounts (" +
                         "id TEXT PRIMARY KEY, " +
                         "type TEXT, " +
                         "balance REAL)";
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void save(Bank bank) throws PersistenceException {
        try (Connection conn = DriverManager.getConnection(URL)) {
            // 1. On vide la table (méthode brutale mais simple pour le projet)
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("DELETE FROM accounts");
            }

            // 2. On réinsère tout
            String sql = "INSERT INTO accounts(id, type, balance) VALUES(?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                for (Account acc : bank.getAllAccounts()) {
                    pstmt.setString(1, acc.getAccountNumber());
                    pstmt.setDouble(3, acc.getBalance());

                    // On détermine le type en texte
                    if (acc instanceof SavingsAccount) pstmt.setString(2, "SAVINGS");
                    else if (acc instanceof BusinessAccount) pstmt.setString(2, "BUSINESS");
                    else if (acc instanceof CreditAccount) pstmt.setString(2, "CREDIT");
                    
                    pstmt.executeUpdate();
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Erreur SQL Save", e);
        }
    }

    @Override
    public Bank load() throws PersistenceException {
        Bank bank = new Bank();
        String sql = "SELECT id, type, balance FROM accounts";
        
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String id = rs.getString("id");
                String type = rs.getString("type");
                double balance = rs.getDouble("balance");

                // On recrée les objets (valeurs par défaut pour les taux)
                switch (type) {
                    case "SAVINGS":
                        bank.addAccount(new SavingsAccount(id, balance, 2.0));
                        break;
                    case "BUSINESS":
                        bank.addAccount(new BusinessAccount(id, balance, 500.0, 2.0));
                        break;
                    case "CREDIT":
                        bank.addAccount(new CreditAccount(id, balance, 500.0));
                        break;
                }
            }
        } catch (SQLException e) {
            throw new PersistenceException("Erreur SQL Load", e);
        }
        return bank;
    }
}