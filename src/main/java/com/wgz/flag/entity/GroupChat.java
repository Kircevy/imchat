package com.wgz.flag.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class GroupChat {
    private Long id;
    private String name;        // 群名称
    private String avatar;      // 群头像
    private String announcement;// 群公告
    private String description;// 群描述
    private Integer maxMembers; // 群成员上限
    private Long ownerId;      // 群主ID
    private Integer status;     // 群状态：0-已解散，1-正常
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}