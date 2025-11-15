package com.ph.service;

import com.ph.pojo.LogQueryParam;
import com.ph.pojo.OperateLog;
import com.ph.pojo.PageResult;

public interface LogService {

    PageResult<OperateLog> page(LogQueryParam logQueryParam);
}
