package com.ph.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.ph.mapper.EmpExprMapper;
import com.ph.mapper.EmpMapper;
import com.ph.pojo.*;
import com.ph.service.EmpLogService;
import com.ph.service.EmpService;
import com.ph.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;
//    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize) {
//        //1. Call Mapper Interface to query number of entries
//        Long total = empMapper.count();
//        //2. Call Mapper Interface to query result list
//        Integer start =(page-1)*pageSize;
//        List<Emp> rows = empMapper.list(start, pageSize);
//        //3.Encapsulate result
//        return new PageResult<Emp>(total,rows);
//    }

    //Note:
    //1. sql statement should not be ended with ";"
    //2. PageHelper only process the first one following select operation
    //PageHelper
//    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end) {
//    //1. Set Pagination parameter(PageHelper)
//        PageHelper.startPage(page,pageSize);
//        //2. Execute Query
//        List<Emp> empList = empMapper.list(name, gender, begin, end);
//        //3. Parse the query result and encapsulate the data
//        Page<Emp>p=(Page<Emp>)empList;
//        return new PageResult<Emp>(p.getTotal(),p.getResult());
//    }

    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        //1. Set Pagination parameter(PageHelper)
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());
        //2. Execute Query
        List<Emp> empList = empMapper.list(empQueryParam);
        //3. Parse the query result and encapsulate the data
        Page<Emp>p=(Page<Emp>)empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }
    @Transactional(rollbackFor = {Exception.class})//
    @Override
    public void save(Emp emp) throws Exception {
        try {
            //1. Save employee's basic info
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);

//            int i=1/0;
            //2. Save employee's work experiences
            List<EmpExpr>exprList= emp.getExprList();
            if(!CollectionUtils.isEmpty(exprList)){
                //Iterate over a set,assign values to empId
                exprList.forEach(empExpr->{
                    empExpr.setEmpId(emp.getId());
                });
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            //Record database operation logs
            EmpLog empLog=new EmpLog(null,LocalDateTime.now(),"Newly Added Employee"+emp);
            empLogService.insertLog(empLog);
        }
    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public void delete(List<Integer> ids) {
        //1. Batch delete employers' basic data
        empMapper.deleteByIds(ids);
        //2. Batch delete employers' work experiences
        empExprMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void update(Emp emp) {
        //1. Modify employers' info by ID
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        //2. Modify employers' work experience by ID
        //2.1 Delete first
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        //2.2 Then Add
        List<EmpExpr>exprList=emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
            empExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public List<Emp> findAll() {
        return empMapper.findAll();
    }

    @Override
    public LoginInfo login(Emp emp) {
        //1. Call Mapper Interface to query employers by username and password
        Emp e=empMapper.selectByUsernameAndPassword(emp);
        //2. Check if the employer exists
        if(e!=null){
            //Exists, return LoginInfo
            log.info("User login successful:{}",e);
            //Generate token
            Map<String, Object> claims=new HashMap<>();
            claims.put("id",e.getId());
            claims.put("username",e.getUsername());
            String jwt = JwtUtils.generateToken(claims);
            return new LoginInfo(e.getId(),e.getUsername(),e.getName(),jwt);
        }
        //3. Doesn't exist, return null
        return null;
    }
}
