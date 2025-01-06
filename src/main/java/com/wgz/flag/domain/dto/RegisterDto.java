package com.wgz.flag.domain.dto;

import lombok.Data;

@Data
public class RegisterDto {
    private String username;
    private String password;
    private String rePassword;
    private String email;
    private String phone;
}
