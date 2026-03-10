import java.sql.*;

public class CourseDAO {

    public void addCourse(String name, String description){

        String sql = "INSERT INTO courses(course_name,course_description) VALUES(?,?)";

        try(Connection conn = DBConnection.connect();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,name);
            ps.setString(2,description);

            ps.executeUpdate();
            System.out.println("Course added");

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void getAllCourses(){

        String sql = "SELECT * FROM courses";

        try(Connection conn = DBConnection.connect();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){

            while(rs.next()){

                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("course_name") + " " +
                                rs.getString("course_description")
                );
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void getCourseById(int id){

        String sql = "SELECT * FROM courses WHERE id=?";

        try(Connection conn = DBConnection.connect();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("course_name") + " " +
                                rs.getString("course_description")
                );
            }else{
                System.out.println("Course not found");
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void updateCourse(int id, String name, String description){

        String sql = "UPDATE courses SET course_name=?, course_description=? WHERE id=?";

        try(Connection conn = DBConnection.connect();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,name);
            ps.setString(2,description);
            ps.setInt(3,id);

            ps.executeUpdate();

            System.out.println("Course updated");

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void deleteCourse(int id){

        String sql = "DELETE FROM courses WHERE id=?";

        try(Connection conn = DBConnection.connect();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,id);

            ps.executeUpdate();

            System.out.println("Course deleted");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
