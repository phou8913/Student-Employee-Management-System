package com.ph.controller;

import com.ph.pojo.PageResult;
import com.ph.pojo.Result;
import com.ph.pojo.Student;
import com.ph.pojo.StudentQueryParam;
import com.ph.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Pagination Query
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){
        log.info("Pagination query: {}",studentQueryParam);
        PageResult<Student> pageResult =studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }

    // Add a new student
    @PostMapping
    public Result save(@RequestBody Student student){
        log.info("Add new student: {}",student);
        studentService.save(student);
        return Result.success();
    }

    // Query student by ID
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("Query student by ID: {}", id);
        Student student = studentService.getById(id);
        return Result.success(student);
    }

    //Update student information
    @PutMapping
    public Result update(@RequestBody Student student) {
        log.info("Update student information: {}", student);
        studentService.update(student);
        return Result.success();
    }

    //Batch Delete students
    @DeleteMapping("{ids}")
    public Result delete(@PathVariable List<Integer> ids){
        log.info("Batch delete students: {}", ids);
        studentService.delete(ids);
        return Result.success();
    }

    //Violation
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Integer score){
        log.info("Student violation recorded: {} {} points", id, score);
        studentService.violation(id, score);
        return Result.success();
    }

}
