package com.ph.service;

import com.ph.pojo.ClazzOption;
import com.ph.pojo.JobOption;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
@Service
public interface ReportService {
    //Count the number of employers
    JobOption getEmpJobData();

    //Count the number of employers
    List<Map<String, Object>> getEmpGenderData();

    //Count students' degree
    List<Map<String, Object>> getStudentDegreeData();

    //Count clazz size
    ClazzOption getClazzSizeData();

}
