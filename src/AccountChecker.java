import javax.xml.crypto.Data;
import java.sql.*;
import java.util.Scanner;

public class AccountChecker {
    public static void checkAccount(int accountNumber) {
        String sql = "SELECT * FROM accounts WHERE account_id = ?";

        Scanner sc = new Scanner(System.in);

        try (Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {

            int accountId = accountNumber;

            ps.setInt(1, accountId);

            ResultSet rs = ps.executeQuery();
            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.print("\nFull name: " + rs.getString("first_name") + " " + rs.getString("last_name"));
                System.out.print("\nAccount number: " + accountId);
                System.out.println("\nBalance: " + rs.getInt("balance"));
            }

            if (!found) {
                System.out.println("Invalid account number");
            }
        }  catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void addAccount() {
        String sql = "INSERT INTO accounts (account_id, first_name, last_name, pass) VALUES (?, ?, ?, ?)";

        Scanner sc = new Scanner(System.in);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            System.out.print("Enter account number: ");
            int accountNumber = sc.nextInt();
            ps.setInt(1, accountNumber);

            System.out.print("Enter first name: ");
            String first_name = sc.next();
            ps.setString(2, first_name);

            System.out.print("Enter last name: ");
            String last_name = sc.next();
            ps.setString(3, last_name);

            System.out.print("Set password: ");
            String pass = sc.next();
            ps.setString(4, pass);

            int rs = ps.executeUpdate();

            System.out.print("Account added successfully");
        }  catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
