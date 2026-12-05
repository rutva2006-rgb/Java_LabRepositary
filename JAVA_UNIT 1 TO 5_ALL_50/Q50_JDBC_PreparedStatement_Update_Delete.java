import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Q50_JDBC_PreparedStatement_Update_Delete {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "system";
        String password = "YOUR_PASSWORD";

        String updateSQL = "UPDATE STUDENT SET AGE = ?, CITY = ? WHERE SID = ?";
        String deleteSQL = "DELETE FROM STUDENT WHERE SID = ?";

        try (Connection con = DriverManager.getConnection(url, user, password)) {

            // Update the record with SID 102.
            try (PreparedStatement ps = con.prepareStatement(updateSQL)) {
                ps.setInt(1, 20);
                ps.setString(2, "Vadodara");
                ps.setInt(3, 102);

                int updatedRows = ps.executeUpdate();
                System.out.println(updatedRows + " record(s) updated successfully.");
            }

            // Delete the record with SID 102.
            try (PreparedStatement ps = con.prepareStatement(deleteSQL)) {
                ps.setInt(1, 102);

                int deletedRows = ps.executeUpdate();
                System.out.println(deletedRows + " record(s) deleted successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
