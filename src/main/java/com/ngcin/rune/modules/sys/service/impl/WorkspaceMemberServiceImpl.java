package com.ngcin.rune.modules.sys.service.impl;

import com.ngcin.ems.mapper.IPage;
import com.ngcin.rune.modules.sys.dto.WorkspaceMemberQuery;
import com.ngcin.rune.modules.sys.dto.WorkspaceMemberRequest;
import com.ngcin.rune.modules.sys.dto.WorkspaceMemberResponse;
import com.ngcin.rune.modules.sys.entity.WorkspaceMember;
import com.ngcin.rune.modules.sys.mapper.WorkspaceMemberMapper;
import com.ngcin.rune.modules.sys.service.WorkspaceMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WorkspaceMemberServiceImpl implements WorkspaceMemberService {

    private final WorkspaceMemberMapper workspaceMemberMapper;

    @Override
    public IPage<WorkspaceMemberResponse> pageMembers(WorkspaceMemberQuery query) {
        com.ngcin.ems.mapper.core.Page<WorkspaceMember> page = new com.ngcin.ems.mapper.core.Page<>();
        page.setCurrent(query.getCurrent());
        page.setSize(query.getSize());

        return workspaceMemberMapper.selectByPageQuery(page, query);
    }

    @Override
    public WorkspaceMemberResponse getMemberDetail(Long workspaceId, Long userId) {
        return workspaceMemberMapper.selectByWorkspaceIdAndUserId(workspaceId, userId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addMember(Long workspaceId, WorkspaceMemberRequest request) {
        if (isMemberExists(workspaceId, request.getUserId())) {
            throw new IllegalArgumentException("用户已是工作空间成员");
        }

        WorkspaceMember member = new WorkspaceMember();
        member.setWorkspaceId(workspaceId);
        member.setUserId(request.getUserId());
        member.setRole(request.getRole());

        return workspaceMemberMapper.insert(member) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean removeMember(Long workspaceId, Long userId) {
        WorkspaceMember queryMember = new WorkspaceMember();
        queryMember.setWorkspaceId(workspaceId);
        queryMember.setUserId(userId);

        WorkspaceMember existingMember = workspaceMemberMapper.selectOne(queryMember);
        if (existingMember == null) {
            throw new IllegalArgumentException("成员不存在");
        }

        return workspaceMemberMapper.deleteById(existingMember.getId()) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateMemberRole(Long workspaceId, Long userId, String role) {
        WorkspaceMember queryMember = new WorkspaceMember();
        queryMember.setWorkspaceId(workspaceId);
        queryMember.setUserId(userId);

        WorkspaceMember existingMember = workspaceMemberMapper.selectOne(queryMember);
        if (existingMember == null) {
            throw new IllegalArgumentException("成员不存在");
        }

        WorkspaceMember updateMember = new WorkspaceMember();
        updateMember.setId(existingMember.getId());
        updateMember.setRole(role);

        return workspaceMemberMapper.updateById(updateMember) > 0;
    }

    @Override
    public boolean isMemberExists(Long workspaceId, Long userId) {
        WorkspaceMemberResponse member = workspaceMemberMapper.selectByWorkspaceIdAndUserId(workspaceId, userId);
        return member != null;
    }
}
