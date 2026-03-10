import java.sql.*;

public class MarksDAO {

    public void assignMark(int studentId, int courseId, float marks){

        String sql = "INSERT INTO marks(student_id,course_id,marks) VALUES(?,?,?)";


        try(Connection connection = DBConnection.connect();
            PreparedStatement ps = connection.prepareStatement(sql)){

            ps.setInt(1,studentId);
            ps.setInt(2,courseId);
            ps.setFloat(3,marks);

            ps.executeUpdate();

            System.out.println("Mark updated");

        }catch(SQLException e){
            e.printStackTrace();
        }
    }


    public void getAllMarks(int studentId){

        String sql = "SELECT * FROM marks";

        try(Connection conn = DBConnection.connect();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){

            while(rs.next()){

                System.out.println(
                        "Student ID: " + rs.getInt("student_id") +
                                " Course ID: " + rs.getInt("course_id") +
                                " Marks: " + rs.getFloat("marks")
                );
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void getMark(int studentId, int courseId){

        String sql = "SELECT * FROM marks WHERE student_id=? AND course_id=?";

        try(Connection conn = DBConnection.connect();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,studentId);
            ps.setInt(2,courseId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                System.out.println(
                        "Student ID: " + rs.getInt("student_id") +
                                " Course ID: " + rs.getInt("course_id") +
                                " Marks: " + rs.getFloat("marks")
                );

            }else{
                System.out.println("Mark not found");
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void deleteMark(int studentId, int courseId){

        String sql = "DELETE FROM marks WHERE student_id=? AND course_id=?";

        try(Connection conn = DBConnection.connect();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,studentId);
            ps.setInt(2,courseId);

            ps.executeUpdate();

            System.out.println("Mark deleted");

        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}