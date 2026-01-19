package com.ngcin.rune.modules.sys.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class WorkspaceRequest {

    private Long id;

    @NotBlank(message = "工作空间名称不能为空")
    @Size(min = 2, max = 100, message = "工作空间名称长度必须在2-100之间")
    private String name;

    @NotBlank(message = "工作空间编码不能为空")
    @Size(min = 2, max = 50, message = "工作空间编码长度必须在2-50之间")
    private String code;

    @Size(max = 500, message = "描述长度不能超过500")
    private String description;

    private Integer status;
}
