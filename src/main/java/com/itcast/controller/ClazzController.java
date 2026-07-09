package com.itcast.controller;
import com.itcast.pojo.Clazz;
import com.itcast.pojo.Result;
import com.itcast.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzController {
    @Autowired
    private ClazzService clazzService;
    /**
     * 3.1 班级列表条件分页查询
     */
    @GetMapping
    public Result list(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
        log.info("班级列表查询：page={}, pageSize={}, name={}, begin={}, end={}", page, pageSize, name, begin, end);
        return clazzService.list(page, pageSize, name, begin, end);
    }
    /**
     * 3.2 删除班级
     */
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        log.info("删除班级，id: {}", id);
        return clazzService.deleteById(id);
    }
    /**
     * 3.3 添加班级
     */
    @PostMapping
    public Result add(@RequestBody Clazz clazz) {
        log.info("添加班级：{}", clazz);
        return clazzService.add(clazz);
    }
    /**
     * 3.4 根据ID查询班级
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据ID查询班级，id: {}", id);
        return clazzService.getById(id);
    }
    /**
     * 3.5 修改班级
     */
    @PutMapping
    public Result update(@RequestBody Clazz clazz) {
        log.info("修改班级：{}", clazz);
        return clazzService.update(clazz);
    }
    /**
     * 3.6 查询所有班级
     */
    @GetMapping("/list")
    public Result listAll() {
        log.info("查询所有班级");
        return clazzService.listAll();
    }
}