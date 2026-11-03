package com.example.Student_Management_App;

import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {
    public void save ( )
    {
        System.out.println("Student saved successfully");
    }
}
