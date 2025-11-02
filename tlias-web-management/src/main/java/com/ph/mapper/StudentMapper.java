package com.ph.mapper;

import com.ph.pojo.Student;
import com.ph.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Update;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;

@Mapper
public interface StudentMapper {
    // Pagination query for students
    List<Student> list(StudentQueryParam studentQueryParam);

    // Add a new student
    @Options(useGeneratedKeys = true, keyProperty = "id")// Get generated key
    void insert(Student student);

    // Query student by ID
    Student getById(Integer id);

    // Update student information
    void update(Student student);

    // Batch delete students
    void deleteBatch(List<Integer> ids);

    // Record violation
    @Update("update student set violation_score=violation_score+#{score} where id=#{id}")
    void violation(Integer id, Integer score);
}
