package com.main.controller;
import com.main.entities.Student;
import com.main.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
    @Autowired
private StudentService studentService;
    @GetMapping("/displayName")
    public String displayName(String name) {
        return "SatishSingh";

    }
    @PostMapping("/addStudent")
    public Student addStu(@RequestBody Student s2){
        return studentService.addStudent(s2);

    }
}
