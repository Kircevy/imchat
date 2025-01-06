package com.wgz.flag.domain.dto;

import lombok.Data;

@Data
public class ContactDto {
    private Long friendId;
    private String remark;
    private String category;
}