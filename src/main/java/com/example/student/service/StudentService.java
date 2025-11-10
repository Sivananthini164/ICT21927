package com.example.student.service;

import com.example.student.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {
    Student saveStudent(Student student);
    Student getStudentById(Long id);
    void deleteStudent(Long id);
    Page<Student> getAllStudents(Pageable pageable);
    Page<Student> searchStudents(String keyword, Pageable pageable);
    Student updateStudent(Long id, Student studentDetails);
}




