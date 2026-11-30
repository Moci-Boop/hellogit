package com.zzuli.pojo;


import lombok.Data;

@Data
public class EmpQueryParam {
    private Integer page;
    private Integer pageSize;
    private String name;
    private Integer job;


}
