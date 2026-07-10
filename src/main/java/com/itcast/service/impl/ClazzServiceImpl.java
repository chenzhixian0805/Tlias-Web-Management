package com.itcast.service.impl;
import com.itcast.mapper.ClazzMapper;
import com.itcast.pojo.Clazz;
import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;
import com.itcast.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;
    @Override
    public Result list(Integer page, Integer pageSize, String name, LocalDate begin, LocalDate end) {
        // 1. 计算分页起始索引
        int start = (page - 1) * pageSize;
        // 2. 查询总记录数（带条件）
        Long total = clazzMapper.count(name, begin, end);
        // 3. 查询当前页数据（带条件）
        List<Clazz> clazzList = clazzMapper.list(start, pageSize, name, begin, end);
        // 4. 封装分页结果
        PageResult pageBean = new PageResult(total, clazzList);
        return Result.success(pageBean);
    }
    @Override
    @Transactional
    public Result deleteById(Integer id) {
        // 1. 校验参数
        if (id == null || id <= 0) {
            return Result.error("参数错误：班级ID不能为空");
        }
        // 2. 执行删除
        int rows = clazzMapper.deleteById(id);
        // 3. 判断结果
        if (rows > 0) {
            return Result.success();
        } else {
            return Result.error("删除失败：班级不存在");
        }
    }
    @Override
    @Transactional
    public Result add(Clazz clazz) {
        // 1. 参数校验
        if (clazz.getName() == null || clazz.getName().trim().isEmpty()) {
            return Result.error("班级名称不能为空");
        }
        // 2. 设置默认值（可选）
        if (clazz.getStatus() == null) {
            clazz.setStatus("未开班");
        }
        // 3. 执行新增
        int rows = clazzMapper.insert(clazz);
        // 4. 判断结果
        if (rows > 0) {
            return Result.success();
        } else {
            return Result.error("添加失败");
        }
    }
    @Override
    public Result getById(Integer id) {
        // 1. 参数校验
        if (id == null || id <= 0) {
            return Result.error("参数错误：班级ID不能为空");
        }
        // 2. 查询班级信息
        Clazz clazz = clazzMapper.getById(id);
        // 3. 判断结果
        if (clazz != null) {
            return Result.success(clazz);
        } else {
            return Result.error("查询失败：班级不存在");
        }
    }
    @Override
    @Transactional
    public Result update(Clazz clazz) {
        // 1. 参数校验
        if (clazz.getId() == null || clazz.getId() <= 0) {
            return Result.error("参数错误：班级ID不能为空");
        }
        if (clazz.getName() == null || clazz.getName().trim().isEmpty()) {
            return Result.error("班级名称不能为空");
        }
        // 2. 执行修改
        int rows = clazzMapper.update(clazz);
        // 3. 判断结果
        if (rows > 0) {
            return Result.success();
        } else {
            return Result.error("修改失败：班级不存在");
        }
    }
    @Override
    public Result listAll() {
        List<Clazz> clazzList = clazzMapper.listAll();
        return Result.success(clazzList);
    }
}