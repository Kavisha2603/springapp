package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Instructor;

public interface InstructorService {
    Instructor save(Instructor instructor);
    List<Instructor> getAll();
    Instructor getById(Long id);
    Instructor update(Long id, Instructor instructor);
}
