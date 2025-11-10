package com.ph.controller;

import com.ph.pojo.Emp;
import com.ph.pojo.LoginInfo;
import com.ph.pojo.Result;
import com.ph.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

//
@Slf4j
@RestController
public class LoginController {

    @Autowired
    private EmpService empService;
    @PostMapping("/login")
    public Result login(@RequestBody Emp emp){
        log.info("Login:{}",emp);
        LoginInfo info =empService.login(emp);
        if(info !=null){
            return Result.success(info);
        }
        return  Result.error("Username or password is wrong");
    }
}
