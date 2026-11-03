package com.example.Student_Management_App;

import com.example.Student_Management_App.model.Student;
import com.example.Student_Management_App.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {


    private final com.example.Student_Management_App.repository.StudentRepository repository;

    public StudentService(StudentRepository repository)
    {
        this.repository = repository;

    }
    public Student addStudent (Student student)
    {
        System.out.println("Adding student");
        return repository.save(student);
    }


}
