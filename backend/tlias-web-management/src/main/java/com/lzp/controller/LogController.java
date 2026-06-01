package com.lzp.controller;

import com.lzp.mapper.OperateLogMapper;
import com.lzp.pojo.OperateLog;
import com.lzp.pojo.PageResult;
import com.lzp.pojo.Result;
import com.lzp.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/log")
public class LogController {

    @Autowired
    private LogService logService;

    @GetMapping("/page")
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize)
    {
        log.info("分页查询日志信息:{},{}",page,pageSize);
        PageResult<OperateLog> pageResult=logService.page(page,pageSize);
        return Result.success(pageResult);
    }
}
