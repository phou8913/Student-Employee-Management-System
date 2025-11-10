package com.ph.mapper;

import com.ph.pojo.Emp;
import com.ph.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/*
Employee info
 */
@Mapper
public interface EmpMapper {


    //The original way for pagination
///*
//* Query number of all entries
//* */@Select("select count(*) from emp e left join dept d on e.dept_id=d.id")
//    public Long count();
///*
//* Pagination query
//* */
//@Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id=d.id " +
//        "order by e.update_time desc limit #{start},#{pageSize}")
//    public List<Emp> list(Integer start,Integer pageSize);

//    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id=d.id order by e.update_time desc")
//    public List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);

//conditional query
List<Emp> list(EmpQueryParam empQueryParam);

    /**
     * Add new employees' basic info
     * @param emp
     */
    @Options(useGeneratedKeys = true,keyProperty = "id")//Get generated key
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)" +
            "values(#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime});")
    void insert(Emp emp);

    /*
    Delete employers' data by ID
     */
    void deleteByIds(List<Integer> ids);

    /*
    Query employers' info and work experiences by ID
     */
    Emp getById(Integer id);

    /*
    Update employers' info by ID
     */
    void updateById(Emp emp);

    // Count the number of employers
    @MapKey("pos")
    List<Map<String, Object>> countEmpJobData();

    //Count the number of employers' gender
    @MapKey("name")
    List<Map<String, Object>> countEmpGenderData();

    //Get all employees
    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id=d.id order by e.update_time desc;")
    List<Emp> findAll();

    //Select employee by username and password
    @Select("select id, username, name from emp where username=#{username} and password=#{password};")
    Emp selectByUsernameAndPassword(Emp emp);
}
