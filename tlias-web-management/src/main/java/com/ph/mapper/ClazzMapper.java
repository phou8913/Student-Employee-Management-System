package com.ph.mapper;

import com.ph.pojo.Clazz;
import com.ph.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

// Query all classes
@Mapper
public interface ClazzMapper {
//
//    @Select("select id,name,room,begin_date,end_date,master_id,subject,create_time,update_time " +
//            "from clazz order by update_time desc;")
//    List<Clazz> findAll();



    //paginated query of all class information
    List<Clazz> list(ClazzQueryParam clazzQueryParam);

    //Batch delete classes
    @Delete("delete from clazz where id=#{id}")
    void deleteByID(Integer id);

    //Add classes
    @Insert("insert into clazz(name,room,begin_date,end_date,master_id,subject,create_time,update_time) " +
        "values(#{name},#{room},#{beginDate},#{endDate},#{masterId},#{subject},#{createTime},#{updateTime})")
    void insert(Clazz clazz);

    //Query class data by ID
    Clazz getById(Integer id);

    //Modified classes by ID
    void updateById(Clazz clazz);

    //Get all classes
    @Select("select id,name,room,begin_date,end_date,master_id,subject,create_time,update_time " +
            "from clazz order by update_time desc;")
    List<Clazz> findAll();
}
