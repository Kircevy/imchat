package com.wgz.flag.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Contact {
    private Long id;
    private Long userId;
    private Long friendId;
    private String remark;
    private String category;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 关联的好友信息
    private User friend;
}