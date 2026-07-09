package com.itcast.service;

import com.itcast.pojo.Clazz;
import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;
import java.time.LocalDate;

public interface ClazzService {

    /**
     * 3.1 班级列表条件分页查询
     */
    Result list(Integer page, Integer pageSize, String name, LocalDate begin, LocalDate end);

    /**
     * 根据ID删除班级
     */
    Result deleteById(Integer id);

    /**
     * 添加班级
     */
    Result add(Clazz clazz);

    /**
     * 根据ID查询班级信息
     */
    Result getById(Integer id);

    /**
     * 修改班级信息
     */
    Result update(Clazz clazz);

    /**
     * 查询所有班级信息
     */
    Result listAll();
}