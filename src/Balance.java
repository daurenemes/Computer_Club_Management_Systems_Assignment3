import java.sql.*;
import java.util.Scanner;

public class Balance {
    public static void topupBalance() {
        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

        Scanner sc = new Scanner(System.in);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            System.out.print("Enter account id: ");
            int id = sc.nextInt();
            ps.setInt(2, id);

            System.out.print("Enter balance: ");
            int balance = sc.nextInt();
            ps.setInt(1, balance);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Balance updated successfully");
            }else  {
                System.out.println("Account not found");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void removeBalance() {
        String sql = "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";

        Scanner sc = new Scanner(System.in);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            System.out.print("Enter account id: ");
            int id = sc.nextInt();
            ps.setInt(2, id);

            System.out.print("Enter balance: ");
            int balance = sc.nextInt();
            ps.setInt(1, balance);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Balance updated successfully");
            }else  {
                System.out.println("Account not found");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
