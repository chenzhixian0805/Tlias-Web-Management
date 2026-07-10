package com.itcast.service;

import com.itcast.pojo.Emp;
import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;
import com.itcast.vo.LoginRequest;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {
    PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);
    Result deleteEmp(Integer id);
    Result batchDeleteEmp(List<Integer> ids);
    Result add(Emp emp);
    /**
     * 2.4 根据ID查询员工（含工作经历）
     */
    Result getById(Integer id);
    /**
     * 2.5 修改员工（含工作经历）
     */
    Result update(Emp emp);
    Result listAll();

    Result login(LoginRequest request);


}