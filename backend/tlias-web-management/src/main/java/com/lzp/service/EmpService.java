package com.lzp.service;

import com.lzp.pojo.Emp;
import com.lzp.pojo.EmpQueryParam;
import com.lzp.pojo.LoginInfo;
import com.lzp.pojo.PageResult;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {
//    PageResult<Emp> page(Integer page, Integer pageSize,
//                         String name , Integer gender,
//                         LocalDate begin,
//                         LocalDate end);

    PageResult<Emp> page(EmpQueryParam empQueryParam);


    void save(Emp emp) throws Exception;

    void delete(List<Integer> ids);

    Emp getInfo(Integer id);

    void update(Emp emp);

    List<Emp> getAll();

    LoginInfo login(Emp emp);
}
