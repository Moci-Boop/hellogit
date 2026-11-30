package com.zzuli.mapper;

import com.zzuli.pojo.Emp;
import com.zzuli.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
    Emp getByUsername(String username);

    List<Emp> selectEmps(EmpQueryParam empQueryParam);

    List<Map<String, Object>> getJobOption();

    void insert(Emp emp);

    Emp selectById(Integer id);

    void updateById(Emp emp);

    void deleteById(Integer id);
}