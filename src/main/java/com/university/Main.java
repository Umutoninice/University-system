package com.university;

import com.university.dao.CourseDAO;
import com.university.dao.DBConnection;
import com.university.dao.EnrollmentDAO;
import com.university.dao.StudentDAO;
import com.university.model.Course;
import com.university.model.GraduateStudent;
import com.university.model.Student;
import com.university.model.UndergraduateStudent;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();
    private static final CourseDAO courseDAO = new CourseDAO();
    private static final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    public static void main(String[] args) {
        try {
            DBConnection.createTables();
        } catch (SQLException e) {
            System.out.println("Cannot connect to the database: " + e.getMessage());
            System.out.println("Check that PostgreSQL is running and the settings in DBConnection.java are correct.");
            return;
        }

        boolean running = true;
        while (running) {
            showMenu();
            String choice = ask("Choose");
            try {
                switch (choice) {
                    case "1" -> addStudent();
                    case "2" -> listStudents();
                    case "3" -> deleteStudent();
                    case "4" -> addCourse();
                    case "5" -> listCourses();
                    case "6" -> deleteCourse();
                    case "7" -> enrollStudent();
                    case "8" -> setGrade();
                    case "9" -> viewStudentsWithCourses();
                    case "0" -> running = false;
                    default -> System.out.println("Please choose a number from the menu.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database error: " + friendlyMessage(e));
            }
        }
        System.out.println("Goodbye!");
    }

    private static void showMenu() {
        System.out.println("\n===== University Management =====");
        System.out.println("1. Add student ");
        System.out.println("2. List students");
        System.out.println("3. Delete student");
        System.out.println("4. Add course ");
        System.out.println("5. List courses ");
        System.out.println("6. Delete course ");
        System.out.println("7. Enroll student in course");
        System.out.println("8. Set a grade");
        System.out.println("9. View students with their courses");
        System.out.println("0. Exit");
    }

    private static void addStudent() throws SQLException {
        String name = ask("Name");
        String email = ask("Email");
        String type = ask("Type (1 = Undergraduate, 2 = Graduate)");
        Student s;
        if (type.equals("1")) {
            s = new UndergraduateStudent(0, name, email);
        } else if (type.equals("2")) {
            s = new GraduateStudent(0, name, email);
        } else {
            throw new IllegalArgumentException("Type must be 1 or 2.");
        }
        studentDAO.addStudent(s);
        System.out.println("Student added with id " + s.getId());
    }

    private static void listStudents() throws SQLException {
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) System.out.println("No students yet.");
        for (Student s : students) System.out.println(s);
    }

    private static void deleteStudent() throws SQLException {
        int id = askInt("Student id");
        System.out.println(studentDAO.deleteStudent(id) ? "Student deleted." : "No student with that id.");
    }

    private static void addCourse() throws SQLException {
        String code = ask("Course code (e.g. CS101)");
        String title = ask("Title");
        int credits = askInt("Credits (1-6)");
        String instructor = ask("Instructor name (can be empty)");
        Course c = new Course(0, code, title, credits, instructor.isEmpty() ? null : instructor);
        courseDAO.addCourse(c);
        System.out.println("Course added with id " + c.getId());
    }

    private static void listCourses() throws SQLException {
        List<Course> courses = courseDAO.getAllCourses();
        if (courses.isEmpty()) System.out.println("No courses yet.");
        for (Course c : courses) System.out.println(c);
    }

    private static void deleteCourse() throws SQLException {
        int id = askInt("Course id");
        System.out.println(courseDAO.deleteCourse(id) ? "Course deleted." : "No course with that id.");
    }

    private static void enrollStudent() throws SQLException {
        int studentId = askInt("Student id");
        int courseId = askInt("Course id");
        enrollmentDAO.enroll(studentId, courseId);
        System.out.println("Student enrolled.");
    }

    private static void setGrade() throws SQLException {
        int studentId = askInt("Student id");
        int courseId = askInt("Course id");
        double grade = askDouble("Grade (0-100)");
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        System.out.println(enrollmentDAO.updateGrade(studentId, courseId, grade)
                ? "Grade saved." : "That student is not enrolled in that course.");
    }

    private static void viewStudentsWithCourses() throws SQLException {
        Map<String, List<String>> data = studentDAO.getStudentsWithCourses();
        if (data.isEmpty()) System.out.println("No students yet.");
        for (Map.Entry<String, List<String>> entry : data.entrySet()) {
            System.out.println("\n" + entry.getKey());
            if (entry.getValue().isEmpty()) System.out.println("    (no courses)");
            for (String course : entry.getValue()) System.out.println("    " + course);
        }
    }


    private static String ask(String label) {
        System.out.print(label + ": ");
        if (!scanner.hasNextLine()) System.exit(0);
        return scanner.nextLine().trim();
    }

    private static int askInt(String label) {
        try {
            return Integer.parseInt(ask(label));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(label + " must be a whole number.");
        }
    }

    private static double askDouble(String label) {
        try {
            return Double.parseDouble(ask(label));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(label + " must be a number.");
        }
    }

    private static String friendlyMessage(SQLException e) {
        if ("23505".equals(e.getSQLState())) return "That value already exists (duplicate email, course code or enrollment).";
        if ("23503".equals(e.getSQLState())) return "The student or course id does not exist.";
        return e.getMessage();
    }
}
