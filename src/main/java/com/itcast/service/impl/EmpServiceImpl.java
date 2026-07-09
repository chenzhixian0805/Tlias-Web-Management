package com.itcast.service.impl;

import com.itcast.mapper.EmpMapper;
import com.itcast.mapper.EmpExprMapper;
import com.itcast.pojo.Emp;
import com.itcast.pojo.EmpExpr;
import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;
import com.itcast.service.EmpService;
import com.itcast.utils.JwtUtils;
import com.itcast.vo.LoginRequest;
import com.itcast.vo.LoginResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;

    @Override
    public PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end) {
        int start = (page - 1) * pageSize;
        Long total = empMapper.count();
        List<Emp> empList = empMapper.list(start, pageSize, name, gender, begin, end);
        return new PageResult<>(total, empList);
    }

    @Override
    @Transactional
    public Result deleteEmp(Integer id) {
        if (id == null || id <= 0) {
            return Result.error("员工ID不合法");
        }
        Emp emp = empMapper.getEmpById(id);
        if (emp == null) {
            return Result.error("员工不存在");
        }
        empExprMapper.deleteExprByEmpId(id);
        empMapper.deleteEmpById(id);
        return Result.success();
    }

    public List<Integer> parseIds(String idsStr) {
        if (!StringUtils.hasText(idsStr)) {
            return null;
        }
        return Arrays.stream(idsStr.split(","))
                .map(Integer::valueOf)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public Result batchDeleteEmp(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return Result.error("请选择要删除的员工");
        }
        empExprMapper.batchDeleteExpr(ids);
        empMapper.batchDeleteEmp(ids);
        return Result.success();
    }

    // ============ 新增员工 ============
    @Override
    @Transactional
    public Result add(Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        emp.setPassword("123456");
        empMapper.insert(emp);

        List<EmpExpr> exprList = emp.getExprList();
        if (exprList != null && !exprList.isEmpty()) {
            for (EmpExpr expr : exprList) {
                expr.setEmpId(emp.getId());
            }
            empExprMapper.batchInsert(exprList);
        }
        return Result.success();
    }

    /**
     * 2.4 根据ID查询员工（含工作经历）
     */
    @Override
    public Result getById(Integer id) {
        Emp emp = empMapper.getEmpAndExprById(id);
        if (emp == null) {
            return Result.error("该员工不存在");
        }
        List<EmpExpr> exprList = empExprMapper.getExprByEmpId(id);
        emp.setExprList(exprList);
        return Result.success(emp);
    }

    /**
     * 2.5 修改员工信息及工作经历
     */
    @Override
    @Transactional
    public Result update(Emp emp) {
        // 1. 更新修改时间
        emp.setUpdateTime(LocalDateTime.now());
        // 2. 调用更新方法（已修复：不再使用insert）
        empMapper.update(emp);

        Integer empId = emp.getId();
        // 3. 先删除该员工原有所有工作经历
        empExprMapper.deleteExprByEmpId(empId);

        // 4. 批量添加新的工作经历
        List<EmpExpr> exprList = emp.getExprList();
        if (exprList != null && !exprList.isEmpty()) {
            exprList.forEach(expr -> expr.setEmpId(empId));
            empExprMapper.batchInsert(exprList);
        }
        return Result.success();
    }

    @Override
    public Result listAll() {
        List<Emp> empList = empMapper.listAll();
        return Result.success(empList);
    }

    @Override
    public Result login(LoginRequest request) {
        // 校验入参非空
        if (request.getUsername() == null || request.getPassword() == null) {
            return Result.error("用户名或密码不能为空");
        }
        // 1. 根据用户名查询员工
        Emp emp = empMapper.selectByUsername(request.getUsername());
        if (emp == null) {
            return Result.error("用户名不存在");
        }

        // 2. 安全校验密码，避免空指针异常
        String dbPwd = emp.getPassword();
        String reqPwd = request.getPassword();
        if (dbPwd == null || !dbPwd.equals(reqPwd)) {
            return Result.error("密码错误");
        }

        // 3. 生成JWT令牌
        String token = JwtUtils.generateToken(emp.getId(), emp.getUsername(), emp.getName());

        // 4. 封装返回数据
        LoginResponse response = new LoginResponse(emp.getId(), emp.getUsername(), emp.getName(), token);
        return Result.success(response);
    }
}