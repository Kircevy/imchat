package com.wgz.flag.domain.vo;

import lombok.Data;

/**
 * 返回给前端的联系人信息
 */
@Data
public class ContactVo {
    private Long id;
    private Long friendId;
    private String username;
    private String nickname;
    private String avatar;
    private String remark;
    private String category;
    private Integer status;
}