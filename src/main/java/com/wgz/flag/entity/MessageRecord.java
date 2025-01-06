package com.wgz.flag.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MessageRecord {
    private Long id;
    private Long userId;
    private Long friendId;
    private LocalDateTime lastReadTime;
    private Integer unreadCount;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}