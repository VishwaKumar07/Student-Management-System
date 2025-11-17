package com.techietact.dao;

import com.techietact.bo.Student;
import java.sql.*;
import java.util.*;

public class StudentDAOImpl implements StudentDAO {

    @Override
    public int addStudent(Student student) {
        int result = 0;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_crud_db", "root", "admin");

            String sql;
            PreparedStatement ps;

            if (student.getStudentId() > 0) {
                sql = "INSERT INTO student_details(student_id, student_name, father_name, mother_name, gender, dob, email, address, contact_no, marks) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                ps = conn.prepareStatement(sql);
                ps.setInt(1, student.getStudentId());
                ps.setString(2, student.getStudentName());
                ps.setString(3, student.getFatherName());
                ps.setString(4, student.getMotherName());
                ps.setString(5, student.getGender());
                ps.setString(6, student.getDob());
                ps.setString(7, student.getEmail());
                ps.setString(8, student.getAddress());
                ps.setLong(9, student.getContactNo());
                ps.setInt(10, student.getMarks());
            } else {
                sql = "INSERT INTO student_details(student_name, father_name, mother_name, gender, dob, email, address, contact_no, marks) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                ps = conn.prepareStatement(sql);
                ps.setString(1, student.getStudentName());
                ps.setString(2, student.getFatherName());
                ps.setString(3, student.getMotherName());
                ps.setString(4, student.getGender());
                ps.setString(5, student.getDob());
                ps.setString(6, student.getEmail());
                ps.setString(7, student.getAddress());
                ps.setLong(8, student.getContactNo());
                ps.setInt(9, student.getMarks());
            }

            result = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public int updateStudent(Student student) {
        int result = 0;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_crud_db", "root", "admin");
            String sql = "UPDATE student_details SET student_name=?, father_name=?, mother_name=?, gender=?, dob=?, email=?, address=?, contact_no=?, marks=? WHERE student_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, student.getStudentName());
            ps.setString(2, student.getFatherName());
            ps.setString(3, student.getMotherName());
            ps.setString(4, student.getGender());
            ps.setString(5, student.getDob());
            ps.setString(6, student.getEmail());
            ps.setString(7, student.getAddress());
            ps.setLong(8, student.getContactNo());
            ps.setInt(9, student.getMarks());
            ps.setInt(10, student.getStudentId());

            result = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public int deleteStudent(int studentId) {
        int result = 0;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_crud_db", "root", "admin");
            String sql = "DELETE FROM student_details WHERE student_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, studentId);
            result = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public Student getStudentById(int studentId) {
        Student s = null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_crud_db", "root", "admin");
            String sql = "SELECT * FROM student_details WHERE student_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                s = new Student();
                s.setStudentId(rs.getInt("student_id"));
                s.setStudentName(rs.getString("student_name"));
                s.setFatherName(rs.getString("father_name"));
                s.setMotherName(rs.getString("mother_name"));
                s.setGender(rs.getString("gender"));
                s.setDob(rs.getString("dob"));
                s.setEmail(rs.getString("email"));
                s.setAddress(rs.getString("address"));
                s.setContactNo(rs.getLong("contact_no"));
                s.setMarks(rs.getInt("marks"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return s;
    }

    @Override
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_crud_db", "root", "admin");
            String sql = "SELECT * FROM student_details";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Student s = new Student();
                s.setStudentId(rs.getInt("student_id"));
                s.setStudentName(rs.getString("student_name"));
                s.setFatherName(rs.getString("father_name"));
                s.setMotherName(rs.getString("mother_name"));
                s.setGender(rs.getString("gender"));
                s.setDob(rs.getString("dob"));
                s.setEmail(rs.getString("email"));
                s.setAddress(rs.getString("address"));
                s.setContactNo(rs.getLong("contact_no"));
                s.setMarks(rs.getInt("marks"));
                list.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
