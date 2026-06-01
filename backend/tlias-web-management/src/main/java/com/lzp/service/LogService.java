package com.lzp.service;

import com.lzp.pojo.OperateLog;
import com.lzp.pojo.PageResult;

public interface LogService {
    PageResult<OperateLog> page(Integer page, Integer pageSize);
}
