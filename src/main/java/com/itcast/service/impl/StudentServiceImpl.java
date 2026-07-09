package com.itcast.service.impl;
import com.itcast.mapper.StudentMapper;
import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;
import com.itcast.pojo.Student;
import com.itcast.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public Result list(String name, Integer degree, Integer clazzId, Integer page, Integer pageSize) {
        // 1. 参数处理（设置默认值）
        page = (page == null || page < 1) ? 1 : page;
        pageSize = (pageSize == null || pageSize < 1) ? 10 : pageSize;
        // 2. 计算分页起始位置
        int begin = (page - 1) * pageSize;
        // 3. 查询数据和总数
        List<Student> studentList = studentMapper.list(name, degree, clazzId, begin, pageSize);
        Long total = studentMapper.count(name, degree, clazzId);
        // 4. 封装结果
        PageResult<Student> pageResult = new PageResult<>();
        pageResult.setTotal(total);
        pageResult.setRows(studentList);
        return Result.success(pageResult);
    }
    @Override
    @Transactional
    public Result deleteByIds(List<Integer> ids) {
        // 1. 参数校验
        if (ids == null || ids.isEmpty()) {
            return Result.error("参数错误：学员ID不能为空");
        }
        // 2. 执行批量删除
        int rows = studentMapper.deleteByIds(ids);
        // 3. 判断结果
        if (rows > 0) {
            return Result.success();
        } else {
            return Result.error("删除失败：学员不存在");
        }
    }
    @Override
    @Transactional
    public Result add(Student student) {
        // 1. 参数校验
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            return Result.error("学员姓名不能为空");
        }
        if (student.getNo() == null || student.getNo().trim().isEmpty()) {
            return Result.error("学号不能为空");
        }
        if (student.getPhone() == null || student.getPhone().trim().isEmpty()) {
            return Result.error("手机号不能为空");
        }
        if (student.getClazzId() == null) {
            return Result.error("班级ID不能为空");
        }
        // 2. 设置默认值（违纪次数、扣分默认0）
        student.setViolationCount(0);
        student.setViolationScore(0);
        // 3. 执行新增
        int rows = studentMapper.insert(student);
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
        if (id == null || id < 1) {
            return Result.error("学员ID不能为空");
        }
        // 2. 查询学员信息
        Student student = studentMapper.getById(id);
        if (student == null) {
            return Result.error("学员不存在");
        }
        // 3. 返回结果
        return Result.success(student);
    }
    @Override
    @Transactional
    public Result update(Student student) {
        // 1. 参数校验
        if (student.getId() == null || student.getId() < 1) {
            return Result.error("学员ID不能为空");
        }
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            return Result.error("学员姓名不能为空");
        }
        if (student.getNo() == null || student.getNo().trim().isEmpty()) {
            return Result.error("学号不能为空");
        }
        // 2. 执行修改
        int rows = studentMapper.update(student);
        if (rows > 0) {
            return Result.success();
        } else {
            return Result.error("修改失败，学员不存在");
        }
    }
    @Override
    @Transactional
    public Result violation(Integer id, Integer score) {
        // 1. 参数校验
        if (id == null || id < 1) {
            return Result.error("学员ID不能为空");
        }
        if (score == null || score <= 0) {
            return Result.error("扣分分数必须大于0");
        }
        // 2. 执行违纪扣分
        int rows = studentMapper.violation(id, score);
        if (rows > 0) {
            return Result.success();
        } else {
            return Result.error("违纪处理失败，学员不存在");
        }
    }
}