package com.lzp.mapper;

import com.lzp.pojo.Clazz;
import com.lzp.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ClazzMapper {


    List<Clazz> list(ClazzQueryParam clazzQueryParam);

    void delete(Integer id);

    void insert(Clazz clazz);

    @Select("select * from clazz where id=#{id}")
    Clazz selectById(Integer id);

    void update(Clazz clazz);

    @Select("select * from clazz")
    List<Clazz> alllist();
}
