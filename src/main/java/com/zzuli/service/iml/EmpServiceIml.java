package com.zzuli.service.iml;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zzuli.mapper.EmpMapper;
import com.zzuli.pojo.Emp;
import com.zzuli.pojo.EmpQueryParam;
import com.zzuli.pojo.LoginInfo;
import com.zzuli.pojo.PageResult;
import com.zzuli.service.EmpService;
import com.zzuli.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceIml implements EmpService {
    @Autowired
    private EmpMapper empMapper;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public LoginInfo login(Emp emp) {
        Emp loginEmp = empMapper.getByUsername(emp.getUsername());
        if(loginEmp == null){
            return null;
        }
        if(!passwordEncoder.matches(emp.getPassword(), loginEmp.getPassword())){
            return null;
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", loginEmp.getId());
        claims.put("username", loginEmp.getUsername());

        String token = JwtUtils.generateJwt(claims);

        return new LoginInfo(token);
    }

    @Override
    public PageResult getEmps(EmpQueryParam empQueryParam) {
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());
        List<Emp> emps = empMapper.selectEmps(empQueryParam);
        Page<Emp> page = (Page<Emp>) emps;
        return new PageResult(page.getTotal(), page.getResult());

    }

    @Override
    public void insertEmp(Emp emp) {


        emp.setPassword(passwordEncoder.encode("123456"));
        emp.setCreateTime(LocalDate.now());
        emp.setUpdateTime(LocalDate.now());
        emp.setJob(Integer.valueOf(emp.getJob()));
        emp.setDeptId(1); // 本地联调示例，先确认 dept 表里有 id = 1
        empMapper.insert(emp);
    }

    @Override
    public Emp getByUsername(String username) {
        return empMapper.getByUsername(username);
    }

    @Override
    public Emp selectEmpById(Integer id) {
        return empMapper.selectById(id);
    }

    @Override
    public void updateById( Emp emp) {
        emp.setUpdateTime(LocalDate.now());
        empMapper.updateById(emp);
    }

    @Override
    public void deleteById(Integer id) {
        empMapper.deleteById(id);
    }
}
