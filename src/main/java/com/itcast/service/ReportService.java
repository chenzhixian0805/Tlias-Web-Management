package com.itcast.service;

import com.itcast.pojo.Result;

public interface ReportService {
    /**
     * 员工性别统计
     */
    Result getEmpGenderData();

    // 员工职位人数统计
    Result getEmpJobData();

    // 学员学历统计
    Result getStudentDegreeData();

    // 班级人数统计
    Result getStudentCountData();
}