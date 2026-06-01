package com.lzp.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.lzp.mapper.StudentMapper;
import com.lzp.pojo.PageResult;
import com.lzp.pojo.Student;
import com.lzp.pojo.StudentQueryParam;
import com.lzp.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;
    @Override
    public PageResult<Student> page(StudentQueryParam studentQueryParam) {
        PageHelper.startPage(studentQueryParam.getPage(),studentQueryParam.getPageSize());

        List<Student> studentList=studentMapper.list(studentQueryParam);

        Page<Student> p=(Page<Student>) studentList;
        return new PageResult<Student>(p.getTotal(),p.getResult());
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        studentMapper.deleteByIds(ids);
    }

    @Override
    public void addStudent(Student student) {
        LocalDateTime curr=LocalDateTime.now();
        student.setCreateTime(curr);
        student.setUpdateTime(curr);
        student.setViolationCount(0);
        student.setViolationScore(0);

        studentMapper.insert(student);
    }

    @Override
    public Student getInfoById(Integer id) {

        return studentMapper.selectById(id);
    }

    @Override
    public void updateStudent(Student student) {
        LocalDateTime curr=LocalDateTime.now();
        student.setUpdateTime(curr);

        studentMapper.update(student);
    }

    @Override
    public void updateViolation(Integer id, Integer score) {
        studentMapper.updateVialation(id,score);
    }
}
