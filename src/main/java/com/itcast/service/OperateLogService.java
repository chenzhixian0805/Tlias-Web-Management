package com.itcast.service;

import com.itcast.pojo.PageResult;
import com.itcast.pojo.Result;

public interface OperateLogService {
    /**
     * 日志分页查询
     */
    Result logPage(Integer page, Integer pageSize);
}