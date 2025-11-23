import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class DescribeTable {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:orcl999"; // Update with your DB details
        String user = "scott";
        String password = "tiger";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Enter table name to describe:");
            String tableName = scanner.nextLine().toUpperCase();

            String query = "SELECT column_name, data_type, nullable FROM USER_TAB_COLUMNS WHERE table_name = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setString(1, tableName);

                try (ResultSet rs = pstmt.executeQuery()) {
                    System.out.println("\nDescription of table: " + tableName);
                    System.out.println("-------------------------------------");
                    while (rs.next()) {
                        System.out.printf("Column: %-20s Type: %-15s Nullable: %s\n",
                                rs.getString("column_name"),
                                rs.getString("data_type"),
                                rs.getString("nullable"));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
