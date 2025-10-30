package com.ph.mapper;

import com.ph.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/*
Employee Experience data
 */
@Mapper
public interface EmpExprMapper {
    /**
     * Batch save employee's working experiences
     *
     */
     void insertBatch(List<EmpExpr> exprList);

/*
 * Batch delete employee's working experiences
 */
    void deleteByEmpIds(List<Integer> empIds);
}
