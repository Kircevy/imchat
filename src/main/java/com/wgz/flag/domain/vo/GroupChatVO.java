package com.wgz.flag.domain.vo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class GroupChatVO {
    private Long id;
    private String name;
    private String avatar;
    private String announcement;
    private String description;
    private Integer maxMembers;
    private Integer memberCount;    // 当前成员数
    private String ownerName;      // 群主名称
    private LocalDateTime createTime;
    private Integer status;
}