package com.wgz.flag.domain.dto;

import lombok.Data;

@Data
public class ResetPasswordDto {
    private Long userId;
    private String oldPassword;
    private String newPassword;
}
