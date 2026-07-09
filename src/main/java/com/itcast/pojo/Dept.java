package com.itcast.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
    /**
     * 部门实体类，对应了Mysql数据库中的dept数据表
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class Dept{
        private Integer id;
        private String name;
        private LocalDateTime createTime;
        private LocalDateTime updateTime;
    }

