package com.ph.controller;

import com.ph.anno.Log;
import com.ph.pojo.Dept;
import com.ph.pojo.Result;
import com.ph.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.logging.Logger;

@Slf4j
@RestController
public class DeptController {

//    private static final Logger log= LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private DeptService deptService;
//    @RequestMapping(value = "/depts",method = RequestMethod.GET)
    @GetMapping("/depts")
    public Result list(){
//        System.out.println("Query all department data");
        log.info("Query all department data");
       List<Dept>deptList= deptService.findAll();
       return Result.success(deptList);
    }

    //Delete departments by ID
    //Method1: HttpServletRequest
//    @DeleteMapping("/depts")
//    public Result delete(HttpServletRequest request){
//        String idStr = request.getParameter("id");
//        int id = Integer.parseInt(idStr);
//        System.out.println("Delete department by ID: "+id);
//        return Result.success();


//    //Method2 @RequestParam
//    @DeleteMapping("/depts")
//    public Result delete(@RequestParam("id") Integer deptID) {
//        System.out.println("Delete department by ID: " + deptID);
//        return Result.success();

    //Method3 Omit @RequestParam (The request parameter names passed from the frontend
    // are the same as the parameter names of the method on the server.)[Recommended]
    @Log
        @DeleteMapping("/depts")
    public Result delete(Integer id) {
//        System.out.println("Delete department by ID: " + id);
            log.info("Delete department by ID: {}",id);
        deptService.deleteByID(id);
        return Result.success();
    }

    /*
    Add departments
     */
    @Log
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept){
//        System.out.println("Added departments: "+dept);
        log.info("Added departments: {}",dept);
        deptService.add(dept);
        return Result.success();
    }
    /*
    Query department by ID
    * */
    //Method1
//    @GetMapping("/depts/{id}")
//    public Result getInfo(@PathVariable("id") Integer deptID){
//        System.out.println("Query departments by ID: "+deptID);
//        return Result.success();
//    }

    //Method2
    @GetMapping("/depts/{id}")
    public Result getInfo(@PathVariable Integer id){
//        System.out.println("Query departments by ID: "+id);
        log.info("Query departments by ID: {}",id);
        Dept dept=deptService.getByID(id);
        return Result.success(dept);
    }

    /**
     * Modify department
     * */
    @Log
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept){
//        System.out.println("Modify department: "+dept);
        log.info("Modify department: {}",dept);
        deptService.update(dept);
        return Result.success();
    }
}
