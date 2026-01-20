import java.sql.*;

public class ListFreeSeats {
    public static void freeSeats() {
        String sql = "SELECT computer_id FROM computers WHERE status = 'F' ORDER BY computer_id";

        try (Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {
            System.out.println("Free Seats:");
            boolean found = false;

            while (rs.next()) {
                found = true;
                int computerId = rs.getInt("computer_id");
                System.out.println("Computer N" + computerId);
            }

            if (!found) {
                System.out.println("No free seats found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void takenSeats() {
        String sql = "SELECT computer_id FROM computers WHERE status = 'T' ORDER BY computer_id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\nTaken Seats:");
            boolean found = false;

            while (rs.next()) {
                found = true;
                int computerId = rs.getInt("computer_id");
                System.out.println("Computer N" + computerId);
            }

            if (!found) {
                System.out.println("No taken seats found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
