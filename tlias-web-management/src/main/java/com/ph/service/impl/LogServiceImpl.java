package com.ph.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.ph.mapper.LogMapper;
import com.ph.pojo.LogQueryParam;
import com.ph.pojo.OperateLog;
import com.ph.pojo.PageResult;
import com.ph.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service

public class LogServiceImpl implements LogService {

    @Autowired
    private LogMapper logMapper;


    @Override
    public PageResult<OperateLog> page(LogQueryParam logQueryParam) {
        //1.set Pagination parameter(PageHelper)
        PageHelper.startPage(logQueryParam.getPage(), logQueryParam.getPageSize());
        //2.Execute Query
        List<OperateLog> operateLogList =logMapper.list(logQueryParam);
        //3.Parse the query result and encapsulate the data
        Page<OperateLog> p=(Page<OperateLog>)operateLogList;
        return new PageResult<OperateLog>(p.getTotal(),p.getResult());
    }
}
