package com.itcast.controller;

import com.itcast.pojo.Result;
import com.itcast.service.OperateLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/log")
public class OperateLogController {

    @Autowired
    private OperateLogService operateLogService;

    /**
     * 日志分页查询接口
     */
    @GetMapping("/page")
    public Result logPage(Integer page, Integer pageSize) {
        log.info("日志分页查询，page={}, pageSize={}", page, pageSize);
        return operateLogService.logPage(page, pageSize);
    }
}