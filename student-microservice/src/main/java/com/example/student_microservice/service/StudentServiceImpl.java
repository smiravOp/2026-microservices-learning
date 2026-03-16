package com.example.student_microservice.service;

import com.example.student_microservice.DTO.StudentDTO;
import com.example.student_microservice.entity.Student;
import com.example.student_microservice.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService{

    private StudentRepository studentRepository;

    @Override
    public StudentDTO saveStudent(StudentDTO studentDTO) {
        
        Student student = studentRepository.save(mapToStudent(studentDTO));
        return mapToStudentDto(student);
    }

    @Override
    public List<StudentDTO> fetchAllStudents() {

        List<Student> studentList = studentRepository.findAll();
        return studentList.stream()
                .map(this::mapToStudentDto)
                .toList();

    }

    @Override
    public StudentDTO fetchStudentById(Long id) {
       Student student = studentRepository.findById(id).get();
       return mapToStudentDto(student);
    }

    @Override
    public StudentDTO updateStudent(StudentDTO studentDTO) {
        Student fetchedStudent = studentRepository.findById(studentDTO.getId()).get();
        fetchedStudent.setFirstName(studentDTO.getFirstName());
        fetchedStudent.setLastName(studentDTO.getLastName());
        fetchedStudent.setAddressId(studentDTO.getAddressId());
        return mapToStudentDto(fetchedStudent);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    StudentDTO mapToStudentDto(Student student){
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setId(student.getId());
        studentDTO.setFirstName(student.getFirstName());
        studentDTO.setLastName(student.getLastName());
        studentDTO.setAddressId(student.getAddressId());
        return studentDTO;
    }

    Student mapToStudent(StudentDTO studentDTO){
        Student student = new Student();
        student.setId(studentDTO.getId());
        student.setFirstName(studentDTO.getFirstName());
        student.setLastName(studentDTO.getLastName());
        student.setAddressId(studentDTO.getAddressId());
        return student;
    }
}

