package com.university.dao;

import com.university.model.GraduateStudent;
import com.university.model.Student;
import com.university.model.UndergraduateStudent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StudentDAO {


    public void addStudent(Student s) throws SQLException {
        String sql = "INSERT INTO students (name, email, type) VALUES (?, ?, ?) RETURNING id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getType());
            ResultSet rs = ps.executeQuery();
            rs.next();
            s.setId(rs.getInt(1));
        }
    }


    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT id, name, email, type FROM students ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                Student s;
                if (rs.getString("type").equals("GRAD")) {
                    s = new GraduateStudent(id, name, email);
                } else {
                    s = new UndergraduateStudent(id, name, email);
                }
                loadGrades(conn, s);
                list.add(s);
            }
        }
        return list;
    }

    private void loadGrades(Connection conn, Student s) throws SQLException {
        String sql = "SELECT grade FROM enrollments WHERE student_id = ? AND grade IS NOT NULL";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, s.getId());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                s.addGrade(rs.getDouble("grade"));
            }
        }
    }


    public boolean deleteStudent(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }


    public Map<String, List<String>> getStudentsWithCourses() throws SQLException {
        String sql = "SELECT s.id, s.name, c.code, c.title, e.grade "
                + "FROM students s "
                + "LEFT JOIN enrollments e ON e.student_id = s.id "
                + "LEFT JOIN courses c ON c.id = e.course_id "
                + "ORDER BY s.id, c.code";
        Map<String, List<String>> result = new LinkedHashMap<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String student = rs.getInt("id") + " | " + rs.getString("name");
                result.putIfAbsent(student, new ArrayList<>());
                if (rs.getString("code") != null) {
                    String grade = rs.getString("grade") == null ? "no grade yet" : "grade " + rs.getString("grade");
                    result.get(student).add(rs.getString("code") + " - " + rs.getString("title") + " (" + grade + ")");
                }
            }
        }
        return result;
    }
}
