package com.itcast.controller;

import com.itcast.pojo.Result;
import com.itcast.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    /**
     * 员工性别统计接口
     */
    @GetMapping("/empGenderData")
    public Result empGenderData() {
        log.info("员工性别统计接口被调用");
        return reportService.getEmpGenderData();
    }

    @GetMapping("/empJobData")
    public Result empJobData() {
        log.info("员工职位人数统计接口被调用");
        return reportService.getEmpJobData();
    }

    /**
     * 学员学历统计接口
     */
    @GetMapping("/studentDegreeData")
    public Result studentDegreeData() {
        log.info("学员学历统计接口被调用");
        return reportService.getStudentDegreeData();
    }

    @GetMapping("/studentCountData")
    public Result studentCountData() {
        log.info("班级人数统计接口被调用");
        return reportService.getStudentCountData();
    }
}