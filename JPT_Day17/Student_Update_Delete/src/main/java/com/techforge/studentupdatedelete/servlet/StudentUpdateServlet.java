package com.techforge.studentupdatedelete.servlet;

import java.io.IOException;
import java.sql.SQLException;

import com.techforge.studentupdatedelete.dao.StudentDAO;
import com.techforge.studentupdatedelete.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student-update")
public class StudentUpdateServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {


        request.setCharacterEncoding("UTF-8");

        try {
            int id = Integer.parseInt(request.getParameter("student_id"));
            String name = request.getParameter("full_name");
            String email = request.getParameter("email");
            String ageText = request.getParameter("age");
            String course = request.getParameter("course");

            if (id <= 0 || name == null || name.trim().isEmpty()
                    || email == null || email.trim().isEmpty()
                    || ageText == null || course == null
                    || course.trim().isEmpty()) {

                request.setAttribute("error", "All fields are required.");
                showEditPage(request, response, id);
                return;
            }

            int age = Integer.parseInt(ageText);

            if (age <= 0 || age > 120) {
                request.setAttribute("error", "Please enter a valid age.");
                showEditPage(request, response, id);
                return;
            }

            Student student = new Student(
                id, name.trim(), email.trim(), age, course.trim()
            );

            boolean updated = dao.updateStudent(student);

            if (updated) {
                response.sendRedirect(
                    request.getContextPath() + "/students?message=updated"
                );
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                                   "Student ID not found.");
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                               "Invalid ID or age.");
        } catch (SQLException e) {
            if (e.getSQLState() != null
                    && e.getSQLState().startsWith("23")) {

                request.setAttribute(
                    "error", "This email already exists. Use another email."
                );

                try {
                    int id = Integer.parseInt(
                        request.getParameter("student_id")
                    );
                    showEditPage(request, response, id);
                } catch (Exception ex) {
                    throw new ServletException(ex);
                }

            } else {
                throw new ServletException("Unable to update student.", e);
            }
        }
    }

    private void showEditPage(HttpServletRequest request,
                              HttpServletResponse response, int id)
            throws ServletException, IOException {

        try {
            Student student = dao.getStudentById(id);

            if (student == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                                   "Student ID not found.");
                return;
            }

            request.setAttribute("student", student);

            request.getRequestDispatcher(
                "/WEB-INF/views/student-edit.jsp"
            ).forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}