package com.example.mapper;


import com.example.pojo.Emp;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface EmpMapper {
    @Delete("delete from mybatis.emp where id = #{id}")
    public abstract boolean del(Integer id);
    @Options(keyProperty = "id",useGeneratedKeys = true)
    @Insert("insert into mybatis.emp(username, name, gender, image, job, entrydate, dept_id, create_time, update_time) VALUES (#{username},#{name},#{gender},#{image},#{job},#{entrydate},#{deptId},#{createTime},#{updateTime})")
    public  abstract boolean ins(Emp emp);
    @Update("update mybatis.emp set username = #{username} where id = #{id}")
    public  abstract boolean upd(Emp emp);
    @Select("select * from mybatis.emp where id = #{id}")
    public  abstract List<Emp> sel(Integer id);

    public abstract List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);

    public abstract void updXml(Emp emp);

    public abstract void delByIds(List<Integer> ids);
}
