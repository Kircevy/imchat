package com.wgz.flag.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class FriendRequest {
    private Long id;
    private Long fromUserId;
    private Long toUserId;
    private String remark;
    private String category;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}