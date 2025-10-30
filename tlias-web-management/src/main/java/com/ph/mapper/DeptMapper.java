package com.ph.mapper;

import com.ph.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    //Query all the departments
    //Method1: Manual result mapping
//    @Results({
//            @Result(column = "create_time",property = "createTime"),
//            @Result(column = "update_time",property = "updateTime")
//    })

    //Method2: Alias
    @Select("select id, name, create_time, update_time\n" +
            "from dept order by update_time desc;")
    List<Dept> findAll();
    //Delete departments by ID
    @Delete("delete from dept where id=#{id}")
    void deleteByID(Integer id);

    //Add departments
    @Insert("insert into dept(name,create_time,update_time)values (#{name},#{createTime},#{updateTime})")
    void insert(Dept dept);

    // Query department data by ID
    @Select("select id, name, create_time, update_time from dept where id =#{id};")
    Dept getByID(Integer id);

    //Update departments
    @Update("update dept set name=#{name},update_time=#{updateTime} where id =#{id};")
    void update(Dept dept);
}
