package com.ngcin.rune.modules.sys.dto;

import lombok.Data;

import java.util.Date;

@Data
public class WorkspaceResponse {
    private Long id;
    private String name;
    private String description;
    private Integer memberCount;
}
