import java.sql.*;
import java.util.Scanner;

public class Seats {
    public static void SetFree() {
        String sql = "UPDATE computers SET status = 'F' WHERE computer_id = ?";
        Scanner sc = new Scanner(System.in);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            System.out.print("Enter computer id: ");
            int id = sc.nextInt();
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.print("Status updated successfully.");
            }else{
                System.out.print("Computer not found.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void SetTaken() {
        String sql = "UPDATE computers SET status = 'T' WHERE computer_id = ?";
        Scanner sc = new Scanner(System.in);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            System.out.print("Enter computer id: ");
            int id = sc.nextInt();
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.print("Status updated successfully.");
            }else{
                System.out.print("Computer not found.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
