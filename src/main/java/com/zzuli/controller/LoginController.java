package com.zzuli.controller;

import com.zzuli.pojo.Emp;
import com.zzuli.pojo.LoginInfo;
import com.zzuli.pojo.Result;
import com.zzuli.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private EmpService empService;

    @PostMapping
    public Result login(@RequestBody Emp emp){
        LoginInfo loginInfo = empService.login(emp);
        if(loginInfo == null){
            return Result.error("登录失败");
        }
        return Result.success(loginInfo);
    }
}