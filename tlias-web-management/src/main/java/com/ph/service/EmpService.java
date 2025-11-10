package com.ph.service;

import com.ph.pojo.Emp;
import com.ph.pojo.EmpQueryParam;
import com.ph.pojo.LoginInfo;
import com.ph.pojo.PageResult;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {
    /**
     * Pagination Query
     *  page
     *  number of entries showed in every page
     */
//    PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    /**
     * Add new employees
     * @param emp
     */
    void save(Emp emp) throws Exception;
/*
Batch delete employers
 */
    void delete(List<Integer> ids);

    /*
    Get employers' info by ID
     */
    Emp getInfo(Integer id);

    /*
    Modify Employers
     */
    void update(Emp emp);


    //Get all employees
    List<Emp> findAll();

    //Login
    LoginInfo login(Emp emp);
}
