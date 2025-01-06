package com.wgz.flag.domain.dto;

import lombok.Data;

@Data
public class ContactRequestDto {
    private Long friendId; // 要添加的好友ID
    private String remark; // 备注名
    private String category; // 分组
    private String applyReason; // 申请原因
}