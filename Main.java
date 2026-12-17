
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/student_management";

    private static final String USER = "root";

    // Keep your actual password only in your local file.
    private static final String PASSWORD = "your_password";

    // Prevent object creation
    private DBConnection() {
    }

    // Establish database connection
    public static Connection getConnection() throws SQLException {

        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (SQLException e) {
            throw new SQLException(
                "Database connection failed: " + e.getMessage(), e
            );
        }
    }
}
