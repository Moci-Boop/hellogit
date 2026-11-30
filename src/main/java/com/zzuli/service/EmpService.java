package com.zzuli.service;

import com.zzuli.pojo.Emp;
import com.zzuli.pojo.EmpQueryParam;
import com.zzuli.pojo.LoginInfo;
import com.zzuli.pojo.PageResult;

import java.util.List;


public interface EmpService {
    LoginInfo login(Emp emp);

    PageResult getEmps(EmpQueryParam empQueryParam);

    void insertEmp(Emp emp);

    Emp getByUsername(String username);

    Emp selectEmpById(Integer id);

    void updateById(Emp emp);

    void deleteById(Integer id);
}
