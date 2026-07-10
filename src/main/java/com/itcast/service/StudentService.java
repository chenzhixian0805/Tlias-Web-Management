package com.itcast.service;

import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;
import com.itcast.pojo.Student;

import java.util.List;

public interface StudentService {
    Result list(String name, Integer degree, Integer clazzId, Integer page, Integer pageSize);

    /**
     * 批量删除学员
     */
    Result deleteByIds(List<Integer> ids);

    /**
     * 添加学员
     */
    Result add(Student student);

    /**
     * 根据ID查询学员
     */
    Result getById(Integer id);

    /**
     * 修改学员信息
     */
    Result update(Student student);

    /**
     * 违纪处理
     */
    Result violation(Integer id, Integer score);

}