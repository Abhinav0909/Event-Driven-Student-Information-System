package com.abhinav.store.service;

import org.springframework.stereotype.Service;
import com.abhinav.store.dto.StudentDTO;
import com.abhinav.store.entity.Student;
import com.abhinav.store.repository.StudentRepository;
import java.util.*;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students;
    }

    public Student getStudentById(int id){
        return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    public void addStudent(StudentDTO student){
        // Mapping: Convert DTO data envelope into a Database Entity
        Student newStudent = new Student(student.getName(), student.getPercentage(), student.getBranch());
        studentRepository.save(newStudent);
     }

     public Student updateStudent(int id, StudentDTO student){
        Student existingStudent = getStudentById(id);
        if(existingStudent == null){
            System.out.print(" No student found with current credentials");
            return null;
        }
        else{
            if(student.getName() != null){
                existingStudent.setName(student.getName());
            }
            if(student.getPercentage() != 0){
                existingStudent.setPercentage(student.getPercentage());
            }
            if(student.getBranch() != null){
                existingStudent.setBranch(student.getBranch());
            }
        }
        studentRepository.save(existingStudent);
        return existingStudent;
     }

     public void deleteStudent(int id){
        Student existingStudent = getStudentById(id);
        studentRepository.delete(existingStudent);
     }
}
