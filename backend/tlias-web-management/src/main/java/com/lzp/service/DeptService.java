package com.lzp.service;

import com.lzp.pojo.Dept;

import java.util.List;

public interface DeptService {
    List<Dept> findALl();

    void deleteById(Integer id);

    void add(Dept dept);

    Dept getById(Integer id);

    void update(Dept dept);
}
