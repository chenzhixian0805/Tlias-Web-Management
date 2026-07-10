package com.itcast.controller;

import com.itcast.pojo.Emp;
import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;
import com.itcast.service.EmpService;
import com.itcast.service.impl.EmpServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;

    @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name, Integer gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
        log.info("分页查询：{},{},{},{},{},{}",page,pageSize,name,gender,begin,end);
        PageResult<Emp> pageResult = empService.page(page,pageSize,name,gender,begin,end);
        return Result.success(pageResult);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        log.info("单条删除员工，id:{}",id);
        return empService.deleteEmp(id);
    }

    @DeleteMapping
    public Result batchDelete(@RequestParam String ids){
        log.info("批量删除员工，ids:{}",ids);
        List<Integer> idList = ((EmpServiceImpl) empService).parseIds(ids);
        return empService.batchDeleteEmp(idList);
    }

    // ============ 新增员工接口 ============
    @PostMapping
    public Result add(@RequestBody Emp emp){
        log.info("新增员工：{}", emp);
        return empService.add(emp);
    }

    /**
     * 2.4 根据ID查询员工
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("根据ID查询员工，id:{}",id);
        return empService.getById(id);
    }

    /**
     * 2.5 修改员工
     */
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工信息：{}",emp);
        return empService.update(emp);
    }

    /**
     * 2.6 查询全部员工
     */
    @GetMapping("/list")
    public Result listAll() {
        log.info("查询全部员工");
        return empService.listAll();
    }
}