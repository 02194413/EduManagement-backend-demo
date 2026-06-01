package com.lzp.controller;

import com.lzp.pojo.*;
import com.lzp.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/clazzs")
public class ClazzController {

    @Autowired
    private ClazzService clazzService;
    @GetMapping()
    public Result page(ClazzQueryParam clazzQueryParam){
        log.info("分页查询，参数:{},{},{},{},{}",clazzQueryParam);
        PageResult<Clazz> pageResult=clazzService.page(clazzQueryParam);
        return Result.success(pageResult);
    }

    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id){
        log.info("删除班级:{}"+ id);
        clazzService.deleteById(id);
        return Result.success();
    }

    @PostMapping
    public Result insertClazz(@RequestBody Clazz clazz){
        log.info("添加班级:{}"+ clazz);
        clazzService.insertClazz(clazz);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result selectById(@PathVariable Integer id){
        log.info("根据id查询班级:{}"+id);
        Clazz clazz =clazzService.selectById(id);
        return Result.success(clazz);
    }

    @PutMapping
    public Result update(@RequestBody Clazz clazz){
        log.info("更新班级信息:{}"+clazz);
        clazzService.update(clazz);
        return Result.success();
    }

    @GetMapping("/list")
    public Result getAllInfo(){
        log.info("查询所有班级信息");
        List<Clazz> clazzList=clazzService.alllist();
        return Result.success(clazzList);
    }




}
