package com.ph.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.ph.mapper.ClazzMapper;
import com.ph.pojo.Clazz;
import com.ph.pojo.ClazzQueryParam;
import com.ph.pojo.PageResult;
import com.ph.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;
//    @Override
//    public List<Clazz> findAll() {
//        return clazzMapper.findAll();
//    }

    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        List<Clazz> clazzList = clazzMapper.list(clazzQueryParam);
        Page<Clazz>p=(Page<Clazz>)clazzList;
        return new PageResult<Clazz>(p.getTotal(),p.getResult());
    }

    //Batch delete classes
    @Override
    public void deleteByID(Integer id) {
        clazzMapper.deleteByID(id);
    }

    //Add classes
    @Override
    public void add(Clazz clazz) {
        //1.createTime, updateTime
        clazz.setCreateTime(java.time.LocalDateTime.now());
        clazz.setUpdateTime(java.time.LocalDateTime.now());
        //2.Call Mapper interface method to insert data
        clazzMapper.insert(clazz);
    }

    @Override
    public Clazz getById(Integer id) {
        return clazzMapper.getById(id);
    }

    //Modified classes by ID
    @Override
    public void updateById(Clazz clazz) {
        //1. Update class info by ID
        clazz.setUpdateTime(java.time.LocalDateTime.now());
        clazzMapper.updateById(clazz);
    }

    @Override
    public List<Clazz> findAll() {
        return clazzMapper.findAll();
    }
}
