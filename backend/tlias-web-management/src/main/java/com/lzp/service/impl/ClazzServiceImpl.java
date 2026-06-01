package com.lzp.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.lzp.exception.DeleteException;

import com.lzp.exception.DeleteException;
import com.lzp.mapper.ClazzMapper;
import com.lzp.mapper.EmpMapper;
import com.lzp.mapper.StudentMapper;
import com.lzp.pojo.Clazz;
import com.lzp.pojo.ClazzQueryParam;
import com.lzp.pojo.PageResult;
import com.lzp.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private EmpMapper empMapper;
    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {

        PageHelper.startPage(clazzQueryParam.getPage(),clazzQueryParam.getPageSize());

        List<Clazz> clazzList=clazzMapper.list(clazzQueryParam);

        LocalDate curr=LocalDate.now();

        if(!CollectionUtils.isEmpty(clazzList)){
            clazzList.forEach(clazz->{
                //若当前时间小于开课时间，则设状态为未开班
                if(curr.isBefore(clazz.getBeginDate())){
                    clazz.setStatus("未开班");
                }
                //若大于结课日期，则设为已结课
                if(curr.isAfter(clazz.getEndDate())){
                    clazz.setStatus("已结课");
                }
                //若在中间，则为在读中
                if(curr.isAfter(clazz.getBeginDate())&&curr.isBefore(clazz.getEndDate())){
                    clazz.setStatus("在读中");
                }
            });
        }

        Page<Clazz> p=(Page<Clazz>) clazzList;
        return new PageResult<Clazz>(p.getTotal(),p.getResult());

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteById(Integer id) {


        int clazzstu=studentMapper.countStudentByClazzId(id);

        if(clazzstu>0){
            throw new DeleteException("对不起，该班级下有学生，不能直接删除！");
        }

        clazzMapper.delete(id);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void insertClazz(Clazz clazz) {

        LocalDateTime curr=LocalDateTime.now();
        clazz.setCreateTime(curr);
        clazz.setUpdateTime(curr);


        clazzMapper.insert(clazz);
    }

    @Override
    public Clazz selectById(Integer id) {
        return clazzMapper.selectById(id);
    }

    @Override
    public void update(Clazz clazz) {
        LocalDateTime curr=LocalDateTime.now();
        clazz.setUpdateTime(curr);

        clazzMapper.update(clazz);
    }

    @Override
    public List<Clazz> alllist() {
        return clazzMapper.alllist();
    }
}
