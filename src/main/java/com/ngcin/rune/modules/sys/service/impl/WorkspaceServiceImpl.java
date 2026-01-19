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

@Service
@RequiredArgsConstructor
public class WorkspaceServiceImpl implements WorkspaceService {

    private final WorkspaceMapper workspaceMapper;
    private final WorkspaceMemberMapper workspaceMemberMapper;

    @Override
    public IPage<WorkspaceResponse> pageWorkspaces(WorkspaceQuery query) {
        com.ngcin.ems.mapper.core.Page<Workspace> page = new com.ngcin.ems.mapper.core.Page<>();
        page.setCurrent(query.getCurrent());
        page.setSize(query.getSize());
        IPage<Workspace> workspacePage = workspaceMapper.selectByPageQuery(page, query);

        java.util.List<WorkspaceResponse> responses = workspacePage.getRecords().stream()
                .map(this::convertToResponse)
                .toList();

        com.ngcin.ems.mapper.core.Page<WorkspaceResponse> resultPage = new com.ngcin.ems.mapper.core.Page<>();
        resultPage.setCurrent(query.getCurrent());
        resultPage.setSize(query.getSize());
        resultPage.setTotal(workspacePage.getTotal());
        resultPage.setRecords(responses);
        return resultPage;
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
        if (checkCodeExists(request.getCode(), null)) {
            throw new IllegalArgumentException("工作空间编码已存在");
        }

        Workspace workspace = new Workspace();
        BeanUtils.copyProperties(request, workspace);
        workspace.setStatus(request.getStatus() != null ? request.getStatus() : 1);

        return workspaceMapper.insert(workspace) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateWorkspace(Long id, WorkspaceRequest request) {
        Workspace existingWorkspace = workspaceMapper.getById(id);
        if (existingWorkspace == null || existingWorkspace.getDeleted() == 1) {
            throw new IllegalArgumentException("工作空间不存在");
        }

        if (checkCodeExists(request.getCode(), id)) {
            throw new IllegalArgumentException("工作空间编码已存在");
        }

        Workspace workspace = new Workspace();
        workspace.setId(id);
        workspace.setName(request.getName());
        workspace.setCode(request.getCode());
        workspace.setDescription(request.getDescription());
        workspace.setStatus(request.getStatus());

        return workspaceMapper.updateById(workspace) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteWorkspace(Long id) {
        return workspaceMapper.deleteById(id) > 0;
    }

    @Override
    public boolean checkCodeExists(String code, Long excludeId) {
        Workspace queryWorkspace = new Workspace();
        queryWorkspace.setCode(code);
        Workspace existingWorkspace = workspaceMapper.selectOne(queryWorkspace);
        if (existingWorkspace == null) {
            return false;
        }
        return excludeId == null || !existingWorkspace.getId().equals(excludeId);
    }

    @Override
    public Workspace getByCode(String code) {
        Workspace queryWorkspace = new Workspace();
        queryWorkspace.setCode(code);
        return workspaceMapper.selectOne(queryWorkspace);
    }

    private WorkspaceResponse convertToResponse(Workspace workspace) {
        WorkspaceResponse response = new WorkspaceResponse();
        BeanUtils.copyProperties(workspace, response);

        int memberCount = workspaceMemberMapper.countByWorkspaceId(workspace.getId());
        response.setMemberCount(memberCount);

        return response;
    }
}
