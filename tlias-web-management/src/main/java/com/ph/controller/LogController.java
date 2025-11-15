package com.ph.controller;

import com.ph.pojo.LogQueryParam;
import com.ph.pojo.OperateLog;
import com.ph.pojo.PageResult;
import com.ph.pojo.Result;
import com.ph.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController

public class LogController {
    @Autowired
    private LogService logService;
    // Pagination Query
    @GetMapping("/log/page")
    public Result page(LogQueryParam logQueryParam){
        log.info("Pagination query: {}",logQueryParam);
        PageResult<OperateLog> pageResult=logService.page(logQueryParam);
        return Result.success(pageResult);
    }
}
