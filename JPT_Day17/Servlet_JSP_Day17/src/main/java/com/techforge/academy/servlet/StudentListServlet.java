package com.techforge.academy.servlet;

import com.techforge.academy.dao.StudentDAO;
import com.techforge.academy.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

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

            List<Student> students = studentDAO.getAllStudents();

            request.setAttribute("students", students);

            Object message = request.getSession().getAttribute(
                "successMessage"
            );

            if (message != null) {
                request.setAttribute("successMessage", message);
                request.getSession().removeAttribute("successMessage");
            }

          request.getRequestDispatcher("/WEB-INF/views/student-list.jsp")
       .forward(request, response);

        } catch (Exception e) {

            getServletContext().log("Unable to load students", e);

            throw new ServletException(
                "Unable to retrieve student records.", e
            );
        }
    }
}
