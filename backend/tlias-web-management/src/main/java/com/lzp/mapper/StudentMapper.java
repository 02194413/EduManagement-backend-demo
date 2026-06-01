package com.lzp.mapper;

import com.lzp.pojo.Student;
import com.lzp.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    List<Student> list(StudentQueryParam studentQueryParam);

    void deleteByIds(List<Integer> ids);

    void insert(Student student);

    @Select("select * from student where id=#{id}")
    Student selectById(Integer id);

    void update(Student student);

    void updateVialation(Integer id,Integer score);

    @MapKey("name")
    List<Map<String, Object>> countStudentDegreeData();

    @MapKey("name")
    List<Map<String, Object>> countStudentClazzData();

    Integer countStudentByClazzId(Integer clazzId);
}
