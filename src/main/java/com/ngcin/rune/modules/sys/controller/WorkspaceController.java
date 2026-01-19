package com.ngcin.rune.modules.sys.controller;

import com.ngcin.ems.mapper.IPage;
import com.ngcin.rune.common.result.Result;
import com.ngcin.rune.modules.sys.dto.WorkspaceMemberQuery;
import com.ngcin.rune.modules.sys.dto.WorkspaceMemberRequest;
import com.ngcin.rune.modules.sys.dto.WorkspaceMemberResponse;
import com.ngcin.rune.modules.sys.dto.WorkspaceQuery;
import com.ngcin.rune.modules.sys.dto.WorkspaceRequest;
import com.ngcin.rune.modules.sys.dto.WorkspaceResponse;
import com.ngcin.rune.modules.sys.service.WorkspaceMemberService;
import com.ngcin.rune.modules.sys.service.WorkspaceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sys/workspaces")
@RequiredArgsConstructor
public class WorkspaceController {

    private final WorkspaceService workspaceService;
    private final WorkspaceMemberService workspaceMemberService;

    // ==================== 工作空间管理 ====================

    @GetMapping
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<IPage<WorkspaceResponse>> pageWorkspaces(WorkspaceQuery query) {
        IPage<WorkspaceResponse> page = workspaceService.pageWorkspaces(query);
        return Result.success(page);
    }

    @PostMapping
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<Void> createWorkspace(@Valid @RequestBody WorkspaceRequest request) {
        boolean success = workspaceService.createWorkspace(request);
        return success ? Result.success() : Result.fail("创建工作空间失败");
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<WorkspaceResponse> getWorkspace(@PathVariable Long id) {
        WorkspaceResponse workspace = workspaceService.getWorkspaceDetail(id);
        if (workspace == null) {
            return Result.fail(404, "工作空间不存在");
        }
        return Result.success(workspace);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<Void> updateWorkspace(@PathVariable Long id, @Valid @RequestBody WorkspaceRequest request) {
        boolean success = workspaceService.updateWorkspace(id, request);
        return success ? Result.success() : Result.fail("更新工作空间失败");
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<Void> deleteWorkspace(@PathVariable Long id) {
        boolean success = workspaceService.deleteWorkspace(id);
        return success ? Result.success() : Result.fail("删除工作空间失败");
    }

    // ==================== 工作空间成员管理 ====================

    @GetMapping("/{id}/members")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<IPage<WorkspaceMemberResponse>> pageMembers(@PathVariable Long id, WorkspaceMemberQuery query) {
        query.setWorkspaceId(id);
        IPage<WorkspaceMemberResponse> page = workspaceMemberService.pageMembers(query);
        return Result.success(page);
    }

    @PostMapping("/{id}/members")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<Void> addMember(@PathVariable Long id, @Valid @RequestBody WorkspaceMemberRequest request) {
        boolean success = workspaceMemberService.addMember(id, request);
        return success ? Result.success() : Result.fail("添加成员失败");
    }

    @DeleteMapping("/{id}/members/{userId}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<Void> removeMember(@PathVariable Long id, @PathVariable Long userId) {
        boolean success = workspaceMemberService.removeMember(id, userId);
        return success ? Result.success() : Result.fail("移除成员失败");
    }

    @PutMapping("/{id}/members/{userId}/role")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public Result<Void> updateMemberRole(@PathVariable Long id, @PathVariable Long userId, @RequestParam String role) {
        boolean success = workspaceMemberService.updateMemberRole(id, userId, role);
        return success ? Result.success() : Result.fail("更新成员角色失败");
    }
}
