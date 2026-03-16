package com.example.student_microservice.service;


import com.example.student_microservice.DTO.StudentDTO;

import java.util.List;

public interface StudentService {

    StudentDTO saveStudent(StudentDTO studentDTO);

    List<StudentDTO> fetchAllStudents();

    StudentDTO fetchStudentById(Long id);

    StudentDTO updateStudent(StudentDTO studentDTO);

    void deleteStudent(Long id);

}
