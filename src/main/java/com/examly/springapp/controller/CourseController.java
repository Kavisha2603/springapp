package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Course;
import com.examly.springapp.repository.CourseRepo;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseRepo repo;

    @PostMapping
    public ResponseEntity<Course> add(@RequestBody Course course) {
        return new ResponseEntity<>(repo.save(course), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAll() {
        return ResponseEntity.ok(repo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getById(@PathVariable Long id) {
        return ResponseEntity.ok(repo.findById(id).get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> update(@PathVariable Long id, @RequestBody Course c) {

        Course ex = repo.findById(id).get();
        ex.setCourseName(c.getCourseName());
        ex.setDescription(c.getDescription());
        ex.setDuration(c.getDuration());
        ex.setPrice(c.getPrice());
        ex.setLevel(c.getLevel());
        ex.setInstructor(c.getInstructor());

        return ResponseEntity.ok(repo.save(ex));
    }

    @GetMapping("/instructor/{id}")
    public ResponseEntity<List<Course>> getByInstructor(@PathVariable Long id) {
        return ResponseEntity.ok(repo.findByInstructorInstructorId(id));
    }

    @GetMapping("/level/{level}")
    public ResponseEntity<?> getByLevel(@PathVariable String level) {

        List<Course> list = repo.findByLevel(level);

        if (list == null || list.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No courses found at level: " + level);
        }

        return ResponseEntity.ok(list);
    }
}
