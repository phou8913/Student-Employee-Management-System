package com.ph.controller;

import com.ph.pojo.ClazzOption;
import com.ph.pojo.JobOption;
import com.ph.pojo.Result;
import com.ph.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

//This is for report data statistics

@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {
    @Autowired
    private ReportService reportService;

    // Count the number of the employers
    @GetMapping("/empJobData")
    public Result getEmpJobData() {
        log.info("Count the number of employers");
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }

    // Count employers' gender
    @GetMapping("/empGenderData")
    public Result getEmpgenderData() {
        log.info("Count employers' gender");
        List<Map<String, Object>> genderList = reportService.getEmpGenderData();
        return Result.success(genderList);
    }

    //Count students' degree
    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData() {
        log.info("Count students' degree");
        List<Map<String, Object>> degreeList = reportService.getStudentDegreeData();
        return Result.success(degreeList);

    }

    //Count clazz size
    @GetMapping("/studentCountData")
    public Result getClazzSizeData() {
        log.info("Count clazz size");
        ClazzOption clazzOption = reportService.getClazzSizeData();
        return Result.success(clazzOption);
    }
}
