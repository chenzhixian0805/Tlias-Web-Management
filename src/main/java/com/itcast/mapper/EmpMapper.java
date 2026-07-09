package com.itcast.mapper;

import com.itcast.pojo.Emp;
import com.itcast.vo.GenderStatVO;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
    /**
     * 查询总记录数
     */
    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id;")
    public Long count();

    /**
     * 分页查询
     */
    public List<Emp> list(Integer start, Integer pageSize, String name, Integer gender,
                          LocalDate begin, LocalDate end);

    /**
     * 根据id查询员工
     */
    @Select("select * from emp where id = #{id}")
    Emp getEmpById(Integer id);

    /**
     * 单条删除员工
     */
    @Delete("delete from emp where id = #{id}")
    int deleteEmpById(Integer id);

    /**
     * 批量删除员工
     */
    @Delete("<script>" +
            "delete from emp where id in " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int batchDeleteEmp(@Param("ids") List<Integer> ids);

    // ============ 新增：添加员工 + 主键回填 ============
    @Insert("insert into emp(username, password, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
            "values(#{username}, #{password}, #{name}, #{gender}, #{phone}, #{job}, #{salary}, #{image}, #{entryDate}, #{deptId}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id") // 关键：开启主键回填
    void insert(Emp emp);

    /**
     * 根据员工ID查询员工及工作经历
     */
    @Select("select * from emp where id = #{id}")
    Emp getEmpAndExprById(Integer id);

    // ===================== 2.5 新增：更新员工 =====================
    @Update("update emp set username=#{username},password=#{password},name=#{name},gender=#{gender},phone=#{phone}," +
            "job=#{job},salary=#{salary},image=#{image},entry_date=#{entryDate},dept_id=#{deptId},update_time=#{updateTime} " +
            "where id=#{id}")
    void update(Emp emp);

    // 查询所有员工
    @Select("select * from emp")
    List<Emp> listAll();

    /**
     * 统计员工性别分布
     */
    @Select("SELECT " +
            "   CASE gender " +
            "       WHEN 1 THEN '男性员工' " +
            "       WHEN 2 THEN '女性员工' " +
            "   END AS name, " +
            "   COUNT(*) AS value " +
            "FROM emp " +
            "GROUP BY gender")
    List<GenderStatVO> countByGender();

    /**
     * 统计各职位员工人数
     */
    @Select("SELECT " +
            "   CASE job " +
            "       WHEN 1 THEN '讲师' " +
            "       WHEN 2 THEN '班主任' " +
            "       WHEN 3 THEN '教研主管' " +
            "       WHEN 4 THEN '学工主管' " +
            "       WHEN 5 THEN '咨询师' " +
            "       ELSE '其他' " +
            "   END AS job, " +
            "   COUNT(*) AS count " +
            "FROM emp " +
            "GROUP BY job")
    List<Map<String, Object>> countByJob();

    // 根据用户名查询员工信息
    @Select("SELECT id, username, name, password FROM emp WHERE username = #{username}")
    Emp selectByUsername(String username);

}