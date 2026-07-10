package com.itcast.mapper;
import com.itcast.pojo.Clazz;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
@Mapper
public interface ClazzMapper {
    /**
     * 条件分页查询班级列表
     */
    List<Clazz> list(@Param("start") Integer start,
                     @Param("pageSize") Integer pageSize,
                     @Param("name") String name,
                     @Param("begin") LocalDate begin,
                     @Param("end") LocalDate end);
    /**
     * 查询班级总记录数
     */
    Long count(@Param("name") String name,
               @Param("begin") LocalDate begin,
               @Param("end") LocalDate end);
    /**
     * 根据ID删除班级
     */
    @Delete("delete from clazz where id = #{id}")
    int deleteById(@Param("id") Integer id);
    /**
     * 新增班级
     */
    @Insert("insert into clazz(name, room, begin_date, end_date, master_id, status, create_time, update_time) " +
            "values(#{name}, #{room}, #{beginDate}, #{endDate}, #{masterId}, #{status}, now(), now())")
    int insert(Clazz clazz);
    /**
     * 根据ID查询班级信息（含班主任姓名）
     */
    @Select("select c.*, e.name as masterName from clazz c left join emp e on c.master_id = e.id where c.id = #{id}")
    Clazz getById(@Param("id") Integer id);
    /**
     * 修改班级信息
     */
    @Update("update clazz set name=#{name}, room=#{room}, begin_date=#{beginDate}, end_date=#{endDate}, " +
            "master_id=#{masterId}, status=#{status}, update_time=now() where id=#{id}")
    int update(Clazz clazz);
    /**
     * 查询所有班级信息
     */
    @Select("select c.*, e.name as masterName from clazz c left join emp e on c.master_id = e.id order by c.id asc")
    List<Clazz> listAll();
}