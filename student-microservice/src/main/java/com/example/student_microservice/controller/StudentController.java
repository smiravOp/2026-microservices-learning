package com.example.student_microservice.controller;

import com.example.student_microservice.DTO.StudentDTO;
import com.example.student_microservice.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/base/student")
@AllArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private StudentService service;

    @PostMapping("/addStudent")
    public ResponseEntity<StudentDTO> createStudent(@RequestBody StudentDTO studentDTO){
        return new ResponseEntity<>(studentService.saveStudent(studentDTO), HttpStatus.CREATED);
    }

    @GetMapping("/fetchAllStudents")
    public ResponseEntity<List<StudentDTO>> getAllStudents(){
        return new ResponseEntity<>(studentService.fetchAllStudents(),HttpStatus.OK);
    }

    @GetMapping("fetchStudentById/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id){
        return new ResponseEntity<>(studentService.fetchStudentById(id),HttpStatus.OK);
    }

    @PutMapping("/updateStudent/{id}")
    public ResponseEntity<StudentDTO> updateStudent(@PathVariable Long id,
                                                    @RequestBody StudentDTO studentDTO){
        studentDTO.setId(id);
        return new ResponseEntity<>(studentService.updateStudent(studentDTO),HttpStatus.OK);
    }

    @DeleteMapping("/deleteStudent/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
       StudentDTO studentDTO = studentService.fetchStudentById(id);
        studentService.deleteStudent(id);
        return new ResponseEntity<>("Record deleted for student: "+studentDTO.getId(),HttpStatus.OK);
    }
}
