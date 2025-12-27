package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Student;
import com.examly.springapp.repository.StudentRepo;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentRepo repo;

    @PostMapping
    public ResponseEntity<Student> add(@RequestBody Student s) {
        return new ResponseEntity<>(repo.save(s), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAll() {
        return ResponseEntity.ok(repo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) {
        return ResponseEntity.ok(repo.findById(id).get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student s) {
        Student ex = repo.findById(id).get();
        ex.setStudentName(s.getStudentName());
        ex.setEmail(s.getEmail());
        ex.setPhoneNumber(s.getPhoneNumber());
        ex.setAddress(s.getAddress());
        return ResponseEntity.ok(repo.save(ex));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Student> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(repo.findByEmail(email).get());
    }
}
