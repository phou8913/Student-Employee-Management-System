package com.ph.controller;

import com.ph.pojo.Clazz;
import com.ph.pojo.ClazzQueryParam;
import com.ph.pojo.PageResult;
import com.ph.pojo.Result;
import com.ph.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/clazzs")

@RestController
public class ClazzController {
    //Paginated query of all class information
    @Autowired
    private ClazzService clazzService;

    @GetMapping
    public Result page(ClazzQueryParam clazzQueryParam) {
        log.info("Query all class data: {}", clazzQueryParam);
        PageResult<Clazz> pageResult = clazzService.page(clazzQueryParam);
        return Result.success(pageResult);
    }

//    @GetMapping("/list")
//    public Result list(){
//        log.info("Query all class data");
//        List<Clazz> clazzList = clazzService.findAll();
//        return Result.success(clazzList);
//    }


    //Query class data by ID
    @GetMapping("/{id:\\d+}")
    public Result getById(@PathVariable Integer id) {
        log.info("Get Class by ID: {}", id);
        Clazz clazz = clazzService.getById(id);
        return Result.success(clazz);
    }

    //Batch delete classes
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("Delete Classes: {}", id);
        clazzService.deleteByID(id);
        return Result.success();
    }

    //Add classes
    @PostMapping
    public Result add(@RequestBody Clazz clazz) {
        log.info("Add Class: {}", clazz);
        clazzService.add(clazz);
        return Result.success();
    }

    //Update classes
    @PutMapping
    public Result update(@RequestBody Clazz clazz) {
        log.info("Update Class: {}", clazz);
        clazzService.updateById(clazz);
        return Result.success();
    }

    //Get all classes
    @GetMapping("/list")
    public Result list() {
        log.info("Query all class data");
        List<Clazz> clazzList = clazzService.findAll();
        return Result.success(clazzList);
    }
}
