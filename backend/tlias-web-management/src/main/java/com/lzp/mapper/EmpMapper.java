package com.lzp.mapper;

import com.lzp.pojo.Emp;
import com.lzp.pojo.EmpQueryParam;
import com.lzp.pojo.JobOption;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Mapper
public interface EmpMapper {

//    查询总记录数
//    @Select("SELECT COUNT(*) FROM emp e LEFT JOIN dept d ON e.dept_id = d.id")
//    public Long count();
//
////    分页查询
//    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id order by " +
//            "e.update_time desc limit #{start},#{pageSize}")
//    public List<Emp> list(Integer start, Integer pageSize);

//    @Select("select e.*,d.name deptName from emp e left join dept d on e.dept_id = d.id order by " +
//            "e.update_time desc")
//    public List<Emp> list(String name , Integer gender,
//                          LocalDate begin,
//                          LocalDate end);

    public List<Emp> list(EmpQueryParam empQueryParam);

    //新增员工基本信息
    @Options(useGeneratedKeys = true,keyProperty = "id")
    @Insert("INSERT INTO emp(username,NAME,gender,phone,job,salary," +
            "image,entry_date,dept_id,create_time,update_time)" +
            "  VALUES (#{username},#{name},#{gender},#{phone}," +
            "#{job},#{salary},#{image},#{entryDate},#{deptId}," +
            "#{createTime},#{updateTime})")
    void insert(Emp emp);

    //批量删除基本信息

    void deleteByIds(List<Integer> ids);

//    根据id查询
    Emp getById(Integer id);

    void updateById(Emp emp);

    @MapKey("pos")
    List<Map<String, Object>> countEmpJobData();

    @MapKey("name")
    List<Map<String, Object>> countEmpGenderData();

    List<Emp> getAll();

    Integer countEmpByDeptId(Integer deptId);

    @Select("select id,username,name from emp where username=#{username} and password=#{password}")
    Emp selectByUsernameAndPassword(Emp emp);
}
