package com.itcast.service;

import com.itcast.pojo.Dept;

import java.util.List;

/**
 * 部门功能的业务逻辑层接口
 */
public interface DeptService {
    /**
     * 查询全部部门列表
     * @return
     */
    List<Dept> findAll();

    /**
     * 删除部门
     * @param id
     */
    void deleteDeptById(Integer id);

    /**
     * 新增部门
     * @param dept
     */
    void saveDept(Dept dept);

    Dept getDeptById(Integer id);

    void updateDept(Dept dept);
}
