package com.techforge.studentdirectory.servlet;

import java.io.IOException;
import java.util.List;

import com.techforge.studentdirectory.dao.StudentDAO;
import com.techforge.studentdirectory.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {

    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {

            String keyword = request.getParameter("keyword");

            List<Student> students =
                    studentDAO.searchStudents(keyword);

            request.setAttribute("students", students);
            request.setAttribute("keyword",
                    keyword == null ? "" : keyword);

            request.getRequestDispatcher(
                    "/WEB-INF/views/students.jsp"
            ).forward(request, response);

        } catch (Exception e) {

            getServletContext().log("Error fetching students", e);

            request.setAttribute(
                    "error",
                    "Unable to fetch student records. Please try again."
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/students.jsp"
            ).forward(request, response);
        }
    }
}