package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.model.Course;

public interface CourseService {
    Course addCourse(Course course);
    List<Course> getAllCourses();
    Optional<Course> getCourseById(Long id);
    List<Course> getCoursesByInstructor(int instructorId);
    List<Course> getCoursesByLevel(String level);
}
