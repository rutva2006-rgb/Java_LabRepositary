import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Q46_JDBC_Update {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "system";
        String password = "YOUR_PASSWORD";

        String sql = "UPDATE STUDENT SET AGE = 21, CITY = 'Mumbai' WHERE SID = 101";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement stmt = con.createStatement()) {

            int rows = stmt.executeUpdate(sql);
            System.out.println(rows + " record updated successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
