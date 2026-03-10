//import java.sql.*;
//import java.sql.Date;
//import java.util.*;
//
//public class StudentDAO {
//
//    public void addStudent(String firstName, String lastName, String email, String dob) {
//
//        String sql = "INSERT INTO students(first_name,last_name,email,date_of_birth) VALUES(?,?,?,?)";
//
//        try (Connection conn = DBConnection.connect();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//
//            ps.setString(1, firstName);
//            ps.setString(2, lastName);
//            ps.setString(3, email);
//            ps.setDate(4, Date.valueOf(dob));
//
//            ps.executeUpdate();
//            System.out.println("Student added successfully");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
