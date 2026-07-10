package com.itcast.mapper;
//部门功能的持久层
import com.itcast.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {

//    @Results({//手动结果映射
//            //column表示数据表字段名称，Property表示实体类属性名称
//            @Result(column = "create_time",property = "createTime"),
//            @Result(column = "update_time",property = "updateTime")
//    })



    //起别名：@Select("SELECT id,name,create_time createTime,update_time updateTime FROM dept ORDER BY update_time DESC;")
    @Select("SELECT id,name,create_time createTime,update_time updateTime FROM dept ORDER BY update_time DESC;")
    List<Dept> findAll();

    @Delete("delete from dept where id =#{id};")
    void deleteDeptById(Integer id);

    @Insert("insert into dept(name,create_time,update_time)values " +
            "(#{name},#{createTime},#{updateTime})")
    void insertDept(Dept dept);

    @Select("select id,name,create_time ,update_time  from dept where id=#{id}")
    Dept getDeptById(Integer id);

    /**
     * 更新部门
     * @param dept
     */
    @Update("update dept set name = #{name},update_time = #{updateTime} where id = #{id}")
    void updateDept(Dept dept);
}