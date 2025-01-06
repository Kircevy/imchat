package com.wgz.flag.domain.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class GroupMessageDTO {
    private Long id;
    private Long senderId;
    private Long groupId;
    private String content;
    private Integer messageType;
    private Integer contentType;
    private Integer status;
    private LocalDateTime createTime;
}