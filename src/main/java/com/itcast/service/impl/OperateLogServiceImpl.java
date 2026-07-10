package com.itcast.service.impl;

import com.itcast.mapper.OperateLogMapper;
import com.itcast.pojo.OperateLog;
import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;
import com.itcast.service.OperateLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OperateLogServiceImpl implements OperateLogService {

    @Autowired
    private OperateLogMapper operateLogMapper;

    @Override
    public Result logPage(Integer page, Integer pageSize) {
        // 1. 参数校验与默认值处理
        if (page == null || page < 1) page = 1;
        if (pageSize == null || pageSize < 1) pageSize = 10;

        // 2. 计算分页起始位置
        Integer start = (page - 1) * pageSize;

        // 3. 查询数据
        List<OperateLog> logList = operateLogMapper.listLogPage(start, pageSize);
        Long total = operateLogMapper.countLogTotal();

        // 4. 封装分页结果
        PageResult<OperateLog> pageResult = new PageResult<>(total, logList);
        return Result.success(pageResult);
    }
}