import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        DBConnection.createTables();
        Scanner sc = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();
        MarksDAO marksDAO = new MarksDAO();

        char choice;

        do {
            System.out.println("\n--------- STUDENT MANAGEMENT SYSTEM ------");
            System.out.println("a. Add Student");
            System.out.println("b. View Students");
            System.out.println("c. Update Student");
            System.out.println("d. Delete Student");
            System.out.println("e. Add Course");
            System.out.println("f. Get All Courses");
            System.out.println("g. View Course");
            System.out.println("h. Update Course");
            System.out.println("i. Delete Course");
            System.out.println("j. Add Mark");
            System.out.println("k. View Student Marks");
            System.out.println("l. View Specific Mark (Student + Course)");
            System.out.println("m. Delete Student Mark");
            System.out.println("n. Exit");

            System.out.print("Choose option: ");
            choice = sc.next().charAt(0);

            switch (choice) {

                case 'a':
                    sc.nextLine();
                    System.out.print("First Name: ");
                    String fn = sc.nextLine();
                    System.out.print("Last Name: ");
                    String ln = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("DOB (YYYY-MM-DD): ");
                    String dob = sc.nextLine();
                    studentDAO.addStudent(fn, ln, email, dob);
                    break;

                case 'b':
                    studentDAO.getAllStudents();
                    break;

                case 'c':
                    System.out.print("Student ID to Update: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Email: ");
                    String newEmail = sc.nextLine();
                    studentDAO.updateStudent(sid, newEmail);
                    break;

                case 'd':
                    System.out.print("Student ID to Delete: ");
                    int deleteId = sc.nextInt();
                    studentDAO.deleteStudent(deleteId);
                    break;

                case 'e':
                    sc.nextLine();
                    System.out.print("Course Name: ");
                    String cname = sc.nextLine();
                    System.out.print("Course Description: ");
                    String desc = sc.nextLine();
                    courseDAO.addCourse(cname, desc);
                    break;

                case 'f':
                    courseDAO.getAllCourses();
                    break;

                case 'g':
                    System.out.print("Course ID to View: ");
                    int cid = sc.nextInt();
                    courseDAO.getCourseById(cid);
                    break;

                case 'h':
                    System.out.print("Course ID to Update: ");
                    int ucid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Course Name: ");
                    String newName = sc.nextLine();
                    System.out.print("New Course Description: ");
                    String newDesc = sc.nextLine();
                    courseDAO.updateCourse(ucid, newName, newDesc);
                    break;

                case 'i':
                    System.out.print("Course ID to Delete: ");
                    int dcid = sc.nextInt();
                    courseDAO.deleteCourse(dcid);
                    break;

                case 'j':
                    System.out.print("Student ID: ");
                    int stId = sc.nextInt();
                    System.out.print("Course ID: ");
                    int coId = sc.nextInt();
                    System.out.print("Marks: ");
                    float marks = sc.nextFloat();
                    marksDAO.assignMark(stId, coId, marks);
                    break;

                case 'k':
                    System.out.print("Student ID to View Marks: ");
                    int smId = sc.nextInt();
                    marksDAO.getAllMarks( smId);
                    break;

                case 'l':
                    System.out.print("Student ID: ");
                    int sId = sc.nextInt();
                    System.out.print("Course ID: ");
                    int cId = sc.nextInt();
                    marksDAO.getMark(sId, cId);
                    break;

                case 'm':
                    System.out.print("Student ID: ");
                    int dsId = sc.nextInt();
                    System.out.print("Course ID: ");
                    int dcId = sc.nextInt();
                    marksDAO.deleteMark(dsId, dcId);
                    break;

                case 'n':
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid option. Try again!");
            }

        } while (choice != 'n');

        sc.close();
        System.out.println("Program terminated.");
    }
}

