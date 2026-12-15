package com.techforge.studentupdatedelete.servlet;

import java.io.IOException;

import com.techforge.studentupdatedelete.dao.StudentDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student-delete")
public class StudentDeleteServlet extends HttpServlet {

    private StudentDAO dao;

    @Override
    public void init() {
        dao = new StudentDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("student_id"));

            if (id <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            boolean deleted = dao.deleteStudent(id);

            if (deleted) {
                response.sendRedirect(
                    request.getContextPath() + "/students?message=deleted"
                );
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                                   "Student ID not found.");
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                               "Invalid student ID.");
        } catch (Exception e) {
            throw new ServletException("Unable to delete student.", e);
        }
    }
}