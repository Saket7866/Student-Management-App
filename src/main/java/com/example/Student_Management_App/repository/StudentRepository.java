package com.example.Student_Management_App.repository;

import com.example.Student_Management_App.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository
{
        private final List<Student> students = new ArrayList<>();

        private Long nextId = 1L;
        public Student save(Student student )
        {
                student.setId(nextId++);
                students.add(student);
                return student ;
        }

        public List<Student> findAll()
        {
                return students;
        }


}
