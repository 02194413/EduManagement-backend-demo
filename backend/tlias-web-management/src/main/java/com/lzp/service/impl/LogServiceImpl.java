package com.lzp.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.lzp.mapper.OperateLogMapper;
import com.lzp.pojo.OperateLog;
import com.lzp.pojo.PageResult;
import com.lzp.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogServiceImpl implements LogService {

    @Autowired
    private OperateLogMapper operateLogMapper;

    @Override
    public PageResult<OperateLog> page(Integer page, Integer pageSize) {

        PageHelper.startPage(page,pageSize);

        List<OperateLog> operateLogList=operateLogMapper.list(page,pageSize);

        Page<OperateLog> p=(Page<OperateLog>) operateLogList;
        return new PageResult<OperateLog>(p.getTotal(),p.getResult());


    }
}
