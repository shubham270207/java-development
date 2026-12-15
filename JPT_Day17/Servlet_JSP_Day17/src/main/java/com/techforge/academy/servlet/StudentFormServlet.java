package com.techforge.academy.servlet;

import com.techforge.academy.dao.StudentDAO;
import com.techforge.academy.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/students/register")
public class StudentFormServlet extends HttpServlet {

    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    // Display registration form
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/views/student-register.jsp")
       .forward(request, response);
    }

    // Process registration form
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String fullName = request.getParameter("full_name");
        String email = request.getParameter("email");
        String ageValue = request.getParameter("age");
        String course = request.getParameter("course");

        // Required field validation
        if (fullName == null || fullName.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            ageValue == null || ageValue.trim().isEmpty() ||
            course == null || course.trim().isEmpty()) {

            request.setAttribute("error", "All fields are required.");

            request.getRequestDispatcher(
                "/views/student-register.jsp"
            ).forward(request, response);

            return;
        }

        fullName = fullName.trim();
        email = email.trim();
        course = course.trim();

        // Email validation
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            request.setAttribute("error", "Enter a valid email address.");

            request.getRequestDispatcher(
                "/views/student-register.jsp"
            ).forward(request, response);

            return;
        }

        // Age validation
        int age;

        try {
            age = Integer.parseInt(ageValue.trim());

        } catch (NumberFormatException e) {

            request.setAttribute("error", "Age must be a valid number.");

            request.getRequestDispatcher(
                "/views/student-register.jsp"
            ).forward(request, response);

            return;
        }

        if (age < 15 || age > 60) {

            request.setAttribute("error", "Age must be between 15 and 60.");

            request.getRequestDispatcher(
                "/views/student-register.jsp"
            ).forward(request, response);

            return;
        }

        // Create student object
        Student student = new Student(
            fullName, email, age, course
        );

        try {

            boolean inserted = studentDAO.insertStudent(student);

            if (inserted) {

                // Success message
                request.getSession().setAttribute(
                    "successMessage",
                    "Student registered successfully!"
                );

                // Redirect to student list
                response.sendRedirect(
                    request.getContextPath() + "/students"
                );

            } else {

                request.setAttribute("error", "Student registration failed.");

                request.getRequestDispatcher(
                    "/views/student-register.jsp"
                ).forward(request, response);
            }

        } catch (Exception e) {

    e.printStackTrace();

    request.setAttribute(
        "error",
        "Database Error: " + e.getMessage()
    );

    request.getRequestDispatcher(
        "/WEB-INF/views/student-register.jsp"
    ).forward(request, response);
}
    }
}
