package com.wgz.flag.domain.dto;

import lombok.Data;

@Data
public class GroupRequestDTO {
    private Long groupId;
    private String message;    // 申请消息
}