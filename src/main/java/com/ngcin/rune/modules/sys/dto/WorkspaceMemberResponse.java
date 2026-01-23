package com.ngcin.rune.modules.sys.dto;

import lombok.Data;

import java.util.Date;

@Data
public class WorkspaceMemberResponse {

    private Long id;

    private Long workspaceId;

    private Long userId;

    private String username;

    private String nickname;

    private String email;

    private String avatar;

    private String role;

    private Date createTime;

    private Integer status;
}
