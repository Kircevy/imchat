package com.wgz.flag.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class User {
    private Long id;
    private String username;
    private String password;
    private String nickname;
    private String avatar; // 头像url
    private String email;
    private String phone;
    private Integer status; // 0: 正常，1: 封禁
    private Integer age;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}