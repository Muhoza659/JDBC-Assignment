import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/student_management";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1234Rosine.";

    public static Connection connect() {
        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connection successful!");
            return connection;
        } catch(SQLException e){
            System.out.println("Connection failed");
            e.printStackTrace();
            return null;
        }
    }

    public static void createTables() {


            try  {
                Connection connection = connect();
                Statement stmt = connection.createStatement();



                String createStudents = "CREATE TABLE Students ("
                        + "id SERIAL PRIMARY KEY, "
                        + "first_name VARCHAR(50) NOT NULL, "
                        + "last_name VARCHAR(50) NOT NULL, "
                        + "email VARCHAR(100) UNIQUE NOT NULL, "
                        + "date_of_birth DATE"
                        + ");";


                String createCourses = "CREATE TABLE  Courses ("
                        + "id SERIAL PRIMARY KEY, "
                        + "course_name VARCHAR(100) UNIQUE NOT NULL, "
                        + "course_description TEXT"
                        + ");";

                String createMarks = "CREATE TABLE Marks ("
                        + "student_id INT REFERENCES Students(id), "
                        + "course_id INT REFERENCES Courses(id), "
                        + "marks FLOAT, "
                        + "PRIMARY KEY(student_id, course_id)"
                        + ");";

                stmt.execute(createStudents);
                stmt.execute(createCourses);
                stmt.execute(createMarks);

                System.out.println("Tables created successfully!");

                connection.close();

            } catch (SQLException e) {
                System.out.println("Error creating tables");
                e.printStackTrace();
            }
        }
    }
