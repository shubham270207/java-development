package com.techforge.studentupdatedelete.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.techforge.studentupdatedelete.model.Student;
import com.techforge.studentupdatedelete.util.DBConnection;

public class StudentDAO {

    // Display all students
    public List<Student> getAllStudents() throws SQLException {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students ORDER BY student_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student();

                s.setStudent_id(rs.getInt("student_id"));
                s.setFull_name(rs.getString("full_name"));
                s.setEmail(rs.getString("email"));
                s.setAge(rs.getInt("age"));
                s.setCourse(rs.getString("course"));

                students.add(s);
            }
        }

        return students;
    }

    // Get one student by ID
    public Student getStudentById(int id) throws SQLException {

        String sql = "SELECT * FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Student s = new Student();

                    s.setStudent_id(rs.getInt("student_id"));
                    s.setFull_name(rs.getString("full_name"));
                    s.setEmail(rs.getString("email"));
                    s.setAge(rs.getInt("age"));
                    s.setCourse(rs.getString("course"));

                    return s;
                }
            }
        }

        return null;
    }

    // Update student details
    public boolean updateStudent(Student s) throws SQLException {

        String sql = "UPDATE students SET full_name=?, email=?, age=?, course=? "
                   + "WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getFull_name());
            ps.setString(2, s.getEmail());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getCourse());
            ps.setInt(5, s.getStudent_id());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete student by ID
    public boolean deleteStudent(int id) throws SQLException {

        String sql = "DELETE FROM students WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}