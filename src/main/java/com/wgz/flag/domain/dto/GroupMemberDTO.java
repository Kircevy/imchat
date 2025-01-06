package com.wgz.flag.domain.dto;

import lombok.Data;

@Data
public class GroupMemberDTO {
    private Long groupId;
    private Long userId;
    private String nickname;    // 群内昵称
    private Integer role;       // 成员角色
}