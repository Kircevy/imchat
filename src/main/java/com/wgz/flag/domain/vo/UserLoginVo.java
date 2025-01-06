package com.wgz.flag.domain.vo;

import lombok.Data;

@Data
public class UserLoginVo {
    private Long id;
    private String username;
    private String nickname;
    private String avatar;
    private String token;
}
