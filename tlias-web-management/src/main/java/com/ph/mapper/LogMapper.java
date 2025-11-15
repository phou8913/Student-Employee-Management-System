package com.ph.mapper;

import com.ph.pojo.LogQueryParam;
import com.ph.pojo.OperateLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LogMapper {

    List<OperateLog> list(LogQueryParam logQueryParam);
}
