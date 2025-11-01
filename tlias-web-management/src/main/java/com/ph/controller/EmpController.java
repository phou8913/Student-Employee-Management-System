package com.ph.controller;

import com.ph.pojo.*;
import com.ph.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

//Employee Management Controller
@Slf4j//记录日志
@RequestMapping("/emps")
@RestController
public class EmpController {
    @Autowired
    private EmpService empService;
    /*
    Pagination Query
     */
//    @GetMapping
//    public Result page(@RequestParam(defaultValue = "1") Integer page,
//                       @RequestParam(defaultValue = "10") Integer pageSize,
//                       String name, Integer gender,
//                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
//                       @DateTimeFormat(pattern = "yyyy-MM-dd")LocalDate end){
//    log.info("Pagination query: {},{},{},{},{},{}",page,pageSize,name,gender,begin,end);
//    PageResult<Emp> pageResult =empService.page(page,pageSize,name,gender,begin,end);
//    return Result.success(pageResult);
//    }

    @GetMapping
    public Result page(EmpQueryParam empQueryParam){
        log.info("Pagination query: {}",empQueryParam);
        PageResult<Emp> pageResult =empService.page(empQueryParam);
        return Result.success(pageResult);
    }
    //Add employees
    @PostMapping
    public Result save(@RequestBody Emp emp) throws Exception {
        log.info("Add new employee:{}",emp);
        empService.save(emp);
        return Result.success();
    }

    //Delete Employers
//    @DeleteMapping
//    public Result delete(Integer[] ids){
//        log.info("Delete Employers: {}", Arrays.toString(ids));
//        return Result.success();
//    }

        @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("Delete Employers: {}", ids);
        empService.delete(ids);
        return Result.success();
    }

    /*
    Get employers' info by ID
     */
@GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
    log.info("Query employers' info by ID: {}",id);
    Emp emp =empService.getInfo(id);
    return Result.success(emp);
    }

    /*
    Modify employer
     */

    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("Modify Employer:{}",emp);
        empService.update(emp);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list(){
        log.info("Query all employee data");
        List<Emp> empList = empService.findAll();
        return Result.success(empList);
    }

}
