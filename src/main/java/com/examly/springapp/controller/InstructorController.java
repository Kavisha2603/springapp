package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;
import com.examly.springapp.service.InstructorService;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    @Autowired
    private InstructorService service;

    @Autowired
    private InstructorRepo repo;

    @PostMapping
    public ResponseEntity<Instructor> add(@RequestBody Instructor instructor) {
        if (instructor == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(service.save(instructor), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Instructor>> getAll() {
        List<Instructor> list = service.getAll();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Instructor> update(@PathVariable Long id, @RequestBody Instructor instructor) {
        return ResponseEntity.ok(service.update(id, instructor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/page/{page}/{size}")
    public Page<Instructor> paginate(@PathVariable int page, @PathVariable int size) {
        return repo.findAll(PageRequest.of(page, size, Sort.by("instructorId")));
    }

    @GetMapping("/specialization/{spec}")
    public ResponseEntity<?> getBySpecialization(@PathVariable String spec) {
        List<Instructor> list = repo.findBySpecialization(spec);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No instructors found with specialization: " + spec);
        }
        return ResponseEntity.ok(list);
    }
}
