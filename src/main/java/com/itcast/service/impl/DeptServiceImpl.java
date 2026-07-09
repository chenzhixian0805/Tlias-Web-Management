package com.itcast.service.impl;

import com.itcast.mapper.DeptMapper;
import com.itcast.pojo.Dept;
import com.itcast.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

// @Service只能放在类上面
@Service
public class DeptServiceImpl implements DeptService {

    // 注入Mapper，删掉多余的DeptService成员
    @Autowired
    private DeptMapper deptMapper;

    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    @Override
    public void deleteDeptById(Integer id){
        deptMapper.deleteDeptById(id);
    }

    @Override
    public void saveDept(Dept dept) {
        //1.补全基础属性 --createTime,updateTime
        //将部门的创建时间与更新时间设置为系统的当前时间
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        //2.调用Mapper接口方法实现插入部门数据
        deptMapper.insertDept(dept);
    }
    @Override
    public Dept getDeptById(Integer id) {
        return deptMapper.getDeptById(id);
    }

    @Override
    public void updateDept(Dept dept) {
        //1.补全基础属性  --UpdateTime
        dept.setUpdateTime(LocalDateTime.now());
        //2.调用Mapper接口方法更新部门信息
        deptMapper.updateDept(dept);
    }
}