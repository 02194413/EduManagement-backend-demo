package com.lzp.service;

import com.lzp.pojo.Clazz;
import com.lzp.pojo.ClazzQueryParam;
import com.lzp.pojo.PageResult;

import java.util.List;

public interface ClazzService {
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    void deleteById(Integer id);

    void insertClazz(Clazz clazz);

    Clazz selectById(Integer id);

    void update(Clazz clazz);

    List<Clazz> alllist();
}
