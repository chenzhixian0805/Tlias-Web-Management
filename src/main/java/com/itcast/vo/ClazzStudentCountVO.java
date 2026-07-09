package com.itcast.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClazzStudentCountVO {
    // 班级名称列表
    private List<String> clazzList;
    // 对应人数列表
    private List<Integer> dataList;
}