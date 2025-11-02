package com.ph.service;

import com.ph.pojo.Clazz;
import com.ph.pojo.ClazzQueryParam;
import com.ph.pojo.PageResult;

import java.util.List;

public interface ClazzService {
    //Query all classes
//    List<Clazz> findAll();

    //Paginated query of all class information
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    //Batch delete classes
    void deleteByID(Integer id);

    //Add classes
    void add(Clazz clazz);

    //Query class data by ID
    Clazz getById(Integer id);

    //Modified classes by ID
    void updateById(Clazz clazz);

    //Get all classes
    List<Clazz> findAll();
}
