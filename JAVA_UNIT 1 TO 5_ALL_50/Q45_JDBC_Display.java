import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Q45_JDBC_Display {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "system";
        String password = "YOUR_PASSWORD";

        String sql = "SELECT SID, SNAME, AGE, CITY FROM STUDENT";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("SID\tSNAME\tAGE\tCITY");
            System.out.println("----------------------------------------");

            while (rs.next()) {
                System.out.println(rs.getInt("SID") + "\t"
                        + rs.getString("SNAME") + "\t"
                        + rs.getInt("AGE") + "\t"
                        + rs.getString("CITY"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
