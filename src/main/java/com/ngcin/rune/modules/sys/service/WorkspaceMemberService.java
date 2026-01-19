package com.ngcin.rune.modules.sys.service;

import com.ngcin.ems.mapper.IPage;
import com.ngcin.rune.modules.sys.dto.WorkspaceMemberQuery;
import com.ngcin.rune.modules.sys.dto.WorkspaceMemberRequest;
import com.ngcin.rune.modules.sys.dto.WorkspaceMemberResponse;

public interface WorkspaceMemberService {

    IPage<WorkspaceMemberResponse> pageMembers(WorkspaceMemberQuery query);

    WorkspaceMemberResponse getMemberDetail(Long workspaceId, Long userId);

    boolean addMember(Long workspaceId, WorkspaceMemberRequest request);

    boolean removeMember(Long workspaceId, Long userId);

    boolean updateMemberRole(Long workspaceId, Long userId, String role);

    boolean isMemberExists(Long workspaceId, Long userId);
}
