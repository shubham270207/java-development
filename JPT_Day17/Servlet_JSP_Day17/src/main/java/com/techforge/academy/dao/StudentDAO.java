package com.techforge.academy.dao;

import com.techforge.academy.model.Student;
import com.techforge.academy.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // Insert student into database
    public boolean insertStudent(Student student) throws Exception {

        String sql = "INSERT INTO students " +
                     "(full_name, email, age, course) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getFull_name());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getCourse());

            return ps.executeUpdate() == 1;
        }
    }

    // Get all students
    public List<Student> getAllStudents() throws Exception {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students ORDER BY student_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student student = new Student();

                student.setStudent_id(rs.getInt("student_id"));
                student.setFull_name(rs.getString("full_name"));
                student.setEmail(rs.getString("email"));
                student.setAge(rs.getInt("age"));
                student.setCourse(rs.getString("course"));

                students.add(student);
            }
        }

        return students;
    }
}
