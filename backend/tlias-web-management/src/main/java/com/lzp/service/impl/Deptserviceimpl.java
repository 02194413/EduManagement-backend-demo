package com.lzp.service.impl;

import com.lzp.exception.DeleteException;
import com.lzp.mapper.DeptMapper;
import com.lzp.mapper.EmpMapper;
import com.lzp.pojo.Dept;
import com.lzp.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class Deptserviceimpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;
    @Autowired
    private EmpMapper empMapper;
    @Override
    public List<Dept> findALl() {
        return deptMapper.findALl();
    }

    @Override
    public void deleteById(Integer id) {

        int deptEmp=empMapper.countEmpByDeptId(id);

        if(deptEmp>0){
            throw new DeleteException("对不起，该部门下有员工，不能直接删除！");
        }


        deptMapper.deleteById(id);
    }

    @Override
    public void add(Dept dept) {
        //1.补全基础属性 - createTime,updateTime
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());

        //2.调用持久层方法
        deptMapper.insert(dept);
    }

    @Override
    public Dept getById(Integer id) {
       return deptMapper.getById(id);
    }

    @Override
    public void update(Dept dept) {
        //1.补全基础属性 - updateTime
        dept.setUpdateTime(LocalDateTime.now());

        deptMapper.update(dept);
    }
}
