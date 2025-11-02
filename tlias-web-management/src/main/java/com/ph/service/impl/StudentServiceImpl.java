package com.ph.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.ph.mapper.StudentMapper;
import com.ph.pojo.Emp;
import com.ph.pojo.PageResult;
import com.ph.pojo.Student;
import com.ph.pojo.StudentQueryParam;
import com.ph.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public PageResult<Student> page(StudentQueryParam studentQueryParam) {
        //1. Set Pagination parameters
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());
        //2. Execute Query
       List<Student> studentList=studentMapper.list(studentQueryParam);
       //3. Encapsulate the result
        Page<Student> p=(Page<Student>) studentList;
        return new PageResult<Student>(p.getTotal(),p.getResult());

    }

    @Override
    public void save(Student student) {
        student.setCreateTime(java.time.LocalDateTime.now());
        student.setUpdateTime(java.time.LocalDateTime.now());
        studentMapper.insert(student);
    }

    @Override
    public Student getById(Integer id) {
        return studentMapper.getById(id);
    }

    @Override
    public void update(Student student) {
        student.setUpdateTime(java.time.LocalDateTime.now());
        studentMapper.update(student);
    }

    @Override
    public void delete(List<Integer> ids) {
        studentMapper.deleteBatch(ids);
    }

    @Override
    public void violation(Integer id, Integer score) {
    studentMapper.violation(id, score);
    }
}
