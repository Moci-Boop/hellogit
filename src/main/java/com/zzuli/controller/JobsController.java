package com.zzuli.controller;

import com.zzuli.pojo.Result;
import com.zzuli.service.JobsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/jobs")
public class JobsController {


    @Autowired
    private JobsService jobsService;

    @GetMapping
    public Result getJobs() {
        List<Map<String, Object>> jobList = jobsService.getJobOption();
        return Result.success(jobList);
    }
}