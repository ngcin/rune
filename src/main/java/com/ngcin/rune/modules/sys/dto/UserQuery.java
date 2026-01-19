package com.ngcin.rune.modules.sys.dto;

import com.ngcin.rune.common.able.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = false)
@Data
public class UserQuery extends PageQuery {

    private String username;

    private String nickname;

    private String email;

    private String phone;

    private Integer status;

    private List<Long> workspaceIds;

    private String keyword;
}
