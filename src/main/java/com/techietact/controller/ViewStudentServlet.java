package com.techietact.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import com.techietact.bo.Student;
import com.techietact.dao.StudentDAO;
import com.techietact.dao.StudentDAOImpl;

public class ViewStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int studentId = Integer.parseInt(request.getParameter("studentId"));
        StudentDAO dao = new StudentDAOImpl();
        Student s = dao.getStudentById(studentId);

        response.setContentType("text/html");

        if (s != null) {
            response.getWriter().println("<!DOCTYPE html>");
            response.getWriter().println("<html><head><title>Student Details</title>");
            response.getWriter().println("<style>");
            response.getWriter().println("body {");
            response.getWriter().println("  font-family: Arial, sans-serif;");
            response.getWriter().println("  margin: 0;");
            response.getWriter().println("  padding: 40px;");
            response.getWriter().println("  background: url('images/58844.jpg');");
            response.getWriter().println("  background-size: cover;");
            response.getWriter().println("  animation: fadeIn 1s ease-in-out;");
            response.getWriter().println("}");

            response.getWriter().println(".box {");
            response.getWriter().println("  background-color: rgba(255, 255, 255, 0.95);");
            response.getWriter().println("  padding: 30px;");
            response.getWriter().println("  border-radius: 10px;");
            response.getWriter().println("  max-width: 600px;");
            response.getWriter().println("  margin: auto;");
            response.getWriter().println("  box-shadow: 0 8px 25px rgba(0,0,0,0.2);");
            response.getWriter().println("  animation: slideUp 1s ease;");
            response.getWriter().println("}");

            response.getWriter().println("@keyframes fadeIn {");
            response.getWriter().println("  from { opacity: 0; }");
            response.getWriter().println("  to { opacity: 1; }");
            response.getWriter().println("}");

            response.getWriter().println("@keyframes slideUp {");
            response.getWriter().println("  from { transform: translateY(50px); opacity: 0; }");
            response.getWriter().println("  to { transform: translateY(0); opacity: 1; }");
            response.getWriter().println("}");

            response.getWriter().println("h2 { color: #2c3e50; text-align: center; }");
            response.getWriter().println("p { font-size: 16px; margin: 8px 0; }");
            response.getWriter().println("a {");
            response.getWriter().println("  display: inline-block;");
            response.getWriter().println("  margin-top: 20px;");
            response.getWriter().println("  padding: 10px 20px;");
            response.getWriter().println("  background: #3498db;");
            response.getWriter().println("  color: #fff;");
            response.getWriter().println("  text-decoration: none;");
            response.getWriter().println("  border-radius: 5px;");
            response.getWriter().println("  transition: background 0.3s ease;");
            response.getWriter().println("}");
            response.getWriter().println("a:hover { background: #2980b9; }");
            response.getWriter().println("</style>");
            response.getWriter().println("</head><body>");
            response.getWriter().println("<div class='box'>");
            response.getWriter().println("<h2>Student Details</h2>");
            response.getWriter().println("<p><strong>ID:</strong> " + s.getStudentId() + "</p>");
            response.getWriter().println("<p><strong>Name:</strong> " + s.getStudentName() + "</p>");
            response.getWriter().println("<p><strong>Father:</strong> " + s.getFatherName() + "</p>");
            response.getWriter().println("<p><strong>Mother:</strong> " + s.getMotherName() + "</p>");
            response.getWriter().println("<p><strong>Gender:</strong> " + s.getGender() + "</p>");
            response.getWriter().println("<p><strong>DOB:</strong> " + s.getDob() + "</p>");
            response.getWriter().println("<p><strong>Email:</strong> " + s.getEmail() + "</p>");
            response.getWriter().println("<p><strong>Address:</strong> " + s.getAddress() + "</p>");
            response.getWriter().println("<p><strong>Contact:</strong> " + s.getContactNo() + "</p>");
            response.getWriter().println("<p><strong>Marks:</strong> " + s.getMarks() + "</p>");
            response.getWriter().println("<a href='index.html'>Back to Home</a>");
            response.getWriter().println("</div></body></html>");
        } else {
            response.getWriter().println("<!DOCTYPE html><html><head><title>Not Found</title>");
            response.getWriter().println("<style>");
            response.getWriter().println("body { font-family: Arial; background-color: #f8d7da; color: #721c24; padding: 40px; text-align: center; }");
            response.getWriter().println("a { text-decoration: none; color: #0056b3; }");
            response.getWriter().println("</style></head><body>");
            response.getWriter().println("<h3>Student not found!</h3>");
            response.getWriter().println("<a href='index.html'>Back to Home</a>");
            response.getWriter().println("</body></html>");
        }
    }
}
