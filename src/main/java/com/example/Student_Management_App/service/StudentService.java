package com.example.Student_Management_App.service;

import com.example.Student_Management_App.model.Student;
import com.example.Student_Management_App.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository)
    {
        this.repository = repository;
    }
    public Student addStudent(Student student )
    {
        return repository.save(student);
    }

    public List<Student> getAllStudents()
    {
       return repository.findAll();
    }

}
