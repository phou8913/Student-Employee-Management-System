package com.ph.service.impl;

import com.ph.mapper.DeptMapper;
import com.ph.pojo.Dept;
import com.ph.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service

public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;
    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    @Override
    public void deleteByID(Integer id) {
        deptMapper.deleteByID(id);
    }

    @Override
    public void add(Dept dept) {
        //1. createTime, updateTime
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());

        //2. Call Mapper interface method to insert data
        deptMapper.insert(dept);
    }

    @Override
    public Dept getByID(Integer id) {
        return deptMapper.getByID(id);
    }

    @Override
    public void update(Dept dept) {
        //1. Complete basic attributes-updateTime
        dept.setUpdateTime(LocalDateTime.now());
        //2.Call Mapper interface method to update data
        deptMapper.update(dept);

    }
}
