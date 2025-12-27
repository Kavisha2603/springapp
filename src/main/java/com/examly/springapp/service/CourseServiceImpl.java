package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Course;
import com.examly.springapp.repository.CourseRepo;
import com.examly.springapp.service.CourseService;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepo courseRepo;

    public Course addCourse(Course course) {
        return courseRepo.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepo.findById(id);
    }

    public List<Course> getCoursesByInstructor(long instructorId) {
        return courseRepo.findByInstructorInstructorId(instructorId);
    }

    public List<Course> getCoursesByLevel(String level) {
        return courseRepo.findByLevel(level);
    }

    @Override
    public List<Course> getCoursesByInstructor(int instructorId) {
        throw new UnsupportedOperationException("Unimplemented method 'getCoursesByInstructor'");
    }
}
