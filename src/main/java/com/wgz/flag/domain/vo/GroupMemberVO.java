package com.wgz.flag.domain.vo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class GroupMemberVO {
    private Long id;
    private Long userId;
    private String username;
    private String nickname;
    private String avatar;
    private Integer role;
    private Integer status;
    private LocalDateTime muteEndTime;
    private LocalDateTime joinTime;
}