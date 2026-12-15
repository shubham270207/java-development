package com.techforge.studentdirectory.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.techforge.studentdirectory.model.Student;
import com.techforge.studentdirectory.util.DBConnection;

public class StudentDAO {

    public List<Student> searchStudents(String keyword)
            throws Exception {

        List<Student> students = new ArrayList<>();

        String sql;

        if (keyword == null || keyword.trim().isEmpty()) {

            sql = "SELECT * FROM students";

        } else {

            sql = "SELECT * FROM students "
                + "WHERE full_name LIKE ? OR course LIKE ?";
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (keyword != null && !keyword.trim().isEmpty()) {

                String searchValue = "%" + keyword.trim() + "%";

                ps.setString(1, searchValue);
                ps.setString(2, searchValue);
            }

            try (ResultSet rs = ps.executeQuery()) {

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
        }

        return students;
    }
}