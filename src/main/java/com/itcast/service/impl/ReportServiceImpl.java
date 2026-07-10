package com.itcast.service.impl;

import com.itcast.mapper.EmpMapper;
import com.itcast.mapper.StudentMapper;
import com.itcast.pojo.Result;
import com.itcast.service.ReportService;
import com.itcast.vo.ClazzStudentCountVO;
import com.itcast.vo.EmpJobStatVO;
import com.itcast.vo.GenderStatVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public Result getEmpGenderData() {
        List<GenderStatVO> genderStatList = empMapper.countByGender();
        return Result.success(genderStatList);
    }

    @Override
    public Result getEmpJobData() {
        List<Map<String, Object>> list = empMapper.countByJob();

        List<String> jobList = new ArrayList<>();
        List<Integer> dataList = new ArrayList<>();

        for (Map<String, Object> map : list) {
            String job = (String) map.get("job");
            Long count = (Long) map.get("count");
            jobList.add(job);
            dataList.add(count.intValue());
        }

        EmpJobStatVO vo = new EmpJobStatVO(jobList, dataList);
        return Result.success(vo);
    }

    @Override
    public Result getStudentDegreeData() {
        List<GenderStatVO> list = studentMapper.countByDegree();
        return Result.success(list);
    }

    @Override
    public Result getStudentCountData() {
        List<Map<String, Object>> list = studentMapper.countStudentByClazz();

        List<String> clazzList = new ArrayList<>();
        List<Integer> dataList = new ArrayList<>();

        for (Map<String, Object> map : list) {
            String clazzName = (String) map.get("name");
            Number countNum = (Number) map.get("count");
            int count = countNum.intValue();
            clazzList.add(clazzName);
            dataList.add(count);
        }

        ClazzStudentCountVO vo = new ClazzStudentCountVO(clazzList, dataList);
        return Result.success(vo);
    }
}