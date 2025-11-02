package com.ph.service;

import com.ph.pojo.PageResult;
import com.ph.pojo.Student;
import com.ph.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {

    // Pagination query for students
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    // Add a new student
    void save(Student student);

    // Query student by ID
    Student getById(Integer id);

    // Update student information
    void update(Student student);

    // Batch delete students
    void delete(List<Integer> ids);

    // Record violation
    void violation(Integer id, Integer score);
}
