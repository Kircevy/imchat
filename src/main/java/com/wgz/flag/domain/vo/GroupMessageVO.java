package com.wgz.flag.domain.vo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class GroupMessageVO {
    private Long id;
    private Long groupId;
    private Long senderId;
    private String senderName;
    private String senderAvatar;
    private String content;
    private Integer type;
    private String fileUrl;
    private Integer status;
    private LocalDateTime sendTime;
}