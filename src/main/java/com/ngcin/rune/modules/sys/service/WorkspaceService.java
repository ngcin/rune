package com.ngcin.rune.modules.sys.service;

import com.ngcin.ems.mapper.IPage;
import com.ngcin.rune.modules.sys.dto.WorkspaceQuery;
import com.ngcin.rune.modules.sys.dto.WorkspaceRequest;
import com.ngcin.rune.modules.sys.dto.WorkspaceResponse;
import com.ngcin.rune.modules.sys.entity.Workspace;

public interface WorkspaceService {

    IPage<WorkspaceResponse> pageWorkspaces(WorkspaceQuery query);

    WorkspaceResponse getWorkspaceDetail(Long id);

    boolean createWorkspace(WorkspaceRequest request);

    boolean updateWorkspace(Long id, WorkspaceRequest request);

    boolean deleteWorkspace(Long id);

    boolean checkCodeExists(String code, Long excludeId);

    Workspace getByCode(String code);
}
