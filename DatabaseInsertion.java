
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
public class DatabaseInsertion 
{
    public static void main(String[] args) 
    {
        String url = "jdbc:oracle:thin:@localhost:1521:orcl999";
        String user = "scott";
        String password = "tiger";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Scanner scanner = new Scanner(System.in)) {
            conn.setAutoCommit(false); // Enable transaction

            // Declare variables and take user input
            System.out.println("Enter Student ID:");
            int studentId = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            System.out.println("Enter First Name:");
            String firstName = scanner.nextLine();

            System.out.println("Enter Last Name:");
            String lastName = scanner.nextLine();

            System.out.println("Enter Date of Birth (YYYY-MM-DD):");
            String dob = scanner.nextLine();

            System.out.println("Enter Gender (Male/Female/Other):");
            String gender = scanner.nextLine();

            System.out.println("Enter Email:");
            String email = scanner.nextLine();

            System.out.println("Enter Phone Number:");
            String phone = scanner.nextLine();

            System.out.println("Enter Address:");
            String address = scanner.nextLine();

            // Call executeInsert with user inputs
            executeInsert(conn, "INSERT INTO students (student_id, first_name, last_name, dob, gender, email, phone, address) VALUES (?, ?, ?, TO_DATE(?, 'YYYY-MM-DD'), ?, ?, ?, ?)",
                    studentId, firstName, lastName, dob, gender, email, phone, address);

            conn.commit();
            System.out.println("Data inserted successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        


    }
    private static void executeInsert(Connection conn, String query, Object... values) throws SQLException {
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            for (int i = 0; i < values.length; i++) {
                pstmt.setObject(i + 1, values[i]);
            }
            pstmt.executeUpdate();
        }
    } // Ensure this closing bracket exists
}

