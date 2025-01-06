package com.wgz.flag.domain.dto;

import lombok.Data;

import java.util.List;

@Data
public class GroupChatDTO {
    private String name;        // 群名称
    private String avatar;      // 群头像
    private String announcement;// 群公告
    private String description;// 群描述
    private Integer maxMembers; // 群成员上限

    // 拉取的群成员列表
    private List<Long> memberIds;
}