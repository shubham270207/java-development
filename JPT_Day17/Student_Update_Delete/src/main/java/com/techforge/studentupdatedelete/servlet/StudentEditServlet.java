package com.techforge.studentupdatedelete.servlet;

import java.io.IOException;

import com.techforge.studentupdatedelete.dao.StudentDAO;
import com.techforge.studentupdatedelete.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student-form")
public class StudentEditServlet extends HttpServlet {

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
            int id = Integer.parseInt(request.getParameter("id"));

            if (id <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            Student student = dao.getStudentById(id);

            if (student == null) {
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Student ID not found."
                );
                return;
            }

            request.setAttribute("student", student);

            request.getRequestDispatcher(
                "/WEB-INF/views/student-edit.jsp"
            ).forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                               "Invalid student ID.");
        } catch (Exception e) {
            throw new ServletException("Unable to load student.", e);
        }
    }
}