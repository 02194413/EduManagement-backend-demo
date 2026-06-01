package com.lzp.controller;

import com.lzp.pojo.PageResult;
import com.lzp.pojo.Result;
import com.lzp.pojo.Student;
import com.lzp.pojo.StudentQueryParam;
import com.lzp.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){
        log.info("分页查询学生信息:{}",studentQueryParam);
        PageResult<Student> pageResult=studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }

    @DeleteMapping("/{ids}")
    public Result deleteByIds(@PathVariable List<Integer> ids){
        log.info("根据id批量删除学生:{}",ids);
        studentService.deleteByIds(ids);
        return Result.success();
    }

    @PostMapping
    public Result addStudent(@RequestBody Student student){
        log.info("添加学生:{}",student);
        studentService.addStudent(student);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getInfoById(@PathVariable Integer id){
        log.info("根据id查询学生信息:{}",id);
        Student student=studentService.getInfoById(id);
        return Result.success(student);
    }

    @PutMapping
    public Result update(@RequestBody Student student){
        log.info("更新学生信息:{}",student);
        studentService.updateStudent(student);
        return Result.success();
    }

    @PutMapping("/violation/{id}/{score}")
    public Result updateViolation(@PathVariable Integer id,@PathVariable Integer score){
        log.info("违纪处理:{},{}",id,score);
        studentService.updateViolation(id,score);
        return Result.success();
    }
}
