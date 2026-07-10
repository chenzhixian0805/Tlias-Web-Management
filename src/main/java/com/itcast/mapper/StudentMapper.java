package com.itcast.mapper;
import com.itcast.pojo.Student;
import com.itcast.vo.GenderStatVO;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;
@Mapper
public interface StudentMapper {
    /**
     * 条件分页查询学员列表
     */
    List<Student> list(@Param("name") String name,
                       @Param("degree") Integer degree,
                       @Param("clazzId") Integer clazzId,
                       @Param("begin") Integer begin,
                       @Param("pageSize") Integer pageSize);
    /**
     * 查询总记录数
     */
    Long count(@Param("name") String name,
               @Param("degree") Integer degree,
               @Param("clazzId") Integer clazzId);
    /**
     * 批量删除学员
     */
    int deleteByIds(@Param("ids") List<Integer> ids);
    /**
     * 新增学员
     */
    @Insert("insert into student(name, no, gender, phone, degree, clazz_id, id_card, is_college, address, graduation_date, violation_count, violation_score, create_time, update_time) " +
            "values(#{name}, #{no}, #{gender}, #{phone}, #{degree}, #{clazzId}, #{idCard}, #{isCollege}, #{address}, #{graduationDate}, 0, 0, now(), now())")
    int insert(Student student);
    /**
     * 根据ID查询学员信息
     */
    @Select("SELECT * FROM student WHERE id = #{id}")
    Student getById(@Param("id") Integer id);
    /**
     * 修改学员信息
     */
    @Update("UPDATE student SET name=#{name}, no=#{no}, gender=#{gender}, phone=#{phone}, " +
            "degree=#{degree}, id_card=#{idCard}, is_college=#{isCollege}, address=#{address}, " +
            "graduation_date=#{graduationDate}, violation_count=#{violationCount}, violation_score=#{violationScore}, " +
            "clazz_id=#{clazzId}, update_time=now() WHERE id=#{id}")
    int update(Student student);
    /**
     * 违纪处理：扣分并增加违纪次数
     */
    @Update("UPDATE student SET violation_count = violation_count + 1, " +
            "violation_score = violation_score + #{score}, update_time = now() " +
            "WHERE id = #{id}")
    int violation(@Param("id") Integer id, @Param("score") Integer score);
    @Select("SELECT " +
            "   CASE degree " +
            "       WHEN 1 THEN '初中' " +
            "       WHEN 2 THEN '高中' " +
            "       WHEN 3 THEN '大专' " +
            "       WHEN 4 THEN '本科' " +
            "       WHEN 5 THEN '硕士' " +
            "       WHEN 6 THEN '博士' " +
            "   END AS name, " +
            "   COUNT(*) AS value " +
            "FROM student " +
            "GROUP BY degree")
    List<GenderStatVO> countByDegree();
    @Select("SELECT c.name, COUNT(s.id) AS count " +
            "FROM clazz c " +
            "LEFT JOIN student s ON c.id = s.clazz_id " +
            "GROUP BY c.id, c.name")
    List<Map<String, Object>> countStudentByClazz();
}