package com.ph.service;

import com.ph.pojo.Dept;

import java.util.List;

public interface DeptService {
    //Query all the departments
    List<Dept> findAll();
    //Delete departments by ID
    void deleteByID(Integer id);
    // Add departments
    void add(Dept dept);
    //Query department data by ID
    Dept getByID(Integer id);
    //Modified departments by ID
    void update(Dept dept);
}
