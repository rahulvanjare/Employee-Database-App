package Task7;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CompanyDataInsert {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "Amul2124@"; 

        String query = "INSERT INTO employee (name, department, salary) VALUES (?, ?, ?)";

        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, "Pratik Patil");
            pstmt.setString(2, "Testing");
            pstmt.setInt(3, 45000);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Data inserted successfully!");
            }

            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
	}
}