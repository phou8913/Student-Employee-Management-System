package com.ph.service.impl;

import com.ph.mapper.ClazzMapper;
import com.ph.mapper.EmpMapper;
import com.ph.mapper.StudentMapper;
import com.ph.pojo.ClazzOption;
import com.ph.pojo.JobOption;
import com.ph.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
@Autowired
    private EmpMapper empMapper;

@Autowired
    private StudentMapper studentMapper;

@Autowired
    private ClazzMapper clazzMapper;

    @Override
    public JobOption getEmpJobData() {
        //1. Call a mapper interface to get the statistical data
        List<Map<String, Object>> list = empMapper.countEmpJobData();
        //2. Combine the results and return
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).toList();
        return new JobOption(jobList,dataList);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.countEmpGenderData();
    }

    // Count students' degree
    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        return studentMapper.countStudentDegreeData();    }

    // Count clazz size
    @Override
    public ClazzOption getClazzSizeData() {
        //1. Call a mapper interface to get the statistical data
        List<Map<String, Object>> list = studentMapper.countClazzSizeData();
        //2. Combine the results and return
        List<Object> clazzList = list.stream().map(dataMap -> dataMap.get("clazzname")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("total")).toList();
        return new ClazzOption(clazzList,dataList);
    }
}
