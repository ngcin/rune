package com.ngcin.rune.modules.sys.dto;

import com.ngcin.rune.common.able.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class WorkspaceMemberQuery extends PageQuery {

    private Long workspaceId;

    private String username;

    private String nickname;

    private String role;

    private String keyword;
}
