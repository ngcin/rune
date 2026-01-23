package com.ngcin.rune.modules.sys.service.impl;

import com.ngcin.ems.mapper.IPage;
import com.ngcin.rune.modules.sys.dto.WorkspaceQuery;
import com.ngcin.rune.modules.sys.dto.WorkspaceRequest;
import com.ngcin.rune.modules.sys.dto.WorkspaceResponse;
import com.ngcin.rune.modules.sys.entity.Workspace;
import com.ngcin.rune.modules.sys.mapper.WorkspaceMapper;
import com.ngcin.rune.modules.sys.mapper.WorkspaceMemberMapper;
import com.ngcin.rune.modules.sys.service.WorkspaceService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkspaceServiceImpl implements WorkspaceService {

    private final WorkspaceMapper workspaceMapper;
    private final WorkspaceMemberMapper workspaceMemberMapper;

    @Override
    public List<WorkspaceResponse> selectWorkspaces(WorkspaceQuery query) {
        return workspaceMapper.selectByQuery(query);
    }

    @Override
    public WorkspaceResponse getWorkspaceDetail(Long id) {
        Workspace workspace = workspaceMapper.getById(id);
        if (workspace == null || workspace.getDeleted() == 1) {
            return null;
        }
        return convertToResponse(workspace);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean createWorkspace(WorkspaceRequest request) {
        if (checkNameExists(request.getName(), null)) {
            throw new IllegalArgumentException("工作空间编码已存在");
        }

        Workspace workspace = new Workspace();
        BeanUtils.copyProperties(request, workspace);
        return workspaceMapper.insert(workspace) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateWorkspace(Long id, WorkspaceRequest request) {
        Workspace existingWorkspace = workspaceMapper.getById(id);
        if (existingWorkspace == null || existingWorkspace.getDeleted() == 1) {
            throw new IllegalArgumentException("工作空间不存在");
        }

        if (checkNameExists(request.getName(), id)) {
            throw new IllegalArgumentException("工作空间编码已存在");
        }

        Workspace workspace = new Workspace();
        workspace.setId(id);
        workspace.setName(request.getName());
        workspace.setDescription(request.getDescription());
        return workspaceMapper.updateById(workspace) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteWorkspace(Long id) {
        return workspaceMapper.deleteById(id) > 0;
    }

    @Override
    public boolean checkNameExists(String name, Long excludeId) {
        Workspace queryWorkspace = new Workspace();
        queryWorkspace.setName(name);
        Workspace existingWorkspace = workspaceMapper.selectOne(queryWorkspace);
        if (existingWorkspace == null) {
            return false;
        }
        return !existingWorkspace.getId().equals(excludeId);
    }


    private WorkspaceResponse convertToResponse(Workspace workspace) {
        WorkspaceResponse response = new WorkspaceResponse();
        BeanUtils.copyProperties(workspace, response);

        int memberCount = workspaceMemberMapper.countByWorkspaceId(workspace.getId());
        response.setMemberCount(memberCount);

        return response;
    }
}
