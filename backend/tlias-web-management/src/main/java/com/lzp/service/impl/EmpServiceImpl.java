package com.lzp.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.lzp.mapper.EmpExprMapper;
import com.lzp.mapper.EmpMapper;
import com.lzp.pojo.*;
import com.lzp.service.EmpLogService;
import com.lzp.service.EmpService;
import com.lzp.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {


//    传统分页查询
    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;

    @Autowired
    private EmpLogService empLogService;
  //  @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize) {
//        //调用mapper接口查询总记录数
//        Long total = empMapper.count();
//
//        //调用mapper接口查询结果列表
//        Integer start = (page-1)*pageSize;
//        List<Emp> rows = empMapper.list(start,pageSize);
//
//        //组装并返回结果
//        return new PageResult<Emp>(total,rows);
//    }

//    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize,
//                                String name , Integer gender,
//                                LocalDate begin,
//                                LocalDate end) {
//        //设置分页参数-PageHelper
//        PageHelper.startPage(page,pageSize);
//
//        //执行查询
//        List<Emp> empList = empMapper.list(name , gender,
//                begin,
//                end);
//
//        //封装结果并返回
//        Page<Emp> p=(Page<Emp>) empList;
//        return new PageResult<Emp>(p.getTotal(),p.getResult());
//
//    }

    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        //设置分页参数-PageHelper
        PageHelper.startPage(empQueryParam.getPage(),empQueryParam.getPageSize());

        //执行查询
        List<Emp> empList = empMapper.list(empQueryParam);

        //封装结果并返回
        Page<Emp> p=(Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void save(Emp emp) throws Exception{


        try {
            //保存员工基本信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);


            //int i=1/0;
            //保存工作经历
            List<EmpExpr> exprList = emp.getExprList();
            if(!CollectionUtils.isEmpty(exprList)){
                //遍历
                exprList.forEach(empExpr -> {
                    empExpr.setEmpId(emp.getId());
                });

                empExprMapper.insertBatch(exprList);
            }
        } finally {
            //记录操作日志
            EmpLog empLog = new EmpLog(null,LocalDateTime.now(),"新增员工:"+emp);
            empLogService.insertLog(empLog);
        }


    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<Integer> ids) {
        //删除基本信息
        empMapper.deleteByIds(ids);


        //删除工作经历信息
        empExprMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void update(Emp emp) {
        //根据id修改员工基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);

        //根据员工id修改工作经历
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));

        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            //遍历
            exprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });

            empExprMapper.insertBatch(exprList);
        }



    }

    @Override
    public List<Emp> getAll() {
        return empMapper.getAll();
    }

    @Override
    public LoginInfo login(Emp emp) {
        //调用接口查询
        Emp e=empMapper.selectByUsernameAndPassword(emp);
        //判断是否存在员工，若存在，组装信息
        if(e!=null){
            log.info("员工登录成功:{}",e);

            //生成jwt令牌
            Map<String,Object> dataMap = new HashMap<>();
            dataMap.put("id",e.getId());
            dataMap.put("username",e.getUsername());
            String jwt= JwtUtils.generateJwt(dataMap);

            return new LoginInfo(e.getId(),e.getUsername(),e.getName(),jwt);
        }


        //不存在返回NULL
        return null;
    }
}
