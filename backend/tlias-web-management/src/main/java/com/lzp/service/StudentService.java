package com.lzp.service;

import com.lzp.pojo.PageResult;
import com.lzp.pojo.Student;
import com.lzp.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    void deleteByIds(List<Integer> ids);

    void addStudent(Student student);

    Student getInfoById(Integer id);

    void updateStudent(Student student);

    void updateViolation(Integer id, Integer score);
}
