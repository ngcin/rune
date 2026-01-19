package com.ngcin.rune.modules.sys.controller;

import com.ngcin.ems.mapper.IPage;
import com.ngcin.rune.common.result.Result;
import com.ngcin.rune.modules.sys.dto.UserQuery;
import com.ngcin.rune.modules.sys.dto.UserRequest;
import com.ngcin.rune.modules.sys.dto.UserResponse;
import com.ngcin.rune.modules.sys.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sys/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<IPage<UserResponse>> pageUsers(UserQuery query) {
        IPage<UserResponse> page = userService.pageUsers(query);
        return Result.success(page);
    }

    @PostMapping
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<Void> createUser(@Valid @RequestBody UserRequest request) {
        boolean success = userService.createUser(request);
        return success ? Result.success() : Result.fail("创建用户失败");
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<UserResponse> getUser(@PathVariable Long id) {
        UserResponse user = userService.getUserDetail(id);
        if (user == null) {
            return Result.fail(404, "用户不存在");
        }
        return Result.success(user);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<Void> updateUser(@PathVariable Long id, @Valid @RequestBody UserRequest request) {
        boolean success = userService.updateUser(id, request);
        return success ? Result.success() : Result.fail("更新用户失败");
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<Void> deleteUser(@PathVariable Long id) {
        boolean success = userService.deleteUser(id);
        return success ? Result.success() : Result.fail("删除用户失败");
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<Void> updateUserStatus(@PathVariable Long id, @RequestParam Integer status) {
        boolean success = userService.updateUserStatus(id, status);
        return success ? Result.success() : Result.fail("更新用户状态失败");
    }

    @PutMapping("/{id}/reset-pwd")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<Void> resetPassword(@PathVariable Long id, @RequestParam String password) {
        boolean success = userService.resetPassword(id, password);
        return success ? Result.success() : Result.fail("重置密码失败");
    }
}
