package com.techietact.dao;

import com.techietact.bo.Student;
import java.util.List;

public interface StudentDAO {
    int addStudent(Student student);
    int updateStudent(Student student);
    int deleteStudent(int studentId);
    Student getStudentById(int studentId);
    List<Student> getAllStudents();
}
