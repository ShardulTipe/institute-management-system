import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class RetrieveData {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:orcl999"; // Update with your DB details
        String user = "scott";
        String password = "tiger";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Enter Student ID to retrieve details:");
            int studentId = scanner.nextInt();

            String query = "SELECT * FROM students WHERE student_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setInt(1, studentId);

                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        System.out.println("\nStudent Details:");
                        System.out.println("----------------------------");
                        System.out.println("ID: " + rs.getInt("student_id"));
                        System.out.println("Name: " + rs.getString("first_name") + " " + rs.getString("last_name"));
                        System.out.println("Date of Birth: " + rs.getString("dob"));
                        System.out.println("Gender: " + rs.getString("gender"));
                        System.out.println("Email: " + rs.getString("email"));
                        System.out.println("Phone: " + rs.getString("phone"));
                        System.out.println("Address: " + rs.getString("address"));
                    } else {
                        System.out.println("No student found with ID: " + studentId);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
