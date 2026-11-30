package com.zzuli.controller;


import com.zzuli.pojo.Emp;
import com.zzuli.pojo.EmpQueryParam;
import com.zzuli.pojo.PageResult;
import com.zzuli.pojo.Result;
import com.zzuli.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpService empService;

    @GetMapping
    public Result getEmps(EmpQueryParam empQueryParam){
        PageResult pageResult = empService.getEmps(empQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result insertEmp(@RequestBody Emp emp){
        Emp emp1 = empService.getByUsername(emp.getUsername());
        if(emp1 != null){
            return Result.error("用户名已存在");
        }
        empService.insertEmp(emp);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getEmpById(@PathVariable Integer id){
        Emp emp = empService.selectEmpById(id);
        return Result.success(emp);
    }

    @PutMapping("/{id}")
    public Result updateEmp(@PathVariable("id") Integer id, @RequestBody Emp emp){
        emp.setId(id);
        empService.updateById( emp);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result deleteEmp(@PathVariable Integer id){
        empService.deleteById(id);
        return Result.success();
    }
}
