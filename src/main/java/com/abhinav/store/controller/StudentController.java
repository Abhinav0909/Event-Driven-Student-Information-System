package com.abhinav.store.controller;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.abhinav.store.dto.StudentDTO;
import com.abhinav.store.entity.Student;
import com.abhinav.store.service.StudentService;

import java.util.*;

@RestController
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @GetMapping("/students")
    public List<Student> getStudents() {
        return studentService.getAllStudents();
    }

    // we use get function to get the value else throws exception as findbyid  returns empty if there is no entry.
    @GetMapping("/students/{id}")
    public Student getStudent(@PathVariable int id){
        return studentService.getStudentById(id);
    }
     
     @PostMapping("/students/add")
     @ResponseStatus(code = HttpStatus.CREATED)
     public void addStudent(@RequestBody StudentDTO student){
        studentService.addStudent(student);
     }

     @PutMapping("/students/update/{id}]")
     public Student updateStudent(@PathVariable int id,@RequestBody StudentDTO student){
       return studentService.updateStudent(id, student);
     }

     @DeleteMapping("/students/delete/{id}")
     public void deleteStudent(@PathVariable int id){
        studentService.deleteStudent(id);
     }
    
}
