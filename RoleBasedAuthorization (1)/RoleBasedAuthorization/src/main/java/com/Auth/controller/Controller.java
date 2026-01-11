package com.Auth.controller;

import com.Auth.StudentRepository;
import com.Auth.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class Controller {

    @Autowired
    StudentRepository studentRepository;

    @GetMapping("/students")
    public List<Student> getAllStudents()
    {
        return studentRepository.findAll();
    }

    @PostMapping("/students")
    public Student createStudent(@RequestBody Student student)
    {
        return studentRepository.save(student);
    }

    @PutMapping("/students/{id}")
    public Student update(@PathVariable int id, @RequestBody Student student)
    {
        Student existing = studentRepository.findById(id).get();
        existing.setName(student.getName());
        existing.setMarks(student.getMarks());
        studentRepository.save(existing);

        return existing;
    }

    @DeleteMapping("/students/{id}")
    public Map<String, Boolean> delete(@PathVariable int id)
    {
        Student existing = studentRepository.findById(id).get();
        studentRepository.delete(existing);
        Map<String, Boolean> response = new HashMap<String,Boolean>();
        response.put("Deleted", Boolean.TRUE);
        return response;
    }
}
