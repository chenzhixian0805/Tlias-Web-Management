package com.itcast.mapper;

import com.itcast.pojo.EmpExpr;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EmpExprMapper {

    /**
     * 根据员工id删除工作经历
     */
    @Delete("delete from emp_expr where emp_id = #{empId}")
    int deleteExprByEmpId(Integer empId);

    /**
     * 批量删除员工工作经历
     */
    @Delete("<script>" +
            "delete from emp_expr where emp_id in " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchDeleteExpr(@Param("ids") List<Integer> ids);

    /**
     * 批量新增员工工作经历
     */
    @Insert("<script>" +
            "insert into emp_expr(emp_id, begin, end, company, job) values " +
            "<foreach collection='exprList' item='expr' separator=','>" +
            "(#{expr.empId}, #{expr.begin}, #{expr.end}, #{expr.company}, #{expr.job})" +
            "</foreach>" +
            "</script>")
    void batchInsert(@Param("exprList") List<EmpExpr> exprList);

    /**
     * 根据员工ID查询工作经历
     */
    @Select("select * from emp_expr where emp_id = #{empId}")
    List<EmpExpr> getExprByEmpId(Integer empId);
}