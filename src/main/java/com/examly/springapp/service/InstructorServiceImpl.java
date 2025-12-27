package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;

@Service
public class InstructorServiceImpl implements InstructorService {

    @Autowired
    private InstructorRepo repo;

    public Instructor save(Instructor instructor) {
        return repo.save(instructor);
    }

    public List<Instructor> getAll() {
        return repo.findAll();
    }

    public Instructor getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Instructor update(Long id, Instructor instructor) {
        Instructor existing = repo.findById(id).get();
        existing.setInstructorName(instructor.getInstructorName());
        existing.setEmail(instructor.getEmail());
        existing.setSpecialization(instructor.getSpecialization());
        existing.setPhoneNumber(instructor.getPhoneNumber());
        return repo.save(existing);
    }
}
