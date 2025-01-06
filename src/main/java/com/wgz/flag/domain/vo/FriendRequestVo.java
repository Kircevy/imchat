package com.wgz.flag.domain.vo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class FriendRequestVo {
    private Long id;
    private Long fromUserId;
    private String senderName; // 申请人用户名
    private String senderAvatar; // 申请人头像
    private String remark; // 申请备注
    private Integer status; // 状态
    private LocalDateTime createTime;
}