package com.lzp.service.impl;

import com.lzp.mapper.EmpMapper;
import com.lzp.mapper.StudentMapper;
import com.lzp.pojo.ClazzOption;
import com.lzp.pojo.JobOption;
import com.lzp.service.ReportService;
import org.bouncycastle.pqc.crypto.gemss.GeMSSParameters;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public JobOption getEmpJobData() {
        //调用接口，获取统计数据
        List<Map<String,Object>> list=empMapper.countEmpJobData();
        //组装并返回
        List<Object> joblist =list.stream().map(dataMap->dataMap.get("pos")).toList();
        List<Object> datalist =list.stream().map(dataMap->dataMap.get("num")).toList();
        return new JobOption(joblist,datalist);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.countEmpGenderData();
    }

    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        return studentMapper.countStudentDegreeData();
    }

    @Override
    public ClazzOption getStudentCountData() {

        List<Map<String,Object>> list=studentMapper.countStudentClazzData();
        List<Object> clazzList =list.stream().map(dataMap->dataMap.get("name")).toList();
        List<Object> dataList =list.stream().map(dataMap->dataMap.get("value")).toList();

        return new ClazzOption(clazzList,dataList);
    }
}
