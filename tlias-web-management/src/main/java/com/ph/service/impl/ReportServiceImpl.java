package com.ph.service.impl;

import com.ph.mapper.EmpMapper;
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
}
