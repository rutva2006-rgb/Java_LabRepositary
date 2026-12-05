import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Q48_JDBC_PreparedStatement_Insert {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "system";
        String password = "YOUR_PASSWORD";

        String sql = "INSERT INTO STUDENT (SID, SNAME, AGE, CITY) VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 102);
            ps.setString(2, "Priya");
            ps.setInt(3, 19);
            ps.setString(4, "Surat");

            int rows = ps.executeUpdate();
            System.out.println(rows + " record inserted successfully using PreparedStatement.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
