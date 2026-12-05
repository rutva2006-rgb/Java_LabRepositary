import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Q47_JDBC_Delete {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "system";
        String password = "YOUR_PASSWORD";

        String sql = "DELETE FROM STUDENT WHERE SID = 101";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement stmt = con.createStatement()) {

            int rows = stmt.executeUpdate(sql);
            System.out.println(rows + " record deleted successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
