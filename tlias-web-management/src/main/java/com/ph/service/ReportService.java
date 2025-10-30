package com.ph.service;

import com.ph.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    //Count the number of employers
    JobOption getEmpJobData();

    //Count the number of employers
    List<Map<String, Object>> getEmpGenderData();
}
