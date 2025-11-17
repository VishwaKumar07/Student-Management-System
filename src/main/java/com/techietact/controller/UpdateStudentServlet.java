package com.techietact.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.techietact.bo.Student;
import com.techietact.dao.StudentDAO;
import com.techietact.dao.StudentDAOImpl;

public class UpdateStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Student student = new Student();
        student.setStudentId(Integer.parseInt(request.getParameter("studentId")));
        student.setStudentName(request.getParameter("studentName"));
        student.setFatherName(request.getParameter("fatherName"));
        student.setMotherName(request.getParameter("motherName"));
        student.setGender(request.getParameter("gender"));
        student.setDob(request.getParameter("dob"));
        student.setEmail(request.getParameter("email"));
        student.setAddress(request.getParameter("address"));
        student.setContactNo(Long.parseLong(request.getParameter("contactNo")));
        student.setMarks(Integer.parseInt(request.getParameter("marks")));

        StudentDAO dao = new StudentDAOImpl();
        int status = dao.updateStudent(student);

        if (status > 0) {
            response.sendRedirect("updateSucess.html");
        } else {
            response.getWriter().print("Failed to update student.");
        }
    }
}
