package com.ngcin.rune.modules.sys.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class UserRequest {

    private Long id;

    @NotBlank(message = "用户名不能为空")
    @Size(min = 2, max = 50, message = "用户名长度必须在2-50之间")
    private String username;

    @Size(min = 6, max = 100, message = "密码长度必须在6-100之间")
    private String password;

    @Email(message = "邮箱格式不正确")
    private String email;

    @Size(max = 20, message = "手机号长度不能超过20")
    private String phone;

    @Size(max = 50, message = "昵称长度不能超过50")
    private String nickname;

    private String avatar;

    private Integer status;

    @Size(max = 500, message = "备注长度不能超过500")
    private String remark;

    private List<Long> workspaceIds;
}
