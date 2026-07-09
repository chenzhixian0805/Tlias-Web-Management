package com.itcast.controller;
import com.itcast.pojo.Result;
import com.itcast.pojo.Student;
import com.itcast.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;
    /**
     * 4.1 学员列表条件分页查询
     */
    @GetMapping
    public Result list(@RequestParam(required = false) String name,
                       @RequestParam(required = false) Integer degree,
                       @RequestParam(required = false) Integer clazzId,
                       @RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize) {
        log.info("学员列表查询：name={}, degree={}, clazzId={}, page={}, pageSize={}", name, degree, clazzId, page, pageSize);
        return studentService.list(name, degree, clazzId, page, pageSize);
    }
    /**
     * 4.2 批量删除学员
     */
    @DeleteMapping("/{ids}")
    public Result deleteByIds(@PathVariable String ids) {
        log.info("批量删除学员，ids: {}", ids);
        // 解析路径参数，例如 "1,2,3" 转为 List<Integer>
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(Integer::parseInt)
                .toList();
        return studentService.deleteByIds(idList);
    }
    /**
     * 4.3 添加学员
     */
    @PostMapping
    public Result add(@RequestBody Student student) {
        log.info("添加学员：{}", student);
        return studentService.add(student);
    }
    /**
     * 4.4 根据ID查询学员
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据ID查询学员：id={}", id);
        return studentService.getById(id);
    }
    /**
     * 4.5 修改学员信息
     */
    @PutMapping
    public Result update(@RequestBody Student student) {
        log.info("修改学员信息：{}", student);
        return studentService.update(student);
    }
    /**
     * 4.6 违纪处理
     */
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Integer score) {
        log.info("违纪处理，学员ID：{}，扣分：{}", id, score);
        return studentService.violation(id, score);
    }

}