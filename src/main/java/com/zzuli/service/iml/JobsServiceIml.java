package com.zzuli.service.iml;

import com.zzuli.mapper.EmpMapper;
import com.zzuli.service.JobsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


@Service
public class JobsServiceIml implements JobsService {
    @Autowired
    private EmpMapper empMapper;

    @Override
    public List<Map<String, Object>> getJobOption() {
        return empMapper.getJobOption();
    }
}