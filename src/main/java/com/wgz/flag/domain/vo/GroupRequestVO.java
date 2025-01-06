package com.wgz.flag.domain.vo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class GroupRequestVO {
    private Long id;
    private Long groupId;
    private String groupName;      // 群名称
    private String groupAvatar;    // 群头像
    private Long userId;
    private String username;       // 申请人用户名
    private String nickname;       // 申请人昵称
    private String avatar;         // 申请人头像
    private String message;        // 申请消息
    private Integer status;        // 申请状态
    private LocalDateTime applyTime;
    private LocalDateTime handleTime;
    private String handlerName;    // 处理人名称
}