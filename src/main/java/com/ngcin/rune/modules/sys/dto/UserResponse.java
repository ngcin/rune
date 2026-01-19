package com.ngcin.rune.modules.sys.dto;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class UserResponse {

    private Long id;

    private String username;

    private String email;

    private String phone;

    private String nickname;

    private String avatar;

    private Integer status;

    private String remark;

    private Long createBy;

    private Date createTime;

    private Long updateBy;

    private Date updateTime;

    private List<Long> accessibleWorkspaceIds;

    private List<WorkspaceInfo> workspaces;

    @Data
    public static class WorkspaceInfo {
        private Long id;
        private String name;
        private String code;
    }
}
