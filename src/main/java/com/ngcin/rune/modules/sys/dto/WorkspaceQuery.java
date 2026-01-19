package com.ngcin.rune.modules.sys.dto;

import com.ngcin.rune.common.able.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class WorkspaceQuery extends PageQuery {

    private String name;

    private String code;

    private Integer status;

    private String keyword;
}
