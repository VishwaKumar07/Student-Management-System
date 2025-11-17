package com.techietact.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.techietact.dao.StudentDAO;
import com.techietact.dao.StudentDAOImpl;

public class DeleteStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int studentId = Integer.parseInt(request.getParameter("studentId"));
        StudentDAO dao = new StudentDAOImpl();
        int status = dao.deleteStudent(studentId);
        if (status > 0) {
            response.sendRedirect("deleteSucess.html");
        } else {
            response.getWriter().print("Failed to delete student.");
        }
    }
}
