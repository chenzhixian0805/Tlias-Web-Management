package com.itcast.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpJobStatVO {
    // 职位列表
    private List<String> jobList;
    // 对应人数列表
    private List<Integer> dataList;
}