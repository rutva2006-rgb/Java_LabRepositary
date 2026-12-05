import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Q49_JDBC_PreparedStatement_Display {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "system";
        String password = "YOUR_PASSWORD";

        String sql = "SELECT SID, SNAME, AGE, CITY FROM STUDENT WHERE SID >= ?";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, 0);

            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("SID\tSNAME\tAGE\tCITY");
                System.out.println("----------------------------------------");

                while (rs.next()) {
                    System.out.println(rs.getInt("SID") + "\t"
                            + rs.getString("SNAME") + "\t"
                            + rs.getInt("AGE") + "\t"
                            + rs.getString("CITY"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
