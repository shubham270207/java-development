package com.techforge.studentupdatedelete.servlet;

import java.io.IOException;
import java.util.List;

import com.techforge.studentupdatedelete.dao.StudentDAO;
import com.techforge.studentupdatedelete.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {

    private StudentDAO dao;

    @Override
    public void init() {
        dao = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Student> students = dao.getAllStudents();

            request.setAttribute("students", students);

            request.getRequestDispatcher(
                "/WEB-INF/views/students.jsp"
            ).forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Unable to fetch students.", e);
        }
    }
}