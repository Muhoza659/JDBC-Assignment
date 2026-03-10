import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/student_management";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1234Rosine.";

    public static Connection connect() {

        try {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            return connection;

        } catch(SQLException e){

            System.out.println("connection failed");
            e.printStackTrace();
            return null;
        }
    }
}