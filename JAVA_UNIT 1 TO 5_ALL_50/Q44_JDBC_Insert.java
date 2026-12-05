import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Q44_JDBC_Insert {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "system";
        String password = "YOUR_PASSWORD";

        String sql = "INSERT INTO STUDENT (SID, SNAME, AGE, CITY) "
                   + "VALUES (101, 'Rahul', 20, 'Ahmedabad')";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement stmt = con.createStatement()) {

            int rows = stmt.executeUpdate(sql);
            System.out.println(rows + " record inserted successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
