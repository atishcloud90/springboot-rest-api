package com.main.service;

import com.main.entities.Student;
import com.main.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class studentServiceImpl implements StudentService{
   @Autowired
   private StudentRepository studentRepository;
    @Override
    public Student addStudent(Student s1) {
        return (Student) studentRepository.save(s1);
    }
}
